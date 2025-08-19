package X;

import android.app.Activity;
import android.app.Application;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.lynx.init.ILynxCanvasConfig;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.he.lynx.player.IHeliumPlayer;
import com.lynx.canvas.KryptonPermissionService;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.behavior.ui.canvas.LynxHelium;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wdz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792760wdz extends ILynxCanvasConfig {
    public final Application LIZ;
    public final Map<Class<?>, ? extends Object> LIZIZ;

    @Override // com.bytedance.ies.bullet.lynx.init.ILynxCanvasConfig
    public final Map<Class<?>, Object> LIZ() {
        return this.LIZIZ;
    }

    public C1792760wdz(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.LIZ = application;
        Hashtable hashtable = new Hashtable();
        hashtable.put(KryptonPermissionService.class, new KryptonPermissionService() { // from class: X.0wMY
            public static List LIZ(List list) {
                ArrayList arrayList = new ArrayList();
                if (list == null) {
                    return arrayList;
                }
                for (Object obj : list) {
                    if (obj == KryptonPermissionService.PermissionType.CAMERA) {
                        arrayList.add("android.permission.CAMERA");
                    } else if (obj == KryptonPermissionService.PermissionType.RECORD_AUDIO) {
                        arrayList.add("android.permission.RECORD_AUDIO");
                    }
                }
                return arrayList;
            }

            @Override // com.lynx.canvas.KryptonPermissionService
            public final boolean requestGranted(List<? extends KryptonPermissionService.PermissionType> list) {
                ArrayList arrayList = (ArrayList) LIZ(list);
                if (arrayList.isEmpty()) {
                    return true;
                }
                Application application2 = this.LIZ.LIZ;
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                return EzPermission.isAllGranted(application2, (String[]) Arrays.copyOf(strArr, strArr.length));
            }

            @Override // com.lynx.canvas.KryptonPermissionService
            public final void requestPermission(List<? extends KryptonPermissionService.PermissionType> list, final KryptonPermissionService.Responder responder) {
                List<String> listLIZ = LIZ(list);
                if (((ArrayList) listLIZ).isEmpty()) {
                    if (responder != null) {
                        responder.onResponse(true);
                    }
                } else {
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNull(topActivity);
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(topActivity, TokenCert.Companion.with("bpea-lynx_canvas_general_request_permission"));
                    ezPermissionRequestBuilderWith.permissions(listLIZ);
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0wMa
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> list2, List<String> list3) {
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            Intrinsics.checkNotNullParameter(list3, "<unused var>");
                            KryptonPermissionService.Responder responder2 = responder;
                            if (responder2 != null) {
                                responder2.onResponse(z);
                            }
                        }
                    });
                }
            }
        });
        this.LIZIZ = hashtable;
    }

    @Override // com.bytedance.ies.bullet.lynx.init.ILynxCanvasConfig
    public final void init(final Application context, INativeLibraryLoader iNativeLibraryLoader) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
        LynxHelium.getInstance().init(context, iNativeLibraryLoader, C1792770we0.LIZ, new LynxHelium.PermissionHandler() { // from class: X.0wMb
            @Override // com.lynx.tasm.behavior.ui.canvas.LynxHelium.PermissionHandler
            public final boolean verifyHasPermission(String[] strArr) {
                if (strArr == null) {
                    return false;
                }
                return EzPermission.isAllGranted(this.LIZ.LIZ, (String[]) Arrays.copyOf(strArr, strArr.length));
            }

            @Override // com.lynx.tasm.behavior.ui.canvas.LynxHelium.PermissionHandler
            public final void requestPermissions(String[] strArr, final LynxHelium.OnPermissionListener onPermissionListener) {
                if (strArr != null && strArr.length != 0) {
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNull(topActivity);
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(topActivity, TokenCert.Companion.with("bpea-lynx_canvas_general_request_permission"));
                    ezPermissionRequestBuilderWith.permissions(ArraysKt___ArraysKt.toList(strArr));
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0wMc
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> list, List<String> list2) {
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            if (z) {
                                LynxHelium.OnPermissionListener onPermissionListener2 = onPermissionListener;
                                if (onPermissionListener2 != null) {
                                    onPermissionListener2.onPermissionGranted();
                                    return;
                                }
                                return;
                            }
                            LynxHelium.OnPermissionListener onPermissionListener3 = onPermissionListener;
                            if (onPermissionListener3 == null) {
                                return;
                            }
                            onPermissionListener3.onPermissionDenied();
                        }
                    });
                }
            }
        });
        LynxHelium.getInstance().setSmashUrlFallback("https://lf3-developer.bytemastatic.com/obj/developer/misc/", true);
        LynxHelium.getInstance().setEffectResourceDownloadInfo(strValueOf, "https://effect.snssdk.com/", true);
        ABManager aBManager = ABManager.getInstance();
        C1792790we2 c1792790we2 = C1792780we1.LIZ;
        C1792790we2 c1792790we22 = (C1792790we2) aBManager.getValueSafely(true, "lynx_service_experiments", 31744, C1792790we2.class, c1792790we2);
        if (c1792790we22 != null) {
            c1792790we2 = c1792790we22;
        }
        if (c1792790we2.LIZ()) {
            LynxHelium.getInstance().setPlayerFactory(new IHeliumPlayer.HeliumPlayerFactory() { // from class: X.0we3
                @Override // com.he.lynx.player.IHeliumPlayer.HeliumPlayerFactory
                public final IHeliumPlayer create() {
                    return new C1795560wiV(context);
                }
            });
        }
    }
}

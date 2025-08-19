package X;

import Y.ACallableS128S0200000_35;
import Y.AContinuationS680S0100000_35;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import bolts.Task;
import com.bytedance.android.live.browser.jsbridge.base.OpenMultiSelectPhotoLibraryResultModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443070nXy extends AbstractC1412530mki<C1443100nY1, OpenMultiSelectPhotoLibraryResultModel> implements InterfaceC1302640jtT {
    public static final TokenCert c = TokenCert.Companion.with("bpea-livescreenshotsharedialog_request_permission");
    public final WeakReference<Context> a;
    public int b;

    public C1443070nXy(WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        this.a = contextRef;
        this.b = IMPicInlineSdkPayload.DEFAULT;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0nXz] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        final Activity activity;
        String[] strArr;
        final C1443100nY1 params = (C1443100nY1) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getContext();
        if ((context2 instanceof Activity) && (context2 instanceof InterfaceC307850BvI)) {
            activity = (Activity) context2;
        } else {
            activity = null;
        }
        if (activity instanceof InterfaceC307850BvI) {
            ((InterfaceC307850BvI) activity).setOnLiveActivityResultListener(this);
            TokenCert tokenCert = c;
            final ?? r6 = new InterfaceC1443110nY2() { // from class: X.0nXz
                @Override // X.InterfaceC1443110nY2
                public final void LIZ() {
                    this.finishWithFailure(new Throwable("System permissionDenied."));
                }

                @Override // X.InterfaceC1443110nY2
                public final void LIZIZ() {
                    int iIntValue;
                    int iIntValue2;
                    Integer numLIZIZ = params.LIZIZ();
                    if (numLIZIZ != null) {
                        iIntValue = numLIZIZ.intValue();
                    } else {
                        iIntValue = 9;
                    }
                    C1443070nXy c1443070nXy = this;
                    Integer numLIZ = params.LIZ();
                    if (numLIZ != null) {
                        iIntValue2 = numLIZ.intValue();
                    } else {
                        iIntValue2 = IMPicInlineSdkPayload.DEFAULT;
                    }
                    c1443070nXy.b = iIntValue2;
                    ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).openMultiSelectPhotoLibraryForMultiLink(activity, 100200, iIntValue, this.b, "live_choose_photo", "live_album");
                }
            };
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
            } else if (i >= 33) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES"};
            } else {
                strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
            }
            final Context context3 = this.a.get();
            if (C197309121o.LJ(context3, (String[]) Arrays.copyOf(strArr, strArr.length))) {
                r6.LIZIZ();
                return;
            }
            Activity activityLIZ = C1295704vQ.LIZ(context3);
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            new C21244117y8(activityLIZ).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nY0
                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    r6.LIZIZ();
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    if (Build.VERSION.SDK_INT >= 34 && C197309121o.LJ(context3, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                        r6.LIZIZ();
                    } else {
                        r6.LIZ();
                    }
                }
            }, null, tokenCert, (String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Context is not support ILiveActivityResultListener, ctx = ");
        sb.append(activity);
        finishWithFailure(new Throwable(StringBuilderCache.release(sb)));
    }

    @Override // X.InterfaceC1302640jtT
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 100200) {
            if (i2 == -1 && intent != null) {
                try {
                    Task.callInBackground(new ACallableS128S0200000_35(this, intent.getParcelableArrayListExtra("key_choose_media_live_link_data"), 0)).continueWith(new AContinuationS680S0100000_35(this, 0), Task.UI_THREAD_EXECUTOR);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.ope76", "hmedres", "java/lang/Exception", ProfileManager.VERSION);
                    finishWithFailure(e);
                    return;
                }
            }
            finishWithFailure();
        }
    }
}

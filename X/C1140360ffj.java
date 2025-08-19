package X;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.goldbooster.ug_common.UgCommonService;
import com.ss.android.ugc.aweme.ug_common.IUgCommonService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ffj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140360ffj {
    public static final /* synthetic */ C1140360ffj LIZ = new C1140360ffj();

    public static InterfaceC5649022a LIZ() {
        IUgCommonService iUgCommonServiceLJ = UgCommonService.LJ();
        if (iUgCommonServiceLJ != null) {
            iUgCommonServiceLJ.LIZJ();
            return new InterfaceC5649022a() { // from class: X.0fyo
                @Override // X.InterfaceC5649022a
                public final void LIZ(final String tag, Context context, final String str, String str2, Map<String, String> map, Map<String, ? extends Object> map2, final InterfaceC1152290fyy interfaceC1152290fyy, final Function1<? super Boolean, Unit> function1) throws JSONException {
                    String strRelease;
                    FragmentActivity fragmentActivity;
                    Context currentActivity = context;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("snssdk");
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    sb.append(appContextManager.getAppId());
                    String str3 = "";
                    if (C1155940g4r.LJFF(str, StringBuilderCache.release(sb))) {
                        C779860Ubl.LIZJ("GoldLynxService", "openLynxPopup, is luckycat schema");
                        if (currentActivity == null) {
                            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        }
                        if (currentActivity instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) currentActivity;
                        } else {
                            fragmentActivity = null;
                        }
                        if (fragmentActivity == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("openPolarisLynxPopup failed, context=");
                            sb2.append(fragmentActivity);
                            C779860Ubl.LIZIZ("GoldLynxService", StringBuilderCache.release(sb2));
                            if (str != null) {
                                str3 = str;
                            }
                            C1152260fyv.LIZ(tag, str3, "luckycat", "context=null");
                            if (function1 != null) {
                                function1.invoke(Boolean.FALSE);
                                return;
                            }
                            return;
                        }
                        if (str != null && str.length() != 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("snssdk");
                            sb3.append(appContextManager.getAppId());
                            if (!C1155940g4r.LJFF(str, StringBuilderCache.release(sb3))) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("openPolarisLynxPopup failed, is not luckycat schema, schema=");
                                sb4.append(str);
                                C779860Ubl.LIZIZ("GoldLynxService", StringBuilderCache.release(sb4));
                                C1152260fyv.LIZ(tag, str, "luckycat", "isLuckyCatSchema=false");
                                if (function1 == null) {
                                    return;
                                }
                                function1.invoke(Boolean.FALSE);
                                return;
                            }
                            String redirectSchema = C1157360g79.LIZ().getRedirectSchema(str);
                            if (redirectSchema == null) {
                                redirectSchema = str;
                            }
                            if (map != null) {
                                for (Map.Entry<String, String> entry : map.entrySet()) {
                                    String key = entry.getKey();
                                    String value = entry.getValue();
                                    if (StringUtilsKt.isNonNullOrEmpty(key) && StringUtilsKt.isNonNullOrEmpty(value)) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(redirectSchema);
                                        sb5.append(key);
                                        sb5.append('=');
                                        sb5.append(value);
                                        redirectSchema = StringBuilderCache.release(sb5);
                                    }
                                }
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("openPolarisLynxPopup, targetSchema=");
                            sb6.append(redirectSchema);
                            C779860Ubl.LIZJ("GoldLynxService", StringBuilderCache.release(sb6));
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            C1155410g40 c1155410g40 = C1155410g40.b;
                            Intrinsics.checkNotNull(redirectSchema);
                            JSONObject jSONObject = new JSONObject();
                            if (map2 != null) {
                                for (Map.Entry<String, ? extends Object> entry2 : map2.entrySet()) {
                                    jSONObject.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            if (str2 != null) {
                                str3 = str2;
                            }
                            jSONObject.put("fe_data", str3);
                            if (ILuckyCatLynxPopupService.DefaultImpls.showPopup$default(c1155410g40, fragmentActivity, redirectSchema, jSONObject, new ILynxPopupCallback() { // from class: X.0fyu
                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onHide() {
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onStartLoad() {
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onShow() {
                                    InterfaceC1152290fyy interfaceC1152290fyy2 = interfaceC1152290fyy;
                                    if (interfaceC1152290fyy2 != null) {
                                        interfaceC1152290fyy2.onOpen();
                                    }
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onLoadSucceed() {
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("openPolarisLynxPopup success, cost=");
                                    sb7.append(jCurrentTimeMillis2);
                                    C779860Ubl.LIZJ("GoldLynxService", StringBuilderCache.release(sb7));
                                    C1152260fyv.LIZIZ(jCurrentTimeMillis2, tag, str, "luckycat");
                                    Function1<Boolean, Unit> function12 = function1;
                                    if (function12 != null) {
                                        function12.invoke(Boolean.TRUE);
                                    }
                                    InterfaceC1152290fyy interfaceC1152290fyy2 = interfaceC1152290fyy;
                                    if (interfaceC1152290fyy2 != null) {
                                        interfaceC1152290fyy2.onLoadSuccess();
                                    }
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onClose(int i) {
                                    InterfaceC1152290fyy interfaceC1152290fyy2 = interfaceC1152290fyy;
                                    if (interfaceC1152290fyy2 != null) {
                                        interfaceC1152290fyy2.onClose();
                                    }
                                }

                                @Override // com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback
                                public final void onLoadFailed(int i, String errorMsg) {
                                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("openPolarisLynxPopup fail, errorCode=");
                                    sb7.append(i);
                                    sb7.append(", errorMsg=");
                                    sb7.append(errorMsg);
                                    C779860Ubl.LIZIZ("GoldLynxService", StringBuilderCache.release(sb7));
                                    String str4 = tag;
                                    String str5 = str;
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("errorCode=");
                                    sb8.append(i);
                                    sb8.append(", errorMsg=");
                                    sb8.append(errorMsg);
                                    C1152260fyv.LIZ(str4, str5, "luckycat", StringBuilderCache.release(sb8));
                                    Function1<Boolean, Unit> function12 = function1;
                                    if (function12 != null) {
                                        function12.invoke(Boolean.FALSE);
                                    }
                                    InterfaceC1152290fyy interfaceC1152290fyy2 = interfaceC1152290fyy;
                                    if (interfaceC1152290fyy2 != null) {
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("errorCode:");
                                        sb9.append(i);
                                        sb9.append(" errorMsg:");
                                        sb9.append(errorMsg);
                                        interfaceC1152290fyy2.onLoadFailed(new Throwable(StringBuilderCache.release(sb9)));
                                    }
                                }
                            }, false, 16, null)) {
                                return;
                            }
                            C779860Ubl.LIZIZ("GoldLynxService", "openPolarisLynxPopup failed, result=false");
                            if (function1 == null) {
                                return;
                            }
                            function1.invoke(Boolean.FALSE);
                            return;
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("openPolarisLynxPopup failed, schema=");
                        sb7.append(str);
                        C779860Ubl.LIZIZ("GoldLynxService", StringBuilderCache.release(sb7));
                        if (str != null) {
                            str3 = str;
                        }
                        C1152260fyv.LIZ(tag, str3, "luckycat", "schema.isNullOrEmpty");
                        if (function1 == null) {
                            return;
                        }
                        function1.invoke(Boolean.FALSE);
                        return;
                    }
                    C779860Ubl.LIZJ("GoldLynxService", "openLynxPopup, is bullet schema");
                    if (currentActivity == null) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("openBulletLynxPopup failed, context=");
                        sb8.append(currentActivity);
                        C779860Ubl.LIZIZ("GoldLynxService", StringBuilderCache.release(sb8));
                        if (str != null) {
                            str3 = str;
                        }
                        C1152260fyv.LIZ(tag, str3, "bullet", "context=null");
                        if (function1 == null) {
                            return;
                        }
                        function1.invoke(Boolean.FALSE);
                        return;
                    }
                    if (str != null && str.length() != 0) {
                        BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
                        if (map != null) {
                            strRelease = str;
                            for (Map.Entry<String, String> entry3 : map.entrySet()) {
                                String key2 = entry3.getKey();
                                String value2 = entry3.getValue();
                                if (StringUtilsKt.isNonNullOrEmpty(key2) && StringUtilsKt.isNonNullOrEmpty(value2)) {
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append(strRelease);
                                    sb9.append(key2);
                                    sb9.append('=');
                                    sb9.append(value2);
                                    strRelease = StringBuilderCache.release(sb9);
                                }
                            }
                        } else {
                            strRelease = str;
                        }
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("openBulletLynxPopup, targetSchema=");
                        sb10.append(strRelease);
                        C779860Ubl.LIZJ("GoldLynxService", StringBuilderCache.release(sb10));
                        Uri uri = Uri.parse(strRelease);
                        final long jCurrentTimeMillis2 = System.currentTimeMillis();
                        BulletSdk bulletSdk = BulletSdk.INSTANCE;
                        Intrinsics.checkNotNull(uri);
                        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                        LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
                        if (map2 != null) {
                            for (Map.Entry<String, ? extends Object> entry4 : map2.entrySet()) {
                                lynxInitDataWrapper.put(entry4.getKey(), entry4.getValue());
                            }
                        }
                        if (str2 != null) {
                            str3 = str2;
                        }
                        lynxInitDataWrapper.put("fe_data", str3);
                        routerOpenConfig.setLynxInitData(lynxInitDataWrapper);
                        routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0fyt
                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onClose(IBulletUIComponent component) {
                                Intrinsics.checkNotNullParameter(component, "component");
                                InterfaceC1152290fyy interfaceC1152290fyy2 = interfaceC1152290fyy;
                                if (interfaceC1152290fyy2 != null) {
                                    interfaceC1152290fyy2.onClose();
                                }
                            }

                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onOpen(IBulletUIComponent component) {
                                Intrinsics.checkNotNullParameter(component, "component");
                                InterfaceC1152290fyy interfaceC1152290fyy2 = interfaceC1152290fyy;
                                if (interfaceC1152290fyy2 != null) {
                                    interfaceC1152290fyy2.onOpen();
                                }
                            }

                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onLoadSuccess(IBulletUIComponent component) {
                                Intrinsics.checkNotNullParameter(component, "component");
                                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("openBulletLynxPopup success, cost=");
                                sb11.append(jCurrentTimeMillis3);
                                C779860Ubl.LIZJ("GoldLynxService", StringBuilderCache.release(sb11));
                                C1152260fyv.LIZIZ(jCurrentTimeMillis3, tag, str, "bullet");
                                Function1<Boolean, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(Boolean.TRUE);
                                }
                                InterfaceC1152290fyy interfaceC1152290fyy2 = interfaceC1152290fyy;
                                if (interfaceC1152290fyy2 != null) {
                                    interfaceC1152290fyy2.onLoadSuccess();
                                }
                            }

                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                String stackTraceString = Log.getStackTraceString(throwable);
                                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("openBulletLynxPopup fail, t=");
                                sb11.append(stackTraceString);
                                C779860Ubl.LIZIZ("GoldLynxService", StringBuilderCache.release(sb11));
                                C1152260fyv.LIZ(tag, str, "bullet", stackTraceString);
                                Function1<Boolean, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(Boolean.FALSE);
                                }
                                InterfaceC1152290fyy interfaceC1152290fyy2 = interfaceC1152290fyy;
                                if (interfaceC1152290fyy2 != null) {
                                    interfaceC1152290fyy2.onLoadFailed(throwable);
                                }
                            }
                        });
                        if (bulletSdk.open(currentActivity, uri, routerOpenConfig, "default_bid")) {
                            return;
                        }
                        C779860Ubl.LIZIZ("GoldLynxService", "openBulletLynxPopup failed, result=false");
                        if (function1 == null) {
                            return;
                        }
                        function1.invoke(Boolean.FALSE);
                        return;
                    }
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("openBulletLynxPopup failed, schema=");
                    sb11.append(str);
                    C779860Ubl.LIZIZ("GoldLynxService", StringBuilderCache.release(sb11));
                    if (str != null) {
                        str3 = str;
                    }
                    C1152260fyv.LIZ(tag, str3, "bullet", "schema.isNullOrEmpty");
                    if (function1 == null) {
                        return;
                    }
                    function1.invoke(Boolean.FALSE);
                }
            };
        }
        return null;
    }
}

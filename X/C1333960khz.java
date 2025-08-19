package X;

import X.C1321670kOA;
import X.C1334050ki8;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.baichuan.nb_trade.core.AlibcTradeInitCallback;
import com.baichuan.nb_trade.trade.AlibcMiniTradeSDK;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.CommerceMainServiceUtil;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0khz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333960khz {
    public static final C1333960khz LIZ = new C1333960khz();

    public static void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1333970ki0.LIZ.getClass();
        try {
            if (SettingsManager.getInstance().getBooleanValue("enable_commerce_new_cert", false)) {
                CertServiceImpl.LJII().startBytedCertFlow(context, MapsKt__MapsKt.hashMapOf(TuplesKt.to("flow", "webcast_common"), TuplesKt.to(Scene.SCENE_SERVICE, "commerce")), new IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>() { // from class: X.0mxW
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                    public final /* bridge */ /* synthetic */ void onCertResult(int i, String str, BaseResult baseResult) {
                    }
                });
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.set.com238", "ena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ("aweme://aweme/zhima/commerce");
    }

    @JvmStatic
    public static final void LJIIIIZZ(Context context, String enterFrom) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        try {
            C1030360coJ c1030360coJLIZ = C1030390coM.LIZ();
            if (c1030360coJLIZ == null || (strLIZ = c1030360coJLIZ.LIZ()) == null || strLIZ.length() <= 0) {
                strLIZ = "aweme://webview/?url=https%3A%2F%2Fffh.jinritemai.com%2Ffalcon%2Fe_commerce%2Frn%2Fnew_eshop_toolbox%2F%3Fstatus_bar_color%3Dffffff%26status_font_dark%3D1%26hide_nav_bar%3D1%26loading_bgcolor%3Dffffff%26enter_from%3D$place_holder$&status_bar_color=ffffff&status_font_dark=1&hide_nav_bar=1&loading_bgcolor=ffffff&enter_from=$place_holder$&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel%3Dfe_rn_lyon_eshop_toolbox%26bundle%3Dindex.js%26module_name%3Dpage_eshop_toolbox%26status_bar_color%3Dffffff%26status_font_dark%3D1%26hide_nav_bar%3D1%26loading_bgcolor%3Dffffff%26enter_from%3D$place_holder$";
            }
            SmartRouter.buildRoute(context, StringsKt__StringsJVMKt.replace$default(strLIZ, "$place_holder$", enterFrom, false, 4, (Object) null)).open();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ro.com380", "requestForShoppingAccess", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
        }
    }

    public static void LIZ(Uri.Builder builder, String str, String str2) {
        builder.appendQueryParameter(str, C1027390cjW.LIZIZ(str2));
    }

    @JvmStatic
    public static final void LJ(String str, Map<String, String> options, Context context) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (!LIZIZ(LIZ, null, str, context, 1)) {
            return;
        }
        Intrinsics.checkNotNull(str);
        C029F c029fLIZ = C029G.LIZ(str);
        for (Map.Entry<String, String> entry : options.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                c029fLIZ.LIZ(key, value);
            }
        }
        String string = c029fLIZ.LIZIZ().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (ABManager.getInstance().getIntValue(true, "commerce_hybrid_use_bullet", 31744, 0) == 1) {
            string = BulletUriBuilder.LIZ(string, "e_commerce");
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(string);
    }

    public final void LIZJ(Activity fromAct, String str, Map map) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        if (LIZIZ(this, str, null, fromAct, 2) && str != null) {
            if (ABManager.getInstance().getIntValue(true, "commerce_hybrid_use_bullet", 31744, 0) == 1) {
                strLIZ = BulletUriBuilder.LIZ(str, "e_commerce");
            } else {
                strLIZ = str;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "http", false, 2, null)) {
                LJI(str, fromAct, "", false, true);
                return;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "aweme://webview/", false, 2, null)) {
                if (Uri.parse(strLIZ).getQueryParameter("rn_schema") != null && map != null) {
                    LJ(strLIZ, map, fromAct);
                    return;
                } else {
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(strLIZ);
                    return;
                }
            }
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIIZ(strLIZ);
        }
    }

    @JvmStatic
    public static final void LJI(String str, Activity fromAct, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        if (!LIZIZ(LIZ, str, null, fromAct, 2)) {
            return;
        }
        CommerceMainServiceUtil.LIZ().LIZJ(str, fromAct, str2, z, z2);
    }

    public static boolean LIZIZ(C1333960khz c1333960khz, String str, String str2, Context context, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            context = null;
        }
        c1333960khz.getClass();
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            if (context != null) {
                UIUtils.displayToast(context, R.string.network_unavailable);
                return false;
            }
            return false;
        }
        return true;
    }

    public static void LJFF(final Context fromAct, final String url, final String str, final String str2, final String str3, final String str4, final String str5, final Function2 function2) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        if (!TextUtils.isEmpty(url)) {
            C1321670kOA c1321670kOA = C1321670kOA.LIZ;
            Intrinsics.checkNotNull(url);
            c1321670kOA.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            if (ToolUtils.isInstalledApp(fromAct, "com.taobao.taobao")) {
                if (C1334050ki8.LJ) {
                    C1334050ki8.LJ = false;
                    try {
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                        AlibcMiniTradeSDK.asyncInit((Application) applicationContext, new AlibcTradeInitCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.util.TaobaoUtils$initBaichuanSDK$1
                            @Override // com.baichuan.nb_trade.core.AlibcTradeInitCallback
                            public void onSuccess() {
                                C1334050ki8.LIZLLL = true;
                                MonitorUtils.monitorEvent("goods_alibc_init_error_rate", new JSONObject().put("status", 0), null, null);
                                C1321670kOA c1321670kOA2 = C1321670kOA.LIZ;
                                Context context = fromAct;
                                String str6 = url;
                                String str7 = str;
                                String str8 = str2;
                                String str9 = str3;
                                String str10 = str4;
                                String str11 = str5;
                                Function2<Boolean, Boolean, Unit> function22 = function2;
                                c1321670kOA2.getClass();
                                C1321670kOA.LIZIZ(context, str6, str7, str8, str9, str10, str11, function22);
                            }

                            @Override // com.baichuan.nb_trade.core.AlibcTradeInitCallback
                            public void onFailure(int i, String msg) throws JSONException {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                C1334050ki8.LIZLLL = false;
                                C1321670kOA c1321670kOA2 = C1321670kOA.LIZ;
                                Context context = fromAct;
                                String str6 = url;
                                c1321670kOA2.getClass();
                                C1321670kOA.LIZ(context, str6);
                                Function2<Boolean, Boolean, Unit> function22 = function2;
                                if (function22 != null) {
                                    function22.invoke(Boolean.FALSE, Boolean.TRUE);
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("status", 1);
                                jSONObject.put("error_domain", "");
                                jSONObject.put("error_code", i);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("error_desc", msg);
                                MonitorUtils.monitorEvent("goods_alibc_init_error_rate", jSONObject, null, jSONObject2);
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.uti.tao", "inbai1sdk", "java/lang/Throwable", ProfileManager.VERSION);
                        MonitorUtils.monitorEvent("goods_alibc_init_error_rate", new JSONObject().put("status", 1), null, null);
                        ExceptionMonitor.ensureNotReachHere(th, "Baichuan SDK not init");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return;
                    }
                }
                if (C1334050ki8.LIZLLL) {
                    C1321670kOA.LIZIZ(fromAct, url, str, str2, str3, str4, str5, function2);
                    return;
                }
                C1321670kOA.LIZ(fromAct, url);
                if (function2 == null) {
                    return;
                }
                function2.invoke(Boolean.FALSE, Boolean.TRUE);
                return;
            }
            C1321670kOA.LIZ(fromAct, url);
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, Boolean.TRUE);
            }
        }
    }
}

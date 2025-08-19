package X;

import Y.ARunnableS170S0200000_39;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.core.AppLinkDataManager;
import com.ss.android.ad.applinksdk.interceptor.pack.PackageInterceptorManager;
import com.ss.android.ad.applinksdk.interceptor.url.UrlInterceptorManager;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19808412Vj {
    public static final C19808412Vj LIZ = new C19808412Vj();

    static {
        C12W1.LIZ.getClass();
    }

    @Deprecated(message = "请使用tryUrlAppLinkSync", replaceWith = @ReplaceWith(expression = "tryUrlAppLinkSync", imports = {}))
    public static AppLinkResult LIZ(Context context, C12VK appLinkModel, AppLinkEventConfig appLinkEventConfig) {
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        return LJ(context, appLinkModel, appLinkEventConfig, null, null);
    }

    public static AppLinkResult LIZJ(C12VK appLinkModel, AppLinkEventConfig appLinkEventConfig, C11ZY c11zy, List list) {
        C11ZY c11zy2;
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        appLinkModel.LJIILJJIL = 2;
        C19807512Va c19807512Va = new C19807512Va(appLinkModel, appLinkEventConfig);
        c19807512Va.LIZ = c11zy;
        if (c11zy != null && c11zy.LIZ && Build.VERSION.SDK_INT >= 26 && C19810012Vz.LJ() && (c11zy2 = c19807512Va.LIZ) != null && c11zy2.LIZIZ) {
            appLinkModel.LJIILL = 1;
        }
        Lazy lazy = PackageInterceptorManager.LIZ;
        C12W1.LIZ.getClass();
        Application application = C12W1.LJIIL;
        try {
            Lazy lazy2 = PackageInterceptorManager.LIZIZ;
            ((List) lazy2.getValue()).clear();
            ((List) lazy2.getValue()).addAll((List) PackageInterceptorManager.LIZ.getValue());
            if (list != null) {
                ((List) lazy2.getValue()).addAll(((List) lazy2.getValue()).size() - 1, list);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.int2.pac2.PackageInterceptorManager", "int", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new C12WB((List) PackageInterceptorManager.LIZIZ.getValue(), new C12W5(application, c19807512Va), 0).LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.12Vg] */
    public static boolean LJFF(final Context context, C12VK appLinkModel, AppLinkEventConfig appLinkEventConfig, final C12WV wechatLinkCallback) throws JSONException {
        Object objCreateFailure;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        Intrinsics.checkNotNullParameter(wechatLinkCallback, "wechatLinkCallback");
        C19809712Vw.LIZ = false;
        final C19807512Va c19807512Va = new C19807512Va(appLinkModel, appLinkEventConfig);
        Object obj = null;
        try {
            JSONObject jSONObject = new JSONObject();
            C12VM c12vm = c19807512Va.LIZLLL.LJIIJJI;
            if (c12vm != null) {
                numValueOf = Integer.valueOf(c12vm.LJ);
            } else {
                numValueOf = null;
            }
            JSONObject jSONObjectPutOpt = jSONObject.putOpt("wc_skip_type", numValueOf);
            C12VM c12vm2 = c19807512Va.LIZLLL.LJIIJJI;
            if (c12vm2 != null) {
                numValueOf2 = Integer.valueOf(c12vm2.LJFF);
            } else {
                numValueOf2 = null;
            }
            objCreateFailure = jSONObjectPutOpt.putOpt("wc_open_method", numValueOf2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.co.AppLinkEventHandler", "sendOpenWechatClickEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C19808612Vl.LIZJ("open_wechat_click", (JSONObject) obj, c19807512Va);
        if (context != null && C19809712Vw.LIZ(context)) {
            C12VM c12vm3 = appLinkModel.LJIIJJI;
            if (c12vm3 == null) {
                C19809712Vw.LIZJ(c19807512Va, 6, wechatLinkCallback);
                return false;
            }
            Intrinsics.checkNotNull(c12vm3);
            if (c12vm3.LJIIIIZZ.length() > 0) {
                C19809712Vw.LIZIZ(context, wechatLinkCallback, c19807512Va);
                return true;
            }
            C0H8V.LIZIZ(new ARunnableS170S0200000_39(c19807512Va, wechatLinkCallback, 0), 1000L);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.putOpt("unity_label", "wechat_request");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.AppLinkEventHandler", "sendWechatRequestEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            C19808612Vl.LIZJ("applink_unity", jSONObject2, c19807512Va);
            C12W1.LIZ.getClass();
            if (C12W1.LJII == null) {
                C12W1.LJII = new C19807812Vd();
            }
            C12WI c12wi = C12W1.LJII;
            Intrinsics.checkNotNull(c12wi);
            c12wi.LIZ(c12vm3.LIZLLL, c12vm3, new InterfaceC19807912Ve() { // from class: X.12Vg
                @Override // X.InterfaceC19807912Ve
                public final void onError(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C19809712Vw.LIZJ(c19807512Va, 1, wechatLinkCallback);
                }

                @Override // X.InterfaceC19807912Ve
                public final void onResponse(String response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    C19807512Va nativeAppLinkModel = c19807512Va;
                    C12WV wechatLinkCallback2 = wechatLinkCallback;
                    Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
                    Intrinsics.checkNotNullParameter(wechatLinkCallback2, "wechatLinkCallback");
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(response).optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            C12VM c12vm4 = nativeAppLinkModel.LIZLLL.LJIIJJI;
                            Intrinsics.checkNotNull(c12vm4);
                            String strOptString = jSONObjectOptJSONObject.optString("userName");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "data.optString(\"userName\")");
                            c12vm4.getClass();
                            c12vm4.LJIIIIZZ = strOptString;
                            C12VM c12vm5 = nativeAppLinkModel.LIZLLL.LJIIJJI;
                            Intrinsics.checkNotNull(c12vm5);
                            String strOptString2 = jSONObjectOptJSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "data.optString(\"path\")");
                            c12vm5.getClass();
                            c12vm5.LJIIIZ = strOptString2;
                        }
                        C12VM c12vm6 = nativeAppLinkModel.LIZLLL.LJIIJJI;
                        if (c12vm6 == null || c12vm6.LJIIIIZZ.length() <= 0) {
                            C19809712Vw.LIZJ(nativeAppLinkModel, 1, wechatLinkCallback2);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.ad.app65.co.OpenWechatUtils", "parseWechatResponse", "java/lang/Exception", ProfileManager.VERSION);
                        C19809712Vw.LIZJ(nativeAppLinkModel, 1, wechatLinkCallback2);
                    }
                    C19809712Vw.LIZIZ(context, wechatLinkCallback, c19807512Va);
                }
            });
            return true;
        }
        C19809712Vw.LIZJ(c19807512Va, 5, wechatLinkCallback);
        return false;
    }

    public static AppLinkResult LIZIZ(Context context, C12VK appLinkModel, AppLinkEventConfig appLinkEventConfig, C11ZY c11zy) throws JSONException {
        Object objCreateFailure;
        String str = "open_url_app";
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        if (context == null) {
            C12W1.LIZ.getClass();
            context = C12W1.LJIIL;
            if (context == null) {
                AppLinkResult.Type.Companion.getClass();
                AppLinkResult.Message.Companion.getClass();
                return new AppLinkResult(-1, 15);
            }
        }
        Intent intent = appLinkModel.LJIILIIL;
        if (intent == null) {
            AppLinkResult.Type.Companion.getClass();
            AppLinkResult.Message.Companion.getClass();
            return new AppLinkResult(-1, 31);
        }
        appLinkModel.LJIILJJIL = 3;
        C19807512Va c19807512Va = new C19807512Va(appLinkModel, appLinkEventConfig);
        c19807512Va.LIZ = c11zy;
        if (c11zy != null && c11zy.LIZ && Build.VERSION.SDK_INT >= 26 && C19810012Vz.LJ()) {
            appLinkModel.LJIILL = 1;
        }
        Object obj = null;
        C19808612Vl.LIZJ("applink_click", null, c19807512Va);
        C19808612Vl.LJIIIZ("bdal_applink_intent_click", new JSONObject());
        AppLinkResult appLinkResultLIZ = C19808712Vm.LIZ(context, intent, c19807512Va);
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = c19807512Va.LJ.LIZJ;
            if (str2 == null) {
                str2 = "open_url_app";
            }
            jSONObject.putOpt("user_label", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.AppLinkManager", "tryIntentAppLink", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject.putOpt("user_label", e.getMessage());
        }
        if (appLinkResultLIZ.LIZ()) {
            C19808612Vl.LJIIIZ("bdal_applink_intetn_url_app_success", jSONObject);
        } else {
            C19808612Vl.LJIIIZ("bdal_applink_intent_url_app_fail", jSONObject);
        }
        if (appLinkResultLIZ.LIZ()) {
            JSONObject[] jSONObjectArr = new JSONObject[3];
            jSONObjectArr[0] = C19808612Vl.LIZ(c19807512Va);
            JSONObject jSONObject2 = new JSONObject();
            try {
                String str3 = c19807512Va.LJ.LIZJ;
                if (str3 != null) {
                    str = str3;
                }
                jSONObject2.putOpt("user_label", str);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ad.app65.co.ope162", "handleResult$applinksdk_release", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject2.putOpt("user_label", e2.getMessage());
            }
            jSONObjectArr[1] = jSONObject2;
            jSONObjectArr[2] = c19807512Va.LJ.LJII;
            C19808612Vl.LJIIIZ("bdal_applink_intent_url_app_user", C19809412Vt.LIZLLL(jSONObjectArr));
            C19808612Vl.LJI(c19807512Va);
            C19807612Vb.LIZ.getClass();
            C19807612Vb.LIZ(c19807512Va);
            C19810012Vz.LIZ(c19807512Va);
            C19808912Vo.LIZJ(c19807512Va);
            return appLinkResultLIZ;
        }
        try {
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("open_fail_message", Integer.valueOf(appLinkResultLIZ.LIZIZ)).putOpt("open_url", c19807512Va.LIZLLL.LJFF).putOpt("applink_jump_type", Integer.valueOf(c19807512Va.LIZLLL.LJIILJJIL));
            String str4 = c19807512Va.LJ.LIZJ;
            if (str4 != null) {
                str = str4;
            }
            objCreateFailure = jSONObjectPutOpt.putOpt("user_label", str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.co.ope162", "handleResult$applinksdk_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C19808612Vl.LJIIIZ("bdal_applink_open_fail", (JSONObject) obj);
        return appLinkResultLIZ;
    }

    public static AppLinkResult LJ(Context context, C12VK appLinkModel, AppLinkEventConfig appLinkEventConfig, C11ZY c11zy, List list) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        if (context == null) {
            C12W1.LIZ.getClass();
            context = C12W1.LJIIL;
        }
        AppLinkDataManager.AppLinkDataCache appLinkDataCache = AppLinkDataManager.LIZ;
        C12W1.LIZ.getClass();
        if (C12W1.LIZ().getSetting().optInt("enable_revise_data", 1) == 1 && appLinkModel.LIZLLL) {
            if (AppLinkDataManager.LIZ.get((Object) Long.valueOf(appLinkModel.LIZIZ)) != null) {
                String str3 = appLinkModel.LJ;
                if (str3 != null && str3.length() != 0 && (str2 = appLinkModel.LJ) != null) {
                    try {
                        new JSONObject(str2);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.AppLinkDataManager", "isJSON", "org/json/JSONException", ProfileManager.VERSION);
                    }
                } else {
                    appLinkModel.LJ = null;
                    C12W7.LIZ("revise logExtra");
                }
            }
        }
        appLinkModel.LJIILJJIL = 1;
        C19807512Va c19807512Va = new C19807512Va(appLinkModel, appLinkEventConfig);
        if (c11zy != null) {
            c11zy.LIZLLL = false;
        }
        c19807512Va.LIZ = c11zy;
        if (c11zy != null && c11zy.LIZ && Build.VERSION.SDK_INT >= 26 && C19810012Vz.LJ()) {
            appLinkModel.LJIILL = 1;
        }
        C12W1 c12w1 = C12W1.LIZ;
        C12WZ c12wz = appLinkModel.LJIIL;
        c12w1.getClass();
        C12W1.LJIIJ = c12wz;
        AppLinkResult appLinkResultLIZ = UrlInterceptorManager.LIZ(c19807512Va, context, list);
        if (c11zy != null && c11zy.LIZJ && !appLinkResultLIZ.LIZ() && (str = appLinkModel.LJI) != null && str.length() != 0) {
            int i = appLinkResultLIZ.LIZIZ;
            AppLinkResult.Message.Companion.getClass();
            if (i == 15 || appLinkResultLIZ.LIZIZ == 12) {
                c11zy.LJI = true;
            }
            return LIZJ(appLinkModel, appLinkEventConfig, c11zy, list);
        }
        return appLinkResultLIZ;
    }

    public static void LIZLLL(Context context, C12VK appLinkModel, AppLinkEventConfig appLinkEventConfig, C11ZY actionConfig, List list, InterfaceC19563611Zf interfaceC19563611Zf) {
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        if (context == null) {
            C12W1.LIZ.getClass();
            context = C12W1.LJIIL;
        }
        appLinkModel.LJIILJJIL = 4;
        C19807512Va c19807512Va = new C19807512Va(appLinkModel, appLinkEventConfig);
        actionConfig.LIZLLL = true;
        c19807512Va.LIZ = actionConfig;
        c19807512Va.LIZIZ = interfaceC19563611Zf;
        if (actionConfig.LIZ && Build.VERSION.SDK_INT >= 26 && C19810012Vz.LJ()) {
            appLinkModel.LJIILL = 1;
        }
        UrlInterceptorManager.LIZ(c19807512Va, context, list);
    }
}

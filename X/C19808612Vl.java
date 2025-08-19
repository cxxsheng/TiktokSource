package X;

import O.O;
import android.app.Application;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.constant.AppLinkSettingValues;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19808612Vl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI(C19807512Va nativeAppLinkModel) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        C12W1 c12w1 = C12W1.LIZ;
        Boolean bool = Boolean.TRUE;
        c12w1.getClass();
        C12W1.LJIIJJI = bool;
        String str = nativeAppLinkModel.LJ.LIZJ;
        if (str == null) {
            str = "open_url_app";
        }
        LIZJ(str, new JSONObject(), nativeAppLinkModel);
        try {
            objCreateFailure = new JSONObject().putOpt("rit", C19809412Vt.LIZ(nativeAppLinkModel.LIZLLL.LJ));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.co.AppLinkEventHandler", "sendOpenUrlAppEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        LJIIIZ("bdal_applink_open_app", (JSONObject) objCreateFailure);
    }

    /* JADX WARN: Type inference failed for: r0v74, types: [X.12Wb] */
    /* JADX WARN: Type inference failed for: r0v75, types: [X.12Wb] */
    public static JSONObject LIZ(C19807512Va nativeAppLinkModel) throws JSONException {
        int i;
        String str;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        JSONObject jSONObject = new JSONObject();
        try {
            Integer num = nativeAppLinkModel.LIZLLL.LJIILLIIL;
            if (num != null && num.intValue() == 2) {
                i = 2;
            } else {
                i = 1;
            }
            jSONObject.putOpt("applink_sdk", Integer.valueOf(i));
            jSONObject.putOpt("android_int", Integer.valueOf(Build.VERSION.SDK_INT));
            C12W1.LIZ.getClass();
            if (C12W1.LJI == null) {
                C12W1.LJI = new Object() { // from class: X.12Wb
                };
            }
            C19810212Wb c19810212Wb = C12W1.LJI;
            Intrinsics.checkNotNull(c19810212Wb);
            c19810212Wb.getClass();
            JSONObject jSONObjectLIZIZ = null;
            jSONObject.putOpt("rom_name", null);
            if (C12W1.LJI == null) {
                C12W1.LJI = new Object() { // from class: X.12Wb
                };
            }
            C19810212Wb c19810212Wb2 = C12W1.LJI;
            Intrinsics.checkNotNull(c19810212Wb2);
            c19810212Wb2.getClass();
            jSONObject.putOpt("rom_version", null);
            jSONObject.putOpt("open_url", nativeAppLinkModel.LIZLLL.LJFF);
            jSONObject.putOpt("raw_back_url", nativeAppLinkModel.LIZLLL.LJII);
            jSONObject.putOpt("group_id", Long.valueOf(nativeAppLinkModel.LIZLLL.LIZJ));
            jSONObject.putOpt("jump_type", Integer.valueOf(nativeAppLinkModel.LIZLLL.LJIILJJIL));
            jSONObject.putOpt("applink_jump_type", Integer.valueOf(nativeAppLinkModel.LIZLLL.LJIILJJIL));
            jSONObject.putOpt("applink_background_link", nativeAppLinkModel.LIZLLL.LJIILL);
            jSONObject.putOpt("sdk_name", "applink_ad");
            jSONObject.putOpt("sdk_version", "1.2.20");
            String[] strArr = new String[2];
            AppLinkEventConfig appLinkEventConfig = nativeAppLinkModel.LJ;
            if (appLinkEventConfig != null) {
                str = appLinkEventConfig.LIZLLL;
            } else {
                str = null;
            }
            strArr[0] = str;
            strArr[1] = "embeded_ad";
            jSONObject.putOpt("original_tag", C19809412Vt.LIZIZ(strArr));
            if (nativeAppLinkModel.LIZLLL.LJIIIIZZ) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.putOpt("is_from_lp", Integer.valueOf(i2));
            if (nativeAppLinkModel.LIZLLL.LJIIIZ) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.putOpt("if_auto_open", Integer.valueOf(i3));
            if (nativeAppLinkModel.LIZLLL.LJIIJ) {
                jSONObject.putOpt("if_prevented", 1);
            }
            String str2 = nativeAppLinkModel.LIZLLL.LJFF;
            if (str2 != null) {
                if (C19809412Vt.LIZJ(str2)) {
                    jSONObject.putOpt("is_quick_app", 1);
                } else {
                    jSONObject.putOpt("is_quick_app", 0);
                }
            }
            if (C12W1.LIZ().getSetting().optBoolean("use_new_chain", false)) {
                jSONObject.putOpt("is_code_refactor", 1);
            } else {
                jSONObject.putOpt("is_code_refactor", 0);
            }
            jSONObject.putOpt("auto_intercept_mode", Integer.valueOf(((Number) AppLinkSettingValues.LIZIZ.getValue()).intValue()));
            jSONObject.putOpt("in_auto_intercept_allow_list", Boolean.valueOf(nativeAppLinkModel.LIZLLL.LIZ));
            C12VK c12vk = nativeAppLinkModel.LIZLLL;
            C12WK c12wk = C12W1.LIZJ;
            if (c12wk != null) {
                jSONObjectLIZIZ = c12wk.LIZIZ(c12vk);
            }
            if (jSONObjectLIZIZ != null) {
                Iterator<String> itKeys = jSONObjectLIZIZ.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.putOpt(next, jSONObjectLIZIZ.get(next));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.AppLinkEventHandler", "gbasj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public static void LIZLLL(String str, String str2) {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject().putOpt("open_fail_message", str2).putOpt("open_url", str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.co.AppLinkEventHandler", "sendMiMarketFailEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        LJIIIZ("bdal_applink_open_fail", (JSONObject) objCreateFailure);
    }

    public static void LJFF(String message, C19807512Va nativeAppLinkModel) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("msg", message);
            jSONObject.putOpt("unity_label", "applink_sdk_error");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.AppLinkEventHandler", "sendOpenAppErrorEvent", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZJ("applink_unity", jSONObject, nativeAppLinkModel);
    }

    public static void LJIIIZ(String label, JSONObject jSONObject) {
        String appId;
        String packageName;
        Intrinsics.checkNotNullParameter(label, "label");
        if (jSONObject == null) {
            return;
        }
        C12W1.LIZ.getClass();
        InterfaceC19810112Wa interfaceC19810112Wa = C12W1.LJIIIZ;
        if (interfaceC19810112Wa == null || (appId = interfaceC19810112Wa.getAppId()) == null) {
            appId = "--";
        }
        jSONObject.put(Constants.APP_ID, appId);
        Application application = C12W1.LJIIL;
        if (application != null) {
            packageName = application.getPackageName();
        } else {
            packageName = null;
        }
        jSONObject.put(Constants.PACKAGE_NAME, packageName);
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BaseSdkServiceManager.getService$default(C12W6.a, IAdEventDepend.class, null, 2, null);
        if (iAdEventDepend != null) {
            iAdEventDepend.onEventV3(label, jSONObject);
        }
    }

    public static void LJII(C19807512Va nativeAppLinkModel, int i) {
        Object objCreateFailure;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        Object obj = null;
        try {
            JSONObject jSONObject = new JSONObject();
            C12VM c12vm = nativeAppLinkModel.LIZLLL.LJIIJJI;
            if (c12vm != null) {
                numValueOf = Integer.valueOf(c12vm.LJ);
            } else {
                numValueOf = null;
            }
            JSONObject jSONObjectPutOpt = jSONObject.putOpt("wc_skip_type", numValueOf);
            C12VM c12vm2 = nativeAppLinkModel.LIZLLL.LJIIJJI;
            if (c12vm2 != null) {
                numValueOf2 = Integer.valueOf(c12vm2.LJFF);
            } else {
                numValueOf2 = null;
            }
            objCreateFailure = jSONObjectPutOpt.putOpt("wc_open_method", numValueOf2).putOpt(PushMessageHelper.ERROR_TYPE, Integer.valueOf(i));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.co.AppLinkEventHandler", "sendOpenWechatFailedEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        LIZJ("open_wechat_failed", (JSONObject) obj, nativeAppLinkModel);
    }

    public static void LJIIIIZZ(C19807512Va nativeAppLinkModel, int i) {
        Object objCreateFailure;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        Object obj = null;
        try {
            JSONObject jSONObject = new JSONObject();
            C12VM c12vm = nativeAppLinkModel.LIZLLL.LJIIJJI;
            if (c12vm != null) {
                numValueOf = Integer.valueOf(c12vm.LJ);
            } else {
                numValueOf = null;
            }
            JSONObject jSONObjectPutOpt = jSONObject.putOpt("wc_skip_type", numValueOf);
            C12VM c12vm2 = nativeAppLinkModel.LIZLLL.LJIIJJI;
            if (c12vm2 != null) {
                numValueOf2 = Integer.valueOf(c12vm2.LJFF);
            } else {
                numValueOf2 = null;
            }
            objCreateFailure = jSONObjectPutOpt.putOpt("wc_open_method", numValueOf2).putOpt("success_type", Integer.valueOf(i));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.co.AppLinkEventHandler", "sendOpenWechatSuccessEvent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        LIZJ("open_wechat_success", (JSONObject) obj, nativeAppLinkModel);
    }

    public static void LIZIZ(C12W4 c12w4, C12VK c12vk) throws JSONException {
        JSONObject jSONObjectLIZ;
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BaseSdkServiceManager.getService$default(C12W6.a, IAdEventDepend.class, null, 2, null);
        if (iAdEventDepend instanceof C12W9) {
            if (c12w4.LJIIJ) {
                C12WH c12wh = ((C12W9) iAdEventDepend).LIZ;
                if (c12wh != null) {
                    c12wh.onV3Event(c12w4);
                    return;
                }
                return;
            }
            C12WH c12wh2 = ((C12W9) iAdEventDepend).LIZ;
            if (c12wh2 == null) {
                return;
            }
            c12wh2.onV1Event(c12w4);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("refer", c12w4.LJIIIZ);
            if (c12w4.LIZLLL) {
                JSONObject jSONObject2 = c12w4.LJII;
                if (jSONObject2 != null) {
                    jSONObject.putOpt("ad_extra_data", String.valueOf(jSONObject2));
                }
                String str = c12w4.LJI;
                if (str != null) {
                    jSONObject.putOpt("log_extra", str);
                }
            } else {
                JSONObject jSONObject3 = c12w4.LJII;
                if (jSONObject3 != null) {
                    jSONObject.putOpt(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                }
            }
            Object obj = c12w4.LJIIIIZZ;
            if (obj instanceof JSONObject) {
                jSONObject = C19809412Vt.LIZLLL(jSONObject, (JSONObject) obj);
            }
            C12W1.LIZ.getClass();
            C12WK c12wk = C12W1.LIZJ;
            if (c12wk != null && (jSONObjectLIZ = c12wk.LIZ(c12vk)) != null) {
                jSONObject = C19809412Vt.LIZLLL(jSONObject, jSONObjectLIZ);
            }
            if (iAdEventDepend == null) {
                return;
            }
            iAdEventDepend.onAdEvent(c12w4.LIZIZ, c12w4.LIZJ, c12w4.LJ, 0L, jSONObject, "umeng");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.AppLinkEventHandler", "oe", "java/lang/Exception", ProfileManager.VERSION);
            C12W7.LIZIZ("AppLinkEventHandler onAdEvent", e);
        }
    }

    public static void LJ(boolean z, C19807512Va nativeAppLinkModel, JSONObject jSONObject) {
        String str;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        C12W1.LIZ.getClass();
        C12W1.LJIIJJI = null;
        if (z) {
            str = nativeAppLinkModel.LJ.LIZ;
            if (str == null) {
                str = "deeplink_success";
            }
        } else {
            str = nativeAppLinkModel.LJ.LIZIZ;
            if (str == null) {
                str = "deeplink_failed";
            }
        }
        LIZJ(str, jSONObject, nativeAppLinkModel);
    }

    public static void LIZJ(String str, JSONObject jSONObject, C19807512Va c19807512Va) {
        String strLIZIZ;
        String appId;
        Integer num;
        C12WA c12wa;
        String str2 = c19807512Va.LIZLLL.LJ;
        String str3 = "embeded_ad";
        if (C19809912Vy.LIZIZ(str2)) {
            strLIZIZ = "embeded_ad";
        } else {
            strLIZIZ = C19809412Vt.LIZIZ(c19807512Va.LJ.LIZLLL, "embeded_ad");
        }
        List<String> list = C0WAV.LIZJ;
        if (((ArrayList) list).isEmpty()) {
            JSONArray jSONArrayOptJSONArray = C0WAV.LIZ().optJSONArray("app_link_default_tag_list");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    List<String> list2 = C0WAV.LIZJ;
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "tagJsonArray.optString(i)");
                    ((ArrayList) list2).add(strOptString);
                }
                list = C0WAV.LIZJ;
            }
        } else {
            list = C0WAV.LIZJ;
        }
        InterfaceC19810112Wa interfaceC19810112Wa = C12W1.LJIIIZ;
        if (interfaceC19810112Wa == null || (appId = interfaceC19810112Wa.getAppId()) == null) {
            appId = "--";
        }
        if (!list.contains(appId) && ((c12wa = C19585611dD.LIZ.get()) == null || c12wa.LJ() != 1)) {
            str3 = strLIZIZ;
        }
        try {
            if (C0WAV.LIZ().optInt("enable_download_user_point", 0) == 0 && (num = c19807512Va.LIZLLL.LJIILLIIL) != null && num.intValue() == 2 && (c19807512Va.LIZJ == 0 || str2 == null || str2.length() == 0)) {
                new StringBuilder();
                LJIIIZ(O.C("bdal_applink_", str), C19809412Vt.LIZLLL(LIZ(c19807512Va), jSONObject, c19807512Va.LJ.LJII));
                return;
            }
            C19809512Vu c19809512Vu = new C19809512Vu();
            C12W4 c12w4 = c19809512Vu.LIZ;
            c12w4.LIZIZ = str3;
            c12w4.LIZJ = str;
            C12VK c12vk = c19807512Va.LIZLLL;
            c12w4.LIZLLL = c12vk.LIZLLL;
            c12w4.LJ = c19807512Va.LIZJ;
            c12w4.LJFF = c12vk.LIZJ;
            c12w4.LJI = str2;
            AppLinkEventConfig appLinkEventConfig = c19807512Va.LJ;
            c12w4.LJIIIZ = appLinkEventConfig.LJ;
            c12w4.LJIIIIZZ = appLinkEventConfig.LJIIJ;
            JSONObject jSONObjectLIZLLL = C19809412Vt.LIZLLL(LIZ(c19807512Va), jSONObject, c19807512Va.LJ.LJII);
            C12W4 c12w42 = c19809512Vu.LIZ;
            c12w42.LJII = jSONObjectLIZLLL;
            c12w42.LJIIJ = c19807512Va.LJ.LJI;
            LIZIZ(c19809512Vu.LIZ(), c19807512Va.LIZLLL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.AppLinkEventHandler", "sene", "java/lang/Exception", ProfileManager.VERSION);
            C12W7.LIZIZ("onEvent", e);
        }
    }
}

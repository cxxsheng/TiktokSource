package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12EX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12EX {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        String str;
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        if (c19766412Ff != null) {
            str = c19766412Ff.LJFF;
        } else {
            str = null;
        }
        return !LIZJ(str);
    }

    public static boolean LIZIZ() {
        if (LIZ() && LJIIIIZZ(C1881280ywl.LIZ.LIZ)) {
            return true;
        }
        return false;
    }

    public static int LJFF(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "navigation_bar_height", "dimen", "android")) > 0) {
            return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static int[] LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
    }

    public static int LJII(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android")) > 0) {
            return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static boolean LIZJ(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (str == null) {
            return false;
        }
        try {
            String strOptString = new JSONObject(str).optString("compliance_data");
            if (strOptString == null || (jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject("ad")) == null) {
                return false;
            }
            if (jSONObjectOptJSONObject.optInt("appstore_permit") != 1) {
                return false;
            }
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.ut.adx", "dowexe3com17i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static String LJ(XGroundPlayer xGroundPlayer) {
        String debugInfo;
        if (xGroundPlayer == null) {
            return "";
        }
        try {
            debugInfo = xGroundPlayer.getDebugInfo();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad_.ut.adx", "getLogId$ad_xplayer_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (debugInfo == null) {
            debugInfo = "";
        }
        try {
            String strOptString = new JSONObject(debugInfo).optString("log_id");
            Intrinsics.checkNotNull(strOptString);
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.ut.adx", "getLogId$ad_xplayer_impl_release", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean LJIIIIZZ(C19766412Ff c19766412Ff) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = null;
        if (c19766412Ff != null) {
            str = c19766412Ff.LJI;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (c19766412Ff != null) {
                str2 = c19766412Ff.LJIJJLI;
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                if (c19766412Ff != null) {
                    str3 = c19766412Ff.LJIL;
                } else {
                    str3 = null;
                }
                if (!TextUtils.isEmpty(str3)) {
                    if (c19766412Ff != null) {
                        str4 = c19766412Ff.LJJ;
                    } else {
                        str4 = null;
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        if (c19766412Ff != null) {
                            str5 = c19766412Ff.LJJI;
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LJIIJ(int i, Context context) {
        if (context != null) {
            DmtToast.makeNeutralToast(context, i).show();
        }
    }

    public static void LJIIIZ(boolean z, View... views) {
        int i;
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
    }

    public static boolean LIZLLL(Context context, C19766412Ff c19766412Ff) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c19766412Ff != null) {
            str = c19766412Ff.LJFF;
        } else {
            str = null;
        }
        if (!LIZJ(str) && !LJIIIIZZ(c19766412Ff)) {
            if (c19766412Ff == null || (str2 = c19766412Ff.LJIIJJI) == null) {
                str2 = "";
            }
            SmartRouter.buildRoute(context, str2).open();
            return true;
        }
        return false;
    }
}

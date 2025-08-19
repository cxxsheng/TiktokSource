package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.android.rifle.container.RifleContainerActivity;
import com.bytedance.ies.android.rifle.router.handler.ThirdAppOpenUrlHandler;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qX7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557860qX7 {
    @JvmStatic
    public static final C1557980qXJ LIZIZ(Context context, final C1558000qXL params) {
        C1558030qXO c1558030qXO = new C1558030qXO(context);
        Intrinsics.checkNotNullParameter(params, "params");
        C1557980qXJ c1557980qXJ = c1558030qXO.LIZ;
        c1557980qXJ.getClass();
        c1557980qXJ.LIZJ = params;
        C1557980qXJ c1557980qXJ2 = c1558030qXO.LIZ;
        c1557980qXJ2.getClass();
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        c1557980qXJ2.LIZ = context;
        c1558030qXO.LIZ(new AbstractC1557970qXI() { // from class: X.0qX9
            @Override // X.InterfaceC1558140qXZ
            public final boolean canHandle() {
                if (LIZJ().LIZIZ.LIZ.length() == 0) {
                    return false;
                }
                if (!StringsKt__StringsJVMKt.startsWith(LIZJ().LIZIZ.LIZ, "http://", true) && !StringsKt__StringsJVMKt.startsWith(LIZJ().LIZIZ.LIZ, "https://", true)) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1558140qXZ
            public final boolean LIZ() {
                boolean z;
                Intent intent = new Intent(LIZIZ(), (Class<?>) RifleContainerActivity.class);
                Uri uriBuild = Uri.parse(LIZJ().LIZIZ.LIZ);
                if (!LIZJ().LIZIZ.LIZLLL.isEmpty()) {
                    Uri.Builder builderBuildUpon = Uri.parse(LIZJ().LIZIZ.LIZ).buildUpon();
                    for (Map.Entry<String, String> entry : LIZJ().LIZIZ.LIZLLL.entrySet()) {
                        builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                    uriBuild = builderBuildUpon.build();
                }
                intent.setData(uriBuild);
                if (!TextUtils.equals(uriBuild.getQueryParameter("launch_mode"), "standard")) {
                    intent.addFlags(268435456);
                }
                if (LIZJ().LIZIZ.LIZIZ.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    intent.putExtra(MiPushMessage.KEY_TITLE, LIZJ().LIZIZ.LIZIZ);
                } else {
                    intent.putExtra(MiPushMessage.KEY_TITLE, " ");
                    intent.putExtra("use_webview_title", true);
                }
                intent.putExtra("show_report", LIZJ().LIZIZ.LJFF);
                intent.putExtra("bundle_app_ad_from", LIZJ().LIZIZ.LJIIJJI);
                if (LIZJ().LIZ.LIZ != 0) {
                    intent.putExtra("ad_id", LIZJ().LIZ.LIZ);
                    intent.putExtra("creative_id", String.valueOf(LIZJ().LIZ.LIZ));
                    LJFF(intent, "ad_type", LIZJ().LIZ.LIZJ);
                    intent.putExtra("ad_system_origin", LIZJ().LIZ.LIZLLL);
                    LJFF(intent, "bundle_download_app_log_extra", LIZJ().LIZ.LIZIZ);
                }
                intent.putExtra("bundle_disable_download_dialog", LIZJ().LJ.LIZLLL);
                if (LIZJ().LJ.LIZ.length() > 0) {
                    intent.putExtra("bundle_download_url", LIZJ().LJ.LIZ);
                    LJFF(intent, Constants.PACKAGE_NAME, LIZJ().LJ.LIZIZ);
                    intent.putExtra("bundle_is_from_app_ad", LIZJ().LJ.LJ);
                    LJFF(intent, "bundle_ad_quick_app_url", LIZJ().LJ.LIZJ);
                    intent.putExtra("bundle_download_app_name", LIZJ().LJ.LJFF);
                    intent.putExtra("bundle_download_app_icon", LIZJ().LJ.LJI);
                    intent.putExtra("bundle_download_mode", LIZJ().LJ.LJII);
                    intent.putExtra("bundle_link_mode", LIZJ().LJ.LJIIIIZZ);
                    intent.putExtra("bundle_support_multiple_download", LIZJ().LJ.LJIIIZ);
                    intent.putExtra("bundle_web_url", LIZJ().LJ.LJIIJ);
                    intent.putExtra("bundle_web_title", LIZJ().LJ.LJIIJJI);
                    intent.putExtra("bundle_open_url", LIZJ().LJ.LJIIL);
                }
                Integer num = LIZJ().LIZIZ.LJI;
                if (num != null) {
                    intent.putExtra("bundle_webview_background", num.intValue());
                }
                intent.putExtra("bundle_forbidden_jump", LIZJ().LIZIZ.LJII);
                intent.putExtra("preload_web_status", LIZJ().LIZIZ.LJIIIIZZ);
                intent.putExtra("preload_is_web_url", LIZJ().LIZIZ.LJIIIZ);
                intent.putExtra("web_type", LIZJ().LIZIZ.LJIIJ);
                intent.putExtra("user_click_time", LIZJ().LIZIZ.LJIIL);
                intent.putExtra("is_from_lynx_land_page", LIZJ().LIZIZ.LJIILIIL);
                intent.putExtra("second_page_preload_channel_name", LIZJ().LIZIZ.LJIILJJIL);
                return AbstractC1557970qXI.LJ(LIZIZ(), intent);
            }

            public final void LJFF(Intent intent, String str, String str2) {
                if (str2 != null && str2.length() > 0) {
                    intent.putExtra(str, str2);
                }
            }
        });
        c1558030qXO.LIZ(new AbstractC1557970qXI() { // from class: X.0qXB
            @Override // X.InterfaceC1558140qXZ
            public final boolean canHandle() {
                if (TextUtils.isEmpty(LIZJ().LIZJ.LIZ)) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1558140qXZ
            public final boolean LIZ() {
                String lowerCase;
                String str = LIZJ().LIZJ.LIZ;
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                String scheme = uri.getScheme();
                if (scheme != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                    lowerCase = scheme.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                } else {
                    lowerCase = null;
                }
                if (TextUtils.isEmpty(lowerCase) || !MarketUriUtils.isMarketUri(uri)) {
                    return false;
                }
                C11UV.LIZ(LIZIZ(), uri, LIZJ().LIZ.LIZ, LIZJ().LIZ.LIZIZ, LIZJ().LJ.LIZ, LIZJ().LJ.LIZIZ, LIZJ().LJ.LJFF, LIZJ().LJ.LJIIL, LIZJ().LJ.LIZJ, LIZJ().LIZIZ.LIZ, null);
                return true;
            }
        });
        c1558030qXO.LIZ(new AbstractC1557970qXI() { // from class: X.0qXF
            @Override // X.InterfaceC1558140qXZ
            public final boolean LIZ() {
                Uri uri = Uri.parse(LIZJ().LIZJ.LIZ);
                Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(openUrl)");
                String scheme = uri.getScheme();
                if (scheme != null) {
                    String lowerCase = scheme.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                    if (C1557890qXA.LIZIZ(lowerCase)) {
                        return C1557890qXA.LIZJ(LIZIZ(), LIZJ().LIZJ.LIZ, null, null, null);
                    }
                    IHostRouterDepend iHostRouterDepend = C1544500qBZ.LJII;
                    if (iHostRouterDepend != null && iHostRouterDepend.isHostScheme(lowerCase)) {
                        return iHostRouterDepend.openHostScheme(LIZJ().LIZJ.LIZ);
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1558140qXZ
            public final boolean canHandle() {
                IHostRouterDepend iHostRouterDepend;
                if (TextUtils.isEmpty(LIZJ().LIZJ.LIZ)) {
                    return false;
                }
                Uri uri = Uri.parse(LIZJ().LIZJ.LIZ);
                Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(openUrl)");
                String scheme = uri.getScheme();
                if (scheme == null) {
                    return false;
                }
                String lowerCase = scheme.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (!C1557890qXA.LIZIZ(lowerCase) && ((iHostRouterDepend = C1544500qBZ.LJII) == null || !iHostRouterDepend.isHostScheme(lowerCase))) {
                    return false;
                }
                return true;
            }
        });
        c1558030qXO.LIZ(new ThirdAppOpenUrlHandler() { // from class: X.0qXH
            @Override // com.bytedance.ies.android.rifle.router.handler.ThirdAppOpenUrlHandler, X.InterfaceC1558140qXZ
            public final boolean canHandle() {
                String lowerCase;
                String str = params.LIZJ.LIZ;
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                String scheme = uri.getScheme();
                if (scheme != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                    lowerCase = scheme.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                } else {
                    lowerCase = null;
                }
                if (!TextUtils.isEmpty(lowerCase) && MarketUriUtils.isMarketUri(uri)) {
                    return false;
                }
                return super.canHandle();
            }

            @Override // X.AbstractC1557970qXI
            public final void LIZLLL(boolean z, C1558000qXL params2) {
                Intrinsics.checkNotNullParameter(params2, "params");
                if (z) {
                    C0KZV.LIZ("OpenRouterUtils");
                }
            }
        });
        return c1558030qXO.LIZ;
    }

    public static C1558000qXL LIZ(String str, C1548480qHz c1548480qHz) {
        String str2;
        long jLIZLLL;
        String strLJIILIIL;
        String strLJIIIZ;
        String strLJIIIIZZ;
        String value;
        int iIntValue;
        String value2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int iIntValue2;
        boolean zBooleanValue3;
        String strLJIIJ;
        String strLJIILL;
        int iIntValue3;
        int iIntValue4;
        String strLJIILJJIL;
        String strLJIIZILJ;
        C1558070qXS c1558070qXS = new C1558070qXS();
        C1558020qXN c1558020qXN = c1558070qXS.LIZ.LIZLLL;
        c1558020qXN.getClass();
        c1558020qXN.LIZ = "landing_ad";
        C1558010qXM c1558010qXM = c1558070qXS.LIZ.LIZJ;
        String str3 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        c1558010qXM.getClass();
        c1558010qXM.LIZ = str2;
        if (c1548480qHz != null && c1548480qHz.LJIJ()) {
            str = c1548480qHz.LJIIZILJ();
        }
        C1554330qRQ c1554330qRQ = c1558070qXS.LIZ.LIZIZ;
        if (str == null) {
            str = "";
        }
        c1554330qRQ.getClass();
        c1554330qRQ.LIZ = str;
        if (c1548480qHz != null) {
            jLIZLLL = c1548480qHz.LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        c1558070qXS.LIZ.LIZ.LIZ = jLIZLLL;
        String value3 = null;
        if (c1548480qHz != null) {
            strLJIILIIL = c1548480qHz.LJIILIIL();
        } else {
            strLJIILIIL = null;
        }
        C1557990qXK c1557990qXK = c1558070qXS.LIZ.LIZ;
        if (strLJIILIIL == null) {
            strLJIILIIL = "";
        }
        c1557990qXK.getClass();
        c1557990qXK.LIZIZ = strLJIILIIL;
        if (c1548480qHz != null) {
            strLJIIIZ = c1548480qHz.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        C1557950qXG c1557950qXG = c1558070qXS.LIZ.LJ;
        if (strLJIIIZ == null) {
            strLJIIIZ = "";
        }
        c1557950qXG.getClass();
        c1557950qXG.LIZIZ = strLJIIIZ;
        if (c1548480qHz != null) {
            strLJIIIIZZ = c1548480qHz.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        C1557950qXG c1557950qXG2 = c1558070qXS.LIZ.LJ;
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        c1557950qXG2.getClass();
        c1557950qXG2.LJFF = strLJIIIIZZ;
        if (c1548480qHz == null) {
            value = "";
        } else {
            StringParam stringParam = c1548480qHz.LJJIII;
            if (stringParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adType");
            } else {
                value = stringParam.getValue();
                if (value == null) {
                }
            }
            value = "";
        }
        C1557990qXK c1557990qXK2 = c1558070qXS.LIZ.LIZ;
        c1557990qXK2.getClass();
        c1557990qXK2.LIZJ = value;
        boolean zBooleanValue4 = false;
        if (c1548480qHz != null) {
            IntegerParam integerParam = c1548480qHz.LJIILIIL;
            if (integerParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adSystemOrigin");
            } else {
                Integer value4 = integerParam.getValue();
                if (value4 != null) {
                    iIntValue = value4.intValue();
                }
            }
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        c1558070qXS.LIZ.LIZ.LIZLLL = iIntValue;
        if (c1548480qHz != null) {
            StringParam stringParam2 = c1548480qHz.LJJIIJ;
            if (stringParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webTitle");
                value2 = null;
            } else {
                value2 = stringParam2.getValue();
            }
        } else {
            value2 = null;
        }
        C1554330qRQ c1554330qRQ2 = c1558070qXS.LIZ.LIZIZ;
        if (value2 == null) {
            value2 = "";
        }
        c1554330qRQ2.getClass();
        c1554330qRQ2.LIZIZ = value2;
        if (c1548480qHz != null) {
            BooleanParam booleanParam = c1548480qHz.LJJIIJZLJL;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showReport");
            } else {
                Boolean value5 = booleanParam.getValue();
                if (value5 != null) {
                    zBooleanValue = value5.booleanValue();
                }
            }
            zBooleanValue = false;
        } else {
            zBooleanValue = false;
        }
        c1558070qXS.LIZ.LIZIZ.LJFF = zBooleanValue;
        if (c1548480qHz != null) {
            BooleanParam booleanParam2 = c1548480qHz.LJJJIL;
            if (booleanParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("useOrdinaryWeb");
            } else {
                Boolean value6 = booleanParam2.getValue();
                if (value6 != null) {
                    zBooleanValue2 = value6.booleanValue();
                }
            }
            zBooleanValue2 = true;
        } else {
            zBooleanValue2 = true;
        }
        c1558070qXS.LIZ.LIZIZ.LJ = zBooleanValue2;
        if (c1548480qHz != null) {
            IntegerParam integerParam2 = c1548480qHz.LJJIIZ;
            if (integerParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webType");
            } else {
                Integer value7 = integerParam2.getValue();
                if (value7 != null) {
                    iIntValue2 = value7.intValue();
                }
            }
            iIntValue2 = 0;
        } else {
            iIntValue2 = 0;
        }
        c1558070qXS.LIZ.LIZIZ.LJIIJ = iIntValue2;
        if (c1548480qHz != null) {
            BooleanParam booleanParam3 = c1548480qHz.LIZLLL;
            if (booleanParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disableDownloadDialog");
            } else {
                Boolean value8 = booleanParam3.getValue();
                if (value8 != null) {
                    zBooleanValue3 = value8.booleanValue();
                }
            }
            zBooleanValue3 = true;
        } else {
            zBooleanValue3 = true;
        }
        c1558070qXS.LIZ.LJ.LIZLLL = zBooleanValue3;
        if (c1548480qHz != null) {
            strLJIIJ = c1548480qHz.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        C1557950qXG c1557950qXG3 = c1558070qXS.LIZ.LJ;
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        c1557950qXG3.getClass();
        c1557950qXG3.LIZ = strLJIIJ;
        if (c1548480qHz != null) {
            strLJIILL = c1548480qHz.LJIILL();
        } else {
            strLJIILL = null;
        }
        C1557950qXG c1557950qXG4 = c1558070qXS.LIZ.LJ;
        if (strLJIILL == null) {
            strLJIILL = "";
        }
        c1557950qXG4.getClass();
        c1557950qXG4.LIZJ = strLJIILL;
        if (c1548480qHz != null) {
            IntegerParam integerParam3 = c1548480qHz.LJJIIZI;
            if (integerParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadMode");
            } else {
                Integer value9 = integerParam3.getValue();
                if (value9 != null) {
                    iIntValue3 = value9.intValue();
                }
            }
            iIntValue3 = 0;
        } else {
            iIntValue3 = 0;
        }
        c1558070qXS.LIZ.LJ.LJII = iIntValue3;
        if (c1548480qHz != null) {
            IntegerParam integerParam4 = c1548480qHz.LJJIJ;
            if (integerParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkMode");
            } else {
                Integer value10 = integerParam4.getValue();
                if (value10 != null) {
                    iIntValue4 = value10.intValue();
                }
            }
            iIntValue4 = 0;
        } else {
            iIntValue4 = 0;
        }
        c1558070qXS.LIZ.LJ.LJIIIIZZ = iIntValue4;
        if (c1548480qHz != null) {
            BooleanParam booleanParam4 = c1548480qHz.LJJIJLIJ;
            if (booleanParam4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multipleDownload");
            } else {
                Boolean value11 = booleanParam4.getValue();
                if (value11 != null) {
                    zBooleanValue4 = value11.booleanValue();
                }
            }
        }
        c1558070qXS.LIZ.LJ.LJIIIZ = zBooleanValue4;
        if (c1548480qHz != null) {
            strLJIILJJIL = c1548480qHz.LJIILJJIL();
        } else {
            strLJIILJJIL = null;
        }
        C1557950qXG c1557950qXG5 = c1558070qXS.LIZ.LJ;
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        c1557950qXG5.getClass();
        c1557950qXG5.LJIIL = strLJIILJJIL;
        if (c1548480qHz != null) {
            strLJIIZILJ = c1548480qHz.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        C1557950qXG c1557950qXG6 = c1558070qXS.LIZ.LJ;
        if (strLJIIZILJ == null) {
            strLJIIZILJ = "";
        }
        c1557950qXG6.getClass();
        c1557950qXG6.LJIIJ = strLJIIZILJ;
        if (c1548480qHz != null) {
            StringParam stringParam3 = c1548480qHz.LJJIIJ;
            if (stringParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webTitle");
            } else {
                value3 = stringParam3.getValue();
            }
        }
        C1557950qXG c1557950qXG7 = c1558070qXS.LIZ.LJ;
        if (value3 != null) {
            str3 = value3;
        }
        c1557950qXG7.getClass();
        c1557950qXG7.LJIIJJI = str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1554330qRQ c1554330qRQ3 = c1558070qXS.LIZ.LIZIZ;
        c1554330qRQ3.LJIIL = jCurrentTimeMillis;
        c1554330qRQ3.LJIILIIL = true;
        if (c1548480qHz != null) {
            UIColorParam uIColorParam = c1548480qHz.LJJIL;
            if (uIColorParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adLandPageBackgroundColor");
            }
            Integer value12 = uIColorParam.getValue();
            if (value12 != null) {
                c1558070qXS.LIZ.LIZIZ.LJI = Integer.valueOf(value12.intValue());
            }
        }
        return c1558070qXS.LIZ;
    }

    public static boolean LIZJ(Context context, String str, C1548480qHz c1548480qHz) {
        Activity activity;
        boolean zLIZ = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(lowerCase, "https://", false, 2, null)) {
            try {
                zLIZ = LIZIZ(context, LIZ(str, c1548480qHz)).LIZ();
                return zLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ro.OpenRouterUtils", "opbro2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return zLIZ;
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.BROWSABLE");
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        if (resolveInfoResolveActivity != null) {
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            intent.setClassName(activityInfo.packageName, activityInfo.name);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            try {
                if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
                    return false;
                }
                if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                    return false;
                }
                C602802Gp c602802Gp = new C602802Gp("sslocal://webview");
                c602802Gp.LIZ("url", str);
                C1557890qXA.LIZJ(activity, c602802Gp.LIZIZ(), null, null, null);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.ro.OpenRouterUtils", "openHttp", "java/lang/Throwable", ProfileManager.VERSION);
                C0KZV.LIZIZ("OpenRouterUtils");
                return false;
            }
        }
        return true;
    }
}

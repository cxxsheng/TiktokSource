package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.model.UserInfo;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.sif.Sif;
import com.bytedance.android.sif.container.SifContainerActivity;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.router.handler.ThirdAppOpenUrlHandler;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qX6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557850qX6 {
    public static final C1557850qX6 LIZ = new C1557850qX6();

    public static boolean LIZLLL(String str) {
        String lowerCase;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase2 = null;
        if (str != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = str.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        } else {
            lowerCase = null;
        }
        if (!TextUtils.equals("sslocal", lowerCase)) {
            if (str != null) {
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                lowerCase2 = str.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            }
            if (!TextUtils.equals("localsdk", lowerCase2)) {
                return false;
            }
        }
        return true;
    }

    public static C1557980qXJ LIZIZ(Context context, final C1558000qXL params) {
        C1558030qXO c1558030qXO = new C1558030qXO(context);
        Intrinsics.checkNotNullParameter(params, "params");
        C1557980qXJ c1557980qXJ = c1558030qXO.LIZ;
        c1557980qXJ.getClass();
        c1557980qXJ.LIZJ = params;
        C1557980qXJ c1557980qXJ2 = c1558030qXO.LIZ;
        c1557980qXJ2.getClass();
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        c1557980qXJ2.LIZ = context;
        c1558030qXO.LIZ(new AbstractC1557970qXI() { // from class: X.0qX8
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
                Boolean boolValueOf;
                Intent intent = new Intent(LIZIZ(), (Class<?>) SifContainerActivity.class);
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
                    intent.putExtra("creative_id", String.valueOf(LIZJ().LIZ.LIZ));
                    LJFF(intent, "ad_type", LIZJ().LIZ.LIZJ);
                    intent.putExtra("ad_system_origin", LIZJ().LIZ.LIZLLL);
                    LJFF(intent, "bundle_download_app_log_extra", LIZJ().LIZ.LIZIZ);
                }
                intent.putExtra("bundle_disable_download_dialog", LIZJ().LJ.LIZLLL);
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
                Integer num = LIZJ().LIZIZ.LJI;
                if (num != null) {
                    intent.putExtra("bundle_webview_background", num.intValue());
                }
                intent.putExtra("preload_web_status", LIZJ().LIZIZ.LJIIIIZZ);
                intent.putExtra("preload_is_web_url", LIZJ().LIZIZ.LJIIIZ);
                intent.putExtra("web_type", LIZJ().LIZIZ.LJIIJ);
                intent.putExtra("user_click_time", LIZJ().LIZIZ.LJIIL);
                intent.putExtra("is_from_lynx_land_page", LIZJ().LIZIZ.LJIILIIL);
                intent.putExtra("second_page_preload_channel_name", LIZJ().LIZIZ.LJIILJJIL);
                C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
                if (c1542440q8F != null) {
                    boolValueOf = Boolean.valueOf(c1542440q8F.LJIIIZ());
                } else {
                    boolValueOf = null;
                }
                if (C0KXG.LIZ(boolValueOf)) {
                    Lazy<Sif> lazy = Sif.LIZIZ;
                    String string = uriBuild.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                    SifLoaderBuilder sifLoaderBuilder = new SifLoaderBuilder(string, new AbstractC1544910qCE() { // from class: X.0qXP
                        @Override // X.InterfaceC1541730q76
                        public final Context getContext() {
                            return LIZIZ();
                        }
                    });
                    sifLoaderBuilder.LIZJ = intent.getExtras();
                    C1542410q8C.LIZIZ(sifLoaderBuilder);
                    return true;
                }
                return AbstractC1557970qXI.LJ(LIZIZ(), intent);
            }

            public final void LJFF(Intent intent, String str, String str2) {
                if (str2 != null && str2.length() > 0) {
                    intent.putExtra(str, str2);
                }
            }
        });
        c1558030qXO.LIZ(new AbstractC1557970qXI() { // from class: X.0qXE
            @Override // X.InterfaceC1558140qXZ
            public final boolean LIZ() {
                String scheme = Uri.parse(LIZJ().LIZJ.LIZ).getScheme();
                if (scheme != null) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = scheme.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    C1557850qX6 c1557850qX6 = C1557850qX6.LIZ;
                    if (C1557850qX6.LIZLLL(lowerCase)) {
                        return c1557850qX6.LJI(LIZIZ(), LIZJ().LIZJ.LIZ, null, null);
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
                String scheme;
                IHostRouterDepend iHostRouterDepend;
                if (TextUtils.isEmpty(LIZJ().LIZJ.LIZ) || (scheme = Uri.parse(LIZJ().LIZJ.LIZ).getScheme()) == null) {
                    return false;
                }
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = scheme.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!C1557850qX6.LIZLLL(lowerCase) && ((iHostRouterDepend = C1544500qBZ.LJII) == null || !iHostRouterDepend.isHostScheme(lowerCase))) {
                    return false;
                }
                return true;
            }
        });
        c1558030qXO.LIZ(new AbstractC1557970qXI() { // from class: X.0qXC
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
                String scheme = uri.getScheme();
                if (scheme != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    lowerCase = scheme.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                } else {
                    lowerCase = null;
                }
                if (TextUtils.isEmpty(lowerCase) || !MarketUriUtils.isMarketUri(uri)) {
                    return false;
                }
                C11UW.LIZ(LIZIZ(), uri, LIZJ().LIZ.LIZ, LIZJ().LIZ.LIZIZ, LIZJ().LJ.LIZ, LIZJ().LJ.LIZIZ, LIZJ().LJ.LJFF, LIZJ().LJ.LJIIL, LIZJ().LJ.LIZJ, LIZJ().LIZIZ.LIZ, null);
                return true;
            }
        });
        c1558030qXO.LIZ(new ThirdAppOpenUrlHandler() { // from class: X.0qXD
            @Override // X.InterfaceC1558140qXZ
            public final boolean canHandle() {
                String lowerCase;
                String str = params.LIZJ.LIZ;
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                Uri uri = Uri.parse(str);
                String scheme = uri.getScheme();
                if (scheme != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    lowerCase = scheme.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                } else {
                    lowerCase = null;
                }
                if ((!TextUtils.isEmpty(lowerCase) && MarketUriUtils.isMarketUri(uri)) || LIZJ().LIZJ.LIZIZ || TextUtils.isEmpty(LIZJ().LIZJ.LIZ)) {
                    return false;
                }
                return ToolUtils.isInstalledApp(LIZIZ(), (Intent) this.LIZJ.getValue());
            }

            @Override // X.AbstractC1557970qXI
            public final void LIZLLL(boolean z, C1558000qXL params2) {
                Intrinsics.checkNotNullParameter(params2, "params");
                if (z) {
                    SifLogger.d("OpenRouterUtils", "land page handle success");
                }
            }
        });
        return c1558030qXO.LIZ;
    }

    public static Intent LIZJ(Context context, Uri uri) {
        try {
            Intent intent = new Intent(context, (Class<?>) SifContainerActivity.class);
            String queryParameter = uri.getQueryParameter("url");
            if (StringUtils.isEmpty(queryParameter)) {
                return null;
            }
            intent.setData(Uri.parse(URLDecoder.decode(queryParameter, "UTF-8")));
            return intent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.SifOpenUtils", "handleWebViewBrowser", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static C1558000qXL LIZ(String str, C1548490qI0 c1548490qI0) {
        String str2;
        Boolean boolValueOf;
        Long lValueOf;
        long jLIZIZ;
        String strLJIIIZ;
        String strLJI;
        String strLJFF;
        String value;
        int iIntValue;
        String value2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int iIntValue2;
        boolean zBooleanValue3;
        String strLJII;
        String strLJIIJJI;
        int iIntValue3;
        int iIntValue4;
        String strLJIIJ;
        String strLJIIL;
        String value3;
        Long value4;
        C1512440pLr c1512440pLrLIZLLL;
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
        C1554330qRQ c1554330qRQ = c1558070qXS.LIZ.LIZIZ;
        if (str == null) {
            str = "";
        }
        c1554330qRQ.getClass();
        c1554330qRQ.LIZ = str;
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        UIColorParam uIColorParam = null;
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJIIZILJ());
        } else {
            boolValueOf = null;
        }
        if (C0KXG.LIZ(boolValueOf)) {
            if (c1548490qI0 != null && (c1512440pLrLIZLLL = c1548490qI0.LIZLLL()) != null) {
                value4 = c1512440pLrLIZLLL.getValue();
            } else {
                value4 = null;
            }
            jLIZIZ = C1355210lGG.LIZIZ(value4);
        } else {
            if (c1548490qI0 != null) {
                lValueOf = Long.valueOf(c1548490qI0.LIZ());
            } else {
                lValueOf = null;
            }
            jLIZIZ = C1355210lGG.LIZIZ(lValueOf);
        }
        c1558070qXS.LIZ.LIZ.LIZ = jLIZIZ;
        if (c1548490qI0 != null) {
            strLJIIIZ = c1548490qI0.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        C1557990qXK c1557990qXK = c1558070qXS.LIZ.LIZ;
        if (strLJIIIZ == null) {
            strLJIIIZ = "";
        }
        c1557990qXK.getClass();
        c1557990qXK.LIZIZ = strLJIIIZ;
        if (c1548490qI0 != null) {
            strLJI = c1548490qI0.LJI();
        } else {
            strLJI = null;
        }
        C1557950qXG c1557950qXG = c1558070qXS.LIZ.LJ;
        if (strLJI == null) {
            strLJI = "";
        }
        c1557950qXG.getClass();
        c1557950qXG.LIZIZ = strLJI;
        if (c1548490qI0 != null) {
            strLJFF = c1548490qI0.LJFF();
        } else {
            strLJFF = null;
        }
        C1557950qXG c1557950qXG2 = c1558070qXS.LIZ.LJ;
        if (strLJFF == null) {
            strLJFF = "";
        }
        c1557950qXG2.getClass();
        c1557950qXG2.LJFF = strLJFF;
        if (c1548490qI0 == null) {
            value = "";
        } else {
            StringParam stringParam = c1548490qI0.LJJ;
            if (stringParam != null) {
                value = stringParam.getValue();
                if (value == null) {
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("adType");
            }
            value = "";
        }
        C1557990qXK c1557990qXK2 = c1558070qXS.LIZ.LIZ;
        c1557990qXK2.getClass();
        c1557990qXK2.LIZJ = value;
        boolean zBooleanValue4 = false;
        if (c1548490qI0 != null) {
            IntegerParam integerParam = c1548490qI0.LJIIJ;
            if (integerParam != null) {
                Integer value5 = integerParam.getValue();
                if (value5 != null) {
                    iIntValue = value5.intValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("adSystemOrigin");
            }
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        c1558070qXS.LIZ.LIZ.LIZLLL = iIntValue;
        if (c1548490qI0 != null) {
            StringParam stringParam2 = c1548490qI0.LJJI;
            if (stringParam2 != null) {
                value2 = stringParam2.getValue();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("webTitle");
                value2 = null;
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
        if (c1548490qI0 != null) {
            BooleanParam booleanParam = c1548490qI0.LJJIFFI;
            if (booleanParam != null) {
                Boolean value6 = booleanParam.getValue();
                if (value6 != null) {
                    zBooleanValue = value6.booleanValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("showReport");
            }
            zBooleanValue = false;
        } else {
            zBooleanValue = false;
        }
        c1558070qXS.LIZ.LIZIZ.LJFF = zBooleanValue;
        if (c1548490qI0 != null) {
            BooleanParam booleanParam2 = c1548490qI0.LJJIL;
            if (booleanParam2 != null) {
                Boolean value7 = booleanParam2.getValue();
                if (value7 != null) {
                    zBooleanValue2 = value7.booleanValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("useOrdinaryWeb");
            }
            zBooleanValue2 = true;
        } else {
            zBooleanValue2 = true;
        }
        c1558070qXS.LIZ.LIZIZ.LJ = zBooleanValue2;
        if (c1548490qI0 != null) {
            IntegerParam integerParam2 = c1548490qI0.LJJII;
            if (integerParam2 != null) {
                Integer value8 = integerParam2.getValue();
                if (value8 != null) {
                    iIntValue2 = value8.intValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("webType");
            }
            iIntValue2 = 0;
        } else {
            iIntValue2 = 0;
        }
        c1558070qXS.LIZ.LIZIZ.LJIIJ = iIntValue2;
        if (c1548490qI0 != null) {
            BooleanParam booleanParam3 = c1548490qI0.LIZJ;
            if (booleanParam3 != null) {
                Boolean value9 = booleanParam3.getValue();
                if (value9 != null) {
                    zBooleanValue3 = value9.booleanValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("disableDownloadDialog");
            }
            zBooleanValue3 = true;
        } else {
            zBooleanValue3 = true;
        }
        c1558070qXS.LIZ.LJ.LIZLLL = zBooleanValue3;
        if (c1548490qI0 != null) {
            strLJII = c1548490qI0.LJII();
        } else {
            strLJII = null;
        }
        C1557950qXG c1557950qXG3 = c1558070qXS.LIZ.LJ;
        if (strLJII == null) {
            strLJII = "";
        }
        c1557950qXG3.getClass();
        c1557950qXG3.LIZ = strLJII;
        if (c1548490qI0 != null) {
            strLJIIJJI = c1548490qI0.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        C1557950qXG c1557950qXG4 = c1558070qXS.LIZ.LJ;
        if (strLJIIJJI == null) {
            strLJIIJJI = "";
        }
        c1557950qXG4.getClass();
        c1557950qXG4.LIZJ = strLJIIJJI;
        if (c1548490qI0 != null) {
            IntegerParam integerParam3 = c1548490qI0.LJJIII;
            if (integerParam3 != null) {
                Integer value10 = integerParam3.getValue();
                if (value10 != null) {
                    iIntValue3 = value10.intValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("downloadMode");
            }
            iIntValue3 = 0;
        } else {
            iIntValue3 = 0;
        }
        c1558070qXS.LIZ.LJ.LJII = iIntValue3;
        if (c1548490qI0 != null) {
            IntegerParam integerParam4 = c1548490qI0.LJJIIJ;
            if (integerParam4 != null) {
                Integer value11 = integerParam4.getValue();
                if (value11 != null) {
                    iIntValue4 = value11.intValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("linkMode");
            }
            iIntValue4 = 0;
        } else {
            iIntValue4 = 0;
        }
        c1558070qXS.LIZ.LJ.LJIIIIZZ = iIntValue4;
        if (c1548490qI0 != null) {
            BooleanParam booleanParam4 = c1548490qI0.LJJIJIIJI;
            if (booleanParam4 != null) {
                Boolean value12 = booleanParam4.getValue();
                if (value12 != null) {
                    zBooleanValue4 = value12.booleanValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("multipleDownload");
            }
        }
        c1558070qXS.LIZ.LJ.LJIIIZ = zBooleanValue4;
        if (c1548490qI0 != null) {
            strLJIIJ = c1548490qI0.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        C1557950qXG c1557950qXG5 = c1558070qXS.LIZ.LJ;
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        c1557950qXG5.getClass();
        c1557950qXG5.LJIIL = strLJIIJ;
        if (c1548490qI0 != null) {
            strLJIIL = c1548490qI0.LJIIL();
        } else {
            strLJIIL = null;
        }
        C1557950qXG c1557950qXG6 = c1558070qXS.LIZ.LJ;
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        c1557950qXG6.getClass();
        c1557950qXG6.LJIIJ = strLJIIL;
        if (c1548490qI0 != null) {
            StringParam stringParam3 = c1548490qI0.LJJI;
            if (stringParam3 != null) {
                value3 = stringParam3.getValue();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("webTitle");
                value3 = null;
            }
        } else {
            value3 = null;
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
        if (c1548490qI0 != null) {
            UIColorParam uIColorParam2 = c1548490qI0.LJJIJIIJIL;
            if (uIColorParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adLandPageBackgroundColor");
            } else {
                uIColorParam = uIColorParam2;
            }
            Integer value13 = uIColorParam.getValue();
            if (value13 != null) {
                c1558070qXS.LIZ.LIZIZ.LJI = Integer.valueOf(value13.intValue());
            }
        }
        return c1558070qXS.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0084 A[Catch: Exception -> 0x0226, TRY_ENTER, TryCatch #1 {Exception -> 0x0226, blocks: (B:14:0x0038, B:16:0x003e, B:23:0x005b, B:25:0x0061, B:27:0x0069, B:29:0x0073, B:36:0x0084, B:38:0x008c, B:50:0x00d1, B:52:0x00e0, B:55:0x0103, B:57:0x010b, B:59:0x0113, B:67:0x0155, B:72:0x0172, B:75:0x0185, B:91:0x01eb, B:93:0x01f3, B:95:0x0216), top: B:121:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0172 A[Catch: Exception -> 0x0226, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0226, blocks: (B:14:0x0038, B:16:0x003e, B:23:0x005b, B:25:0x0061, B:27:0x0069, B:29:0x0073, B:36:0x0084, B:38:0x008c, B:50:0x00d1, B:52:0x00e0, B:55:0x0103, B:57:0x010b, B:59:0x0113, B:67:0x0155, B:72:0x0172, B:75:0x0185, B:91:0x01eb, B:93:0x01f3, B:95:0x0216), top: B:121:0x0038 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(final android.content.Context r25, java.lang.String r26, java.lang.String r27, X.C1548490qI0 r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1557850qX6.LJI(android.content.Context, java.lang.String, java.lang.String, X.0qI0):boolean");
    }

    public static void LJ(Long l, String eventName, String str, String str2, String str3) throws JSONException {
        long jLongValue;
        String str4;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "unify_ad_sdk");
        if (str != null) {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            jSONObject.put("scheme", scheme);
            String host = uri.getHost();
            if (host == null) {
                host = "";
            }
            jSONObject.put("host", host);
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
            jSONObject.put("open_url", str);
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("cid", jLongValue);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put(Scene.SCENE_SERVICE, str2);
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("err_msg", str3);
        IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZ(IAdUserDepend.class);
        if (iAdUserDepend != null) {
            UserInfo currentUserInfo = iAdUserDepend.getCurrentUserInfo();
            if (currentUserInfo != null) {
                str4 = currentUserInfo.LIZ;
            } else {
                str4 = null;
            }
            jSONObject.put("user_id", str4);
        }
        Lazy lazy = SifLog.LIZ;
        C1541980q7V c1541980q7V = new C1541980q7V();
        c1541980q7V.LJFF = eventName;
        c1541980q7V.LIZJ(jSONObject);
        c1541980q7V.LJFF(false);
    }

    public static AppLinkResult LJII(C1557850qX6 c1557850qX6, Context context, C1548490qI0 c1548490qI0, String str, String str2, Intent intent, int i) {
        Long value;
        String value2;
        Boolean boolValueOf;
        C1512440pLr c1512440pLrLIZLLL;
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            intent = null;
        }
        c1557850qX6.getClass();
        C12VO c12vo = new C12VO();
        if (c1548490qI0 != null && (c1512440pLrLIZLLL = c1548490qI0.LIZLLL()) != null) {
            value = c1512440pLrLIZLLL.getValue();
        } else {
            value = null;
        }
        c12vo.LIZ.LIZIZ = C1355210lGG.LIZIZ(value);
        if (c1548490qI0 != null) {
            StringParam stringParam = c1548490qI0.LJIIJJI;
            if (stringParam != null) {
                value2 = stringParam.getValue();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("logExtra");
                value2 = null;
            }
        } else {
            value2 = null;
        }
        if (value2 == null) {
            value2 = "";
        }
        c12vo.LIZ.LJ = value2;
        if (str == null) {
            str = "";
        }
        c12vo.LIZ.LJI = str;
        if (str2 == null) {
            str2 = "";
        }
        C12VK c12vk = c12vo.LIZ;
        c12vk.LJFF = str2;
        c12vk.LJIIIIZZ = true;
        C12VK c12vkLIZ = c12vo.LIZ();
        C12VQ c12vq = new C12VQ();
        AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
        appLinkEventConfig.LJI = true;
        appLinkEventConfig.LIZLLL = "landing_ad";
        AppLinkEventConfig appLinkEventConfigLIZ = c12vq.LIZ();
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LIZJ());
        } else {
            boolValueOf = null;
        }
        if (C0KXG.LIZ(boolValueOf)) {
            if (intent != null) {
                C19808412Vj c19808412Vj = C19808412Vj.LIZ;
                c12vkLIZ.LJIILIIL = intent;
                C11ZY c11zy = new C11ZY();
                c11zy.LIZJ = true;
                c19808412Vj.getClass();
                return C19808412Vj.LIZIZ(context, c12vkLIZ, appLinkEventConfigLIZ, c11zy);
            }
            C19808412Vj c19808412Vj2 = C19808412Vj.LIZ;
            C11ZY c11zy2 = new C11ZY();
            c11zy2.LIZJ = true;
            c19808412Vj2.getClass();
            return C19808412Vj.LJ(context, c12vkLIZ, appLinkEventConfigLIZ, c11zy2, null);
        }
        C19808412Vj.LIZ.getClass();
        return C19808412Vj.LIZ(context, c12vkLIZ, appLinkEventConfigLIZ);
    }
}

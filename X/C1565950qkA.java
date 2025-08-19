package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565950qkA {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, JSONObject jSONObject) {
        if (str == null) {
            return "";
        }
        if (jSONObject == null) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        builderBuildUpon.appendQueryParameter("label", jSONObject.optString("label"));
        builderBuildUpon.appendQueryParameter("label_id", String.valueOf(jSONObject.optInt("label_id")));
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0148  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(android.content.Context r33, com.ss.android.ugc.aweme.feed.model.Aweme r34) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1565950qkA.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @JvmStatic
    public static final boolean LIZLLL(Context context, C1566260qkf c1566260qkf, JSONObject jSONObject) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        Bundle bundle = null;
        if (iAdHybridServiceLIZ != null) {
            iAdHybridServiceLIZ.LJII();
            C1545480qD9 c1545480qD9 = C1545480qD9.LIZ;
            if (c1566260qkf != null) {
                str2 = c1566260qkf.r;
            } else {
                str2 = null;
            }
            IRiflePreRenderHandler iRiflePreRenderHandlerLIZ = c1545480qD9.LIZ(LIZ(str2, jSONObject));
            if (iRiflePreRenderHandlerLIZ != null && iRiflePreRenderHandlerLIZ.show() != null) {
                return true;
            }
        }
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null) {
            C1550360qL1 c1550360qL1 = new C1550360qL1(context);
            if (c1566260qkf != null) {
                str = c1566260qkf.r;
            } else {
                str = null;
            }
            c1550360qL1.LIZIZ = LIZ(str, jSONObject);
            if (c1566260qkf != null) {
                bundle = c1566260qkf.f3435t;
            }
            c1550360qL1.LIZJ = bundle;
            c1550360qL1.LJIIJJI = new C1565980qkD(c1566260qkf);
            if (iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(Context context, C1566260qkf c1566260qkf, JSONObject jSONObject) {
        AwemeRawAd awemeRawAd;
        NativeSiteConfig nativeSiteConfig;
        String lynxScheme;
        Bundle bundle;
        String nativeSiteAdInfo;
        IAdContainerService iAdContainerServiceLIZIZ;
        AwemeRawAd awemeRawAd2;
        Bundle bundle2;
        String webUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        String appData = null;
        if (c1566260qkf != null && (awemeRawAd = c1566260qkf.s) != null && (nativeSiteConfig = awemeRawAd.getNativeSiteConfig()) != null && (lynxScheme = nativeSiteConfig.getLynxScheme()) != null) {
            if (c1566260qkf != null && (bundle2 = c1566260qkf.f3435t) != null) {
                AwemeRawAd awemeRawAd3 = c1566260qkf.s;
                if (awemeRawAd3 != null) {
                    webUrl = awemeRawAd3.getWebUrl();
                } else {
                    webUrl = null;
                }
                bundle2.putString("bundle_web_url", webUrl);
            }
            C1550360qL1 c1550360qL1 = new C1550360qL1(context);
            c1550360qL1.LIZIZ = LIZ(lynxScheme, jSONObject);
            if (c1566260qkf != null) {
                bundle = c1566260qkf.f3435t;
            } else {
                bundle = null;
            }
            c1550360qL1.LIZJ = bundle;
            C1554000qQt c1554000qQt = new C1554000qQt(nativeSiteConfig.getGeckoChannel(), nativeSiteConfig.getSecondPageGeckoChannel(), nativeSiteConfig.getLynxScheme());
            if (c1566260qkf != null && (awemeRawAd2 = c1566260qkf.s) != null) {
                nativeSiteAdInfo = awemeRawAd2.getNativeSiteAdInfo();
            } else {
                nativeSiteAdInfo = null;
                if (c1566260qkf != null) {
                }
                c1550360qL1.LJ = new C1554480qRf(c1554000qQt, nativeSiteAdInfo, appData);
                c1550360qL1.LJIIJJI = new C1565980qkD(c1566260qkf);
                iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
                if (iAdContainerServiceLIZIZ == null && iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1) != null) {
                    return true;
                }
            }
            AwemeRawAd awemeRawAd4 = c1566260qkf.s;
            if (awemeRawAd4 != null) {
                appData = awemeRawAd4.getAppData();
            }
            c1550360qL1.LJ = new C1554480qRf(c1554000qQt, nativeSiteAdInfo, appData);
            c1550360qL1.LJIIJJI = new C1565980qkD(c1566260qkf);
            iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
            return iAdContainerServiceLIZIZ == null ? false : false;
        }
        return false;
    }
}

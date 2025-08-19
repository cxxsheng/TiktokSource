package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554460qRd implements InterfaceC1554110qR4 {
    public static final C1554460qRd LIZ = new C1554460qRd();

    @Override // X.InterfaceC1554110qR4
    public final String LIZJ(AwemeRawAd awemeRawAd) {
        String string = LIZ(awemeRawAd).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC1554110qR4
    public final boolean LIZIZ(AwemeRawAd awemeRawAd) {
        NativeSiteConfig nativeSiteConfig;
        if (awemeRawAd == null || (nativeSiteConfig = awemeRawAd.getNativeSiteConfig()) == null || !TextUtils.equals(nativeSiteConfig.getRenderType(), "lynx") || TextUtils.isEmpty(nativeSiteConfig.getLynxScheme())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    @Override // X.InterfaceC1554110qR4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r8) {
        /*
            r7 = this;
            com.google.gson.JsonObject r5 = new com.google.gson.JsonObject
            r5.<init>()
            r6 = 0
            if (r8 == 0) goto L9d
            java.lang.String r0 = r8.getNativeSiteAdInfo()
            if (r0 == 0) goto La0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1f
            r1.<init>(r0)     // Catch: java.lang.Exception -> L1f
            java.lang.String r0 = "json_url"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L1f
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L1f
            goto L30
        L1f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ad.con.ly.adl19"
            java.lang.String r0 = "gjur"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            java.lang.String r1 = ""
        L30:
            int r0 = r1.length()
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.commercialize.service.IAdLynxService r0 = com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl.LJIIJJI()
            java.lang.String r2 = r0.LJIIIIZZ(r1)
        L3e:
            if (r8 == 0) goto L9d
            com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData r0 = r8.getPreloadData()
            if (r0 == 0) goto L9e
            java.lang.String r1 = r0.getSiteId()
        L4a:
            java.lang.String r0 = "siteId"
            r5.addProperty(r0, r1)
            java.lang.Long r0 = r8.getAdId()
            if (r0 == 0) goto L59
            java.lang.String r6 = r0.toString()
        L59:
            java.lang.String r0 = "adId"
            r5.addProperty(r0, r6)
            java.lang.String r1 = "creativeId"
            java.lang.String r0 = r8.getCreativeIdStr()
            r5.addProperty(r1, r0)
            java.lang.String r1 = "logExtra"
            java.lang.String r0 = r8.getLogExtra()
            r5.addProperty(r1, r0)
            java.lang.String r1 = "webUrl"
            java.lang.String r0 = r8.getWebUrl()
            r5.addProperty(r1, r0)
            java.lang.String r1 = "pageData"
            java.lang.String r0 = r8.getNativeSiteAdInfo()
            r5.addProperty(r1, r0)
            com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig r0 = r8.getNativeSiteConfig()
            java.lang.String r1 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)
            java.lang.String r0 = "nativeSiteConfig"
            r5.addProperty(r0, r1)
            java.lang.String r1 = "appData"
            java.lang.String r0 = r8.getAppData()
            r5.addProperty(r1, r0)
            java.lang.String r0 = "jsonData"
            r5.addProperty(r0, r2)
        L9d:
            return r5
        L9e:
            r1 = r6
            goto L4a
        La0:
            r2 = r6
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1554460qRd.LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd):com.google.gson.JsonObject");
    }

    @Override // X.InterfaceC1554110qR4
    public final Uri.Builder LIZLLL(Uri.Builder builder, C1554120qR5 lynxParams) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(lynxParams, "lynxParams");
        builder.appendQueryParameter("lynx_landing_page_data", lynxParams.LIZ);
        builder.appendQueryParameter("lynx_landing_page_title", lynxParams.LIZIZ);
        boolean z = lynxParams.LIZJ;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        builder.appendQueryParameter("use_ordinary_web", str);
        if (!lynxParams.LIZLLL) {
            str2 = "0";
        }
        builder.appendQueryParameter("hide_web_button", str2);
        return builder;
    }
}

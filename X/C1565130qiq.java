package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.commercialize.abtest.AdLandPageContainerUnify;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdProfileDataEnable;
import com.ss.android.ugc.aweme.commercialize.settings.ProfilePagePopuoWebPageSettings;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.landpage.AwemeRawAdUserExtensions;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0qiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565130qiq {
    public static long LIZ;

    public static final boolean LIZIZ(String str) {
        if (!Intrinsics.areEqual("homepage_hot", str) && !Intrinsics.areEqual(str, "general_search")) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(AwemeRawAd awemeRawAd, String str) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        if (!LIZIZ(str)) {
            return false;
        }
        if (awemeRawAd.getProfileWithIM() != 2 && awemeRawAd.getProfileWithIM() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(Context context, Aweme aweme, String str, String str2, String str3, String str4) {
        AwemeRawAd awemeRawAdLIZIZ;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AdALogHelper.LIZIZ("AdProfilePageUtils", "open profile page");
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            aid = aweme.getAid();
            aweme.getAuthor();
        } else {
            awemeRawAdLIZIZ = null;
            aid = null;
        }
        if (context == null || awemeRawAdLIZIZ == null || aid == null || AwemeRawAdUserExtensions.LIZIZ(awemeRawAdLIZIZ) != null) {
            return false;
        }
        if (awemeRawAdLIZIZ.isUseGoodsDetail() && str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            try {
                JSONObject jSONObject = new JSONObject(str3);
                String strOptString = jSONObject.optString("open_url");
                if (StringUtilKt.isNotNullOrEmpty(strOptString) && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    awemeRawAdLIZIZ3.setOpenUrl(strOptString);
                }
                if (C193I.LJIIJJI(str) && ((Boolean) SearchAdProfileDataEnable.LIZ.getValue()).booleanValue()) {
                    boolean zOptBoolean = jSONObject.optBoolean("use_goods_detail", false);
                    AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ4 != null) {
                        awemeRawAdLIZIZ4.setUseGoodsDetail(zOptBoolean);
                    }
                    String strOptString2 = jSONObject.optString("web_url");
                    if (StringUtilKt.isNotNullOrEmpty(strOptString2) && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                        awemeRawAdLIZIZ2.setWebUrl(strOptString2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adp2", "ooppropag", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("json syntax error:  ");
                sb.append(str3);
                AdALogHelper.LJIIJJI("AdProfilePageUtils", StringBuilderCache.release(sb));
            }
        }
        C1554520qRj c1554520qRjLIZ = C1554340qRR.LIZ(aweme, null, null, "homepage_ad", 1);
        C1558850qYi c1558850qYi = c1554520qRjLIZ.LIZ;
        c1558850qYi.LJIIIZ = str2;
        c1558850qYi.LJIIJ = str;
        c1558850qYi.LJIIJJI = str4;
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZIZ(context);
        c1564850qiO.LIZJ(c1554520qRjLIZ);
        c1564850qiO.LIZ(new AbsAdRouterHandler() { // from class: X.0qWJ
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return "live_profile_goods_detail";
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                return AbstractC1566370qkq.LJJ(LJFF(), LIZLLL(), true, this.LIZIZ.LIZ.LJIIJJI);
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                String productDetailUrl;
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ5 != null) {
                    productDetailUrl = awemeRawAdLIZIZ5.getProductDetailUrl();
                } else {
                    productDetailUrl = null;
                }
                boolean z = !TextUtils.isEmpty(productDetailUrl);
                AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ6 != null && awemeRawAdLIZIZ6.isUseGoodsDetail() && z) {
                    return true;
                }
                return false;
            }
        });
        c1564850qiO.LIZ(new AbsAdRouterHandler() { // from class: X.0qWI
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return "profile_goods_detail";
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                return AbstractC1566370qkq.LJJ(LJFF(), LIZLLL(), false, this.LIZIZ.LIZ.LJIIJJI);
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ5 == null || !awemeRawAdLIZIZ5.isUseGoodsDetail()) {
                    return false;
                }
                return true;
            }
        });
        c1564850qiO.LIZ(CommerceService.LJIILLIIL().LJI());
        c1564850qiO.LIZ(new AbsAdRouterHandler() { // from class: X.0qiv
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return "profile_local_open_url_poi";
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                Aweme awemeLIZLLL;
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ5 != null && awemeRawAdLIZIZ5.getProfileWithInAppPopup() && (awemeLIZLLL = LIZLLL()) != null && AwemeAdRankUtilsKt.LIZ(awemeLIZLLL) && awemeRawAdLIZIZ5.getOriginalSystemOrigin() == 72 && StringExtKt.isNotNullOrEmpty(awemeRawAdLIZIZ5.getOpenUrl())) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                if (Intrinsics.areEqual("/goodsdetail", LJIIIZ().getPath())) {
                    int i = C1565190qiw.LJJLIIIJJI;
                    C1554520qRj c1554520qRj = this.LIZIZ;
                    Context contextLJFF = LJFF();
                    Uri uri = Uri.parse(LJIIIIZZ());
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    return C1565200qix.LIZ(c1554520qRj, contextLJFF, uri, AwemeRawAdExtensions.LIZIZ(LIZLLL()));
                }
                int i2 = C1565190qiw.LJJLIIIJJI;
                return C1565200qix.LIZIZ(LJFF(), this.LIZIZ, LIZLLL());
            }
        });
        if (str2 != null || ((Boolean) ProfilePagePopuoWebPageSettings.LIZ.getValue()).booleanValue()) {
            c1564850qiO.LIZ(new AbsAdRouterHandler() { // from class: X.0qVD
                @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
                public final String LJI() {
                    return "profile_popup";
                }

                @Override // X.InterfaceC1557670qWo
                public final boolean canHandle() {
                    AwemeRawAd awemeRawAdLIZIZ5;
                    String openUrl;
                    Aweme awemeLIZLLL = LIZLLL();
                    if (awemeLIZLLL != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null) {
                        if (awemeRawAdLIZIZ5.getProfileWithWebview() != 1 && awemeRawAdLIZIZ5.getProfileWithWebview() != 2) {
                            if (awemeRawAdLIZIZ5.getProfileWithWebview() == 4 && (!awemeRawAdLIZIZ5.isUseGoodsDetail() || (openUrl = awemeRawAdLIZIZ5.getOpenUrl()) == null || !StringsKt__StringsKt.contains$default((CharSequence) openUrl, (CharSequence) "ec_goods_detail", false, 2, (Object) null))) {
                                return true;
                            }
                        } else {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.InterfaceC1557670qWo
                public final boolean LIZ() {
                    AwemeRawAd awemeRawAdLIZIZ5;
                    Aweme awemeLIZLLL = LIZLLL();
                    if (awemeLIZLLL == null || (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) == null) {
                        return false;
                    }
                    Context context2 = LJFF();
                    String aid2 = awemeLIZLLL.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    C1558850qYi c1558850qYi2 = this.LIZIZ.LIZ;
                    String str5 = c1558850qYi2.LJIIJ;
                    String str6 = c1558850qYi2.LJIIIZ;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    if (!((Boolean) AdLandPageContainerUnify.LIZ.getValue()).booleanValue() && awemeRawAdLIZIZ5.getProfileWithWebview() != 4) {
                        C1552910qP8 c1552910qP8 = new C1552910qP8();
                        c1552910qP8.LIZ = context2;
                        c1552910qP8.LIZLLL = 55;
                        c1552910qP8.LIZIZ = awemeRawAdLIZIZ5;
                        c1552910qP8.LJII = aid2;
                        if (awemeRawAdLIZIZ5.getProfileWithWebview() == 1) {
                            c1552910qP8.LIZJ = 3;
                        } else if (awemeRawAdLIZIZ5.getProfileWithWebview() == 2) {
                            c1552910qP8.LIZJ = 2;
                        }
                        return AbstractC1566370qkq.LJIL(c1552910qP8);
                    }
                    if (!(context2 instanceof FragmentActivity)) {
                        return true;
                    }
                    AdLandPageServiceImpl.LIZ().showLandPageDialogFragment(context2, awemeLIZLLL, str5, str6, "ad_real_user_landpage");
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
                public final void LJIIJ(boolean z, C1554520qRj params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                    if (awemeRawAdLIZIZ5 != null && z && awemeRawAdLIZIZ5.getProfileWithWebview() == 4) {
                        AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(LIZLLL()), "open_url_h5", null).LJIIIZ();
                    }
                }
            });
        }
        c1564850qiO.LIZ(new AbsAdRouterHandler() { // from class: X.1189
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return "profile_im";
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ5 != null) {
                    return C1565130qiq.LIZ(awemeRawAdLIZIZ5, this.LIZIZ.LIZ.LJIIJ);
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x00f3  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00f8  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x01e6  */
            @Override // X.InterfaceC1557670qWo
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 496
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1189.LIZ():boolean");
            }
        });
        c1564850qiO.LIZ(new AbsAdRouterHandler() { // from class: X.0qip
            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJLI;
            }
        });
        return c1564850qiO.LIZ.execute();
    }
}

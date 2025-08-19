package X;

import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAdCardService;
import com.ss.android.ugc.aweme.commercialize.ab.LiveSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.service.AdBaseQuickServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1938, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1938 {
    public static final AnonymousClass1938 LIZ = new AnonymousClass1938();
    public static final Set<Integer> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 3, 10, 6, 11, 7});

    @JvmStatic
    public static final CardStruct LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null) {
            return cardInfos.get("3");
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJII(String str) {
        if (str == null) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://lynxview", false, 2, null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(Aweme aweme) {
        CardStruct cardStructLJIIJ = LJIIJ(aweme);
        if (cardStructLJIIJ == null || cardStructLJIIJ.getCardType() != 14) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final CardStruct LJIIJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null) {
            return cardInfos.get("5");
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (LIZIZ(aweme) == null) {
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLiveStrongStyleCardInfo() != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILJJIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String webUrl;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAnimationType() == 2 && (webUrl = awemeRawAdLIZIZ.getWebUrl()) != null && webUrl.length() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final ViewGroup LIZLLL(AdHalfWebPageContainer adHalfWebPageContainer) {
        ViewGroup viewGroup;
        if (adHalfWebPageContainer == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(adHalfWebPageContainer, 0);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) || (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) == null) {
            int iGenerateViewId = View.generateViewId();
            FrameLayout frameLayout = new FrameLayout(adHalfWebPageContainer.getContext());
            frameLayout.setId(iGenerateViewId);
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.commercialize.utils.AdHalfWebPageUtils.generateFirstViewIfNeed()");
            adHalfWebPageContainer.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }
        return viewGroup;
    }

    @JvmStatic
    public static final boolean LJI(CardStruct cardStruct) {
        if (cardStruct == null) {
            return false;
        }
        return CollectionsKt__CollectionsKt.arrayListOf(2, 4, 12).contains(Integer.valueOf(cardStruct.getCardType()));
    }

    @JvmStatic
    public static final void LJIIIZ(Aweme aweme) {
        AnonymousClass1939 anonymousClass1939LIZ;
        AnonymousClass1939 anonymousClass1939LIZ2;
        LIZ.getClass();
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        AnonymousClass1939 anonymousClass1939LIZ3 = adCardDependManager.LIZ();
        if (anonymousClass1939LIZ3 != null && anonymousClass1939LIZ3.isAwesomeSplashAd(aweme) && (anonymousClass1939LIZ = adCardDependManager.LIZ()) != null && !anonymousClass1939LIZ.LJ(aweme) && (anonymousClass1939LIZ2 = adCardDependManager.LIZ()) != null) {
            anonymousClass1939LIZ2.LJIIJJI(aweme);
        }
    }

    @JvmStatic
    public static final boolean LJIILIIL(Aweme aweme) {
        Integer numValueOf;
        CardStruct cardStructLJIIJ;
        String cardUrl;
        CardStruct cardStructLJIIJ2 = LJIIJ(aweme);
        if (cardStructLJIIJ2 != null) {
            numValueOf = Integer.valueOf(cardStructLJIIJ2.getCardType());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return false;
        }
        if ((numValueOf.intValue() != 13 && numValueOf.intValue() != 14) || (cardStructLJIIJ = LJIIJ(aweme)) == null || (cardUrl = cardStructLJIIJ.getCardUrl()) == null || cardUrl.length() <= 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (LIZIZ(aweme) == null || aweme == null) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if ((awemeRawAdLIZIZ3 == null || awemeRawAdLIZIZ3.getLiveCardStyle() != 1) && (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getLiveCardStyle() != 2) && ((awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getLiveStrongStyleCardInfo() == null))) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILLIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getLiveCardStyle() == 1) {
                return false;
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getLiveCardStyle() == 2) {
                return false;
            }
        }
        if (LIZIZ(aweme) != null || (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLiveStrongStyleCardInfo() != null)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIJJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z;
        boolean z2;
        CardStruct defaultCardInfo;
        CardStruct defaultCardInfo2;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        if (awemeRawAdLIZIZ.getLiveCardStyle() != 2 && awemeRawAdLIZIZ.getLiveCardStyle() != 1) {
            z = false;
        } else {
            z = true;
        }
        if (awemeRawAdLIZIZ.getDefaultCardInfo() != null && (((defaultCardInfo = awemeRawAdLIZIZ.getDefaultCardInfo()) != null && defaultCardInfo.getLiveCardStyle() == 1) || ((defaultCardInfo2 = awemeRawAdLIZIZ.getDefaultCardInfo()) != null && defaultCardInfo2.getLiveCardStyle() == 2))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIZILJ(Aweme aweme) {
        boolean z;
        boolean z2;
        boolean zUseFadeInAnimImageCard;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme);
        if (cardStructLJIJJ == null) {
            return false;
        }
        if (cardStructLJIJJ.getCardStyle() == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean zContains = LIZIZ.contains(Integer.valueOf(cardStructLJIJJ.getCardType()));
        if (cardStructLJIJJ.getCardStyle() == 2 && cardStructLJIJJ.getDynamicType() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        IAdCardService iAdCardServiceLIZ = AdCardServiceImpl.LIZ();
        if (iAdCardServiceLIZ != null) {
            zUseFadeInAnimImageCard = iAdCardServiceLIZ.useFadeInAnimImageCard(cardStructLJIJJ);
        } else {
            zUseFadeInAnimImageCard = false;
        }
        if ((!z || !zContains) && !z2 && !zUseFadeInAnimImageCard) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final CardStruct LIZJ(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null) {
            return cardInfos.get(str);
        }
        return null;
    }

    @JvmStatic
    public static final void LIZ(View view, View view2) {
        if (view2 == null || view2.getVisibility() == 8) {
            return;
        }
        int i = ViewUtils.LIZLLL(view2).bottom;
        if (view != null && view.getVisibility() != 8) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("align container bottom to ");
            sb.append(i);
            StringBuilderCache.release(sb);
            Rect rectLIZLLL = ViewUtils.LIZLLL(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin -= i - rectLIZLLL.bottom;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    @JvmStatic
    public static final int LJ(CardStruct cardStruct, View container) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(container, "container");
        if (cardStruct != null && (numValueOf = Integer.valueOf(cardStruct.getCardType())) != null) {
            if (numValueOf.intValue() == 1) {
                String cardUrl = cardStruct.getCardUrl();
                if (cardUrl != null) {
                    if (Intrinsics.areEqual(Uri.parse(cardUrl).getQueryParameter("render_lynx_autofill"), "2")) {
                        return UnitUtils.dp2px(335.0d);
                    }
                    return UnitUtils.dp2px(278.0d);
                }
                return UnitUtils.dp2px(278.0d);
            }
            if (numValueOf.intValue() == 9) {
                return UnitUtils.dp2px(342.0d);
            }
            if (numValueOf.intValue() == 8) {
                return UnitUtils.dp2px(295.0d);
            }
        }
        return container.getHeight();
    }

    @JvmStatic
    public static final int LJFF(C146D dataProvider, String cardType) {
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Lazy lazy = LiveSlideBackExperiment.LIZ;
        if (C951820ald.LIZIZ(((Number) LiveSlideBackExperiment.LIZ.getValue()).intValue(), dataProvider, true) || AdBaseQuickServiceImpl.LJ().LIZJ(dataProvider, true)) {
            return 1;
        }
        Aweme aweme = dataProvider.getAweme();
        if (LJIIL(aweme)) {
            CardStruct cardStructLIZJ = LIZJ(aweme, cardType);
            if (cardStructLIZJ == null) {
                return 0;
            }
            numValueOf = Integer.valueOf(cardStructLIZJ.getShowSeconds());
        } else if (LJIILJJIL(aweme)) {
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
                return 0;
            }
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getShowButtonSeconds());
        } else {
            numValueOf = 0;
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }
}

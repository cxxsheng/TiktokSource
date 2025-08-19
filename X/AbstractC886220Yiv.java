package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC886220Yiv implements InterfaceC886530YjQ {
    @Override // X.InterfaceC886530YjQ
    public final boolean LJJJJ() {
        if (LJJLIIIJ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC886530YjQ
    public final Data LJJJJZ() {
        return C0YY4.LIZIZ(((C886710Yji) this).LIZ.LIZJ);
    }

    @Override // X.InterfaceC886530YjQ
    public final Map<String, String> LJJLI() {
        PopularRecommendConfig config = getConfig();
        if (config != null) {
            return config.getPopularRecommendRequestParams();
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final String LJJLIIIJ() {
        PopularRecommendConfig config = getConfig();
        if (config != null) {
            return config.getFusionCardId();
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final Aweme getAweme() {
        return C0YY4.LIZ(((C886710Yji) this).LIZ.LIZJ);
    }

    @Override // X.InterfaceC886530YjQ
    public final PopularRecommendConfig getConfig() {
        Data dataLJJJJZ = LJJJJZ();
        if (dataLJJJJZ != null) {
            return dataLJJJJZ.getPopularRecommendConfig();
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final boolean LJJJJIZL() {
        String strLIZJ;
        RenderInfoItem renderInfoItem;
        FeedStructModel feedStructModel = ((C886710Yji) this).LIZ.LIZLLL;
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem.LIZJ();
        } else {
            strLIZJ = null;
        }
        return Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION);
    }

    @Override // X.InterfaceC886530YjQ
    public final SearchCardUiInfo LJJJJLL() {
        Object obj = ((C886710Yji) this).LIZ.LIZJ;
        if (obj instanceof SearchMixFeed) {
            return ((SearchMixFeed) obj).uiInfo;
        }
        if (obj instanceof DynamicCardData) {
            return ((DynamicCardData) obj).getUiInfo();
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final int LJJJLIIL() {
        Integer layoutType;
        FeedStructModel feedStructModel = ((C886710Yji) this).LIZ.LIZLLL;
        if (feedStructModel != null && (layoutType = feedStructModel.getLayoutType()) != null && layoutType.intValue() == 1) {
            return 1;
        }
        return 2;
    }

    @Override // X.InterfaceC886530YjQ
    public final String LJJJLL() {
        Integer layoutType;
        FeedStructModel feedStructModel = ((C886710Yji) this).LIZ.LIZLLL;
        if (feedStructModel != null && (layoutType = feedStructModel.getLayoutType()) != null && layoutType.intValue() == 1) {
            return "single";
        }
        return "dual";
    }

    @Override // X.InterfaceC886530YjQ
    public final String getCardId() {
        Object obj = ((C886710Yji) this).LIZ.LIZJ;
        if (obj instanceof ISearchData) {
            return ((ISearchData) obj).getCardIdInOut();
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final C887790YlS getCardInfo() {
        Object obj = ((C886710Yji) this).LIZ.LIZJ;
        if (obj instanceof SearchMixFeed) {
            return ((SearchMixFeed) obj).getSearchCardInfo();
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final String getSearchPosition() {
        C0Z2H c0z2h;
        String str;
        PageConfig pageConfig = ((C886710Yji) this).LIZ.LIZ.LJ;
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
            return "general";
        }
        return str;
    }

    @Override // X.InterfaceC886530YjQ
    public final boolean isAd() {
        Aweme awemeLIZ = C0YY4.LIZ(((C886710Yji) this).LIZ.LIZJ);
        if (awemeLIZ != null && awemeLIZ.isAd()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC886530YjQ
    public final Integer LJJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        Object obj = ((C886710Yji) this).LIZ.LIZJ;
        if (obj instanceof SearchMixFeed) {
            Aweme aweme = ((BaseFlowFeed) obj).getAweme();
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                return Integer.valueOf(awemeRawAdLIZIZ.getAdStyleType());
            }
            return null;
        }
        if (obj instanceof DynamicCardData) {
            return Integer.valueOf(((DynamicPatch) obj).getAdStyleType());
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final String getAlaSrc() {
        Object obj = ((C886710Yji) this).LIZ.LIZJ;
        if (obj instanceof SearchMixFeed) {
            C887790YlS searchCardInfo = ((SearchMixFeed) obj).getSearchCardInfo();
            if (searchCardInfo != null) {
                return searchCardInfo.LIZ();
            }
            return null;
        }
        if (obj instanceof DynamicCardData) {
            return ((DynamicCardData) obj).getAlaSrc();
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final Integer getDocType() {
        Object obj = ((C886710Yji) this).LIZ.LIZJ;
        if (obj instanceof SearchMixFeed) {
            return Integer.valueOf(((SearchMixFeed) obj).getDocType());
        }
        if (obj instanceof DynamicCardData) {
            return Integer.valueOf(((DynamicCardData) obj).getDocType());
        }
        return null;
    }

    @Override // X.InterfaceC886530YjQ
    public final AwemeVideoType getVideoType() {
        String strLIZJ;
        RenderInfoItem renderInfoItem;
        Aweme aweme = getAweme();
        FeedStructModel feedStructModel = ((C886710Yji) this).LIZ.LIZLLL;
        if (aweme == null) {
            return AwemeVideoType.AWEME_VIDEO;
        }
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null) {
            strLIZJ = renderInfoItem.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
            return AwemeVideoType.AWEME_CUSTOM;
        }
        AwemeVideoType.Companion.getClass();
        return AwemeVideoType.Companion.LIZ(aweme);
    }
}

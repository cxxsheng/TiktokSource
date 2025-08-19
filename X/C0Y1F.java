package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumJumpStyleABForDual;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Y1F, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y1F {
    @JvmStatic
    public static String LIZ(SearchCardUiInfo searchCardUiInfo) {
        if (LIZIZ(searchCardUiInfo)) {
            return "dual";
        }
        return "single";
    }

    @JvmStatic
    public static boolean LIZLLL(SearchCardUiInfo searchCardUiInfo) {
        Integer numValueOf;
        if (searchCardUiInfo != null && (numValueOf = Integer.valueOf(searchCardUiInfo.isWaterfallLayout())) != null && numValueOf.intValue() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJFF(Aweme aweme) {
        if (!LJ(aweme)) {
            if (aweme != null && i.LIZ(aweme)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LIZIZ(SearchCardUiInfo searchCardUiInfo) {
        Integer numValueOf;
        if (searchCardUiInfo == null) {
            SearchTool.LJIILL("获取单双列状态失败，uiInfo为空！");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isDoubleColumnCard] uiInfo: ");
        sb.append(searchCardUiInfo);
        sb.append(" value:");
        if (searchCardUiInfo != null) {
            numValueOf = Integer.valueOf(searchCardUiInfo.isWaterfallLayout());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1181120gjT.LIZLLL("MultiColumnSMFAdapter", StringBuilderCache.release(sb));
        if (searchCardUiInfo != null && searchCardUiInfo.isWaterfallLayout() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LIZJ(FeedStructModel feedStructModel) {
        Integer layoutType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isDoubleColumnList from feedStructModel] feedStructModel: ");
        sb.append(feedStructModel);
        sb.append(" layout:");
        if (feedStructModel != null) {
            layoutType = feedStructModel.getLayoutType();
        } else {
            layoutType = null;
        }
        sb.append(layoutType);
        C1181120gjT.LIZLLL("MultiColumnSMFAdapter", StringBuilderCache.release(sb));
        if (feedStructModel == null) {
            SearchTool.LJIILL("获取单双列状态失败，feedStructModel为空！");
            return false;
        }
        if (feedStructModel == null) {
            return false;
        }
        Integer layoutType2 = feedStructModel.getLayoutType();
        if (layoutType2 != null && layoutType2.intValue() == 2) {
            return true;
        }
        Integer layoutType3 = feedStructModel.getLayoutType();
        if (layoutType3 == null || layoutType3.intValue() != 12) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (i.LIZIZ(aweme) || ((aweme != null && (aweme.isAwemeFromXiGua() || C877420YNl.LIZ(aweme).isMixAdVideo() || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 10))) || ((((Boolean) SearchAlbumJumpStyleABForDual.LIZ.getValue()).booleanValue() && C21629519e6.LJJJIL(aweme)) || C21629519e6.LJJIJLIJ(aweme)))) {
            return true;
        }
        return false;
    }
}

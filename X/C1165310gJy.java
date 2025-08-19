package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugIconText;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165310gJy {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(Map<String, String> map) {
        if (map != null) {
            return map.get("impr_id");
        }
        return null;
    }

    @JvmStatic
    public static final String LIZIZ(Map<String, String> map) {
        if (map != null) {
            return map.get("log_pb");
        }
        return null;
    }

    @JvmStatic
    public static final String LJFF(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        if (searchSugEntity != null && (sugExtraInfoLJ = searchSugEntity.LJ()) != null) {
            return sugExtraInfoLJ.getQueryTab();
        }
        return null;
    }

    @JvmStatic
    public static final String LJII(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        if (searchSugEntity != null && (sugExtraInfoLJ = searchSugEntity.LJ()) != null) {
            return sugExtraInfoLJ.getTargetTabType();
        }
        return null;
    }

    @JvmStatic
    public static final String LIZJ(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        String saleType;
        if (searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (saleType = sugExtraInfoLJ.getSaleType()) == null) {
            return "";
        }
        return saleType;
    }

    @JvmStatic
    public static final String LJ(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        SugIconText iconText;
        String content;
        if (searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (iconText = sugExtraInfoLJ.getIconText()) == null || (content = iconText.getContent()) == null) {
            return "";
        }
        return content;
    }

    @JvmStatic
    public static final String LIZLLL(SearchSugEntity searchSugEntity) {
        String specialType;
        SugExtraInfo sugExtraInfoLJ;
        String tagType;
        SugExtraInfo sugExtraInfoLJ2;
        if (searchSugEntity == null || (sugExtraInfoLJ2 = searchSugEntity.LJ()) == null || (specialType = sugExtraInfoLJ2.getSpecialType()) == null) {
            specialType = "";
        }
        if (Intrinsics.areEqual("live", specialType)) {
            return "icon";
        }
        if (searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (tagType = sugExtraInfoLJ.getTagType()) == null) {
            return "";
        }
        return tagType;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        String tailType;
        SugExtraInfo sugExtraInfoLJ2;
        String robotLink;
        if (searchSugEntity != null && (sugExtraInfoLJ = searchSugEntity.LJ()) != null && (tailType = sugExtraInfoLJ.getTailType()) != null && tailType.equals("ecom_robot_tag") && (sugExtraInfoLJ2 = searchSugEntity.LJ()) != null && (robotLink = sugExtraInfoLJ2.getRobotLink()) != null && DefaultPathUtils.INSTANCE.isNotNullOrEmpty(robotLink)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LJI(SearchSugEntity searchSugEntity, SearchEnterParam searchEnterParam) {
        boolean zIsFirstOpenContainerPage;
        SugExtraInfo sugExtraInfoLJ;
        if (searchEnterParam != null) {
            zIsFirstOpenContainerPage = searchEnterParam.isFirstOpenContainerPage();
        } else {
            zIsFirstOpenContainerPage = true;
        }
        if (!zIsFirstOpenContainerPage || searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null) {
            return null;
        }
        return sugExtraInfoLJ.getTargetTab();
    }

    @JvmStatic
    public static final void LJIIIZ(Context context, SearchSugEntity searchSugEntity, View view) {
        String robotLink;
        if (context != null && view != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c627258.d704348", pageFinderVia, null);
            SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
            if (sugExtraInfoLJ != null) {
                robotLink = sugExtraInfoLJ.getRobotLink();
            } else {
                robotLink = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, robotLink);
            smartRouteBuildRoute.withParam("source_btm_token", strCreateJumpSourceBtmToken);
            smartRouteBuildRoute.open();
        }
    }
}

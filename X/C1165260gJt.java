package X;

import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugIconText;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165260gJt {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZLLL(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        if (searchSugEntity != null && (sugExtraInfoLJ = searchSugEntity.LJ()) != null) {
            return sugExtraInfoLJ.getQueryTab();
        }
        return null;
    }

    @JvmStatic
    public static final String LJFF(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        if (searchSugEntity != null && (sugExtraInfoLJ = searchSugEntity.LJ()) != null) {
            return sugExtraInfoLJ.getTargetTabType();
        }
        return null;
    }

    @JvmStatic
    public static final String LIZ(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        String saleType;
        if (searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (saleType = sugExtraInfoLJ.getSaleType()) == null) {
            return "";
        }
        return saleType;
    }

    @JvmStatic
    public static final String LIZJ(SearchSugEntity searchSugEntity) {
        SugExtraInfo sugExtraInfoLJ;
        SugIconText iconText;
        String content;
        if (searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (iconText = sugExtraInfoLJ.getIconText()) == null || (content = iconText.getContent()) == null) {
            return "";
        }
        return content;
    }

    @JvmStatic
    public static final String LIZIZ(SearchSugEntity searchSugEntity) {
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
    public static final boolean LJI(SearchSugEntity searchSugEntity) {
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
    public static final String LJ(SearchSugEntity searchSugEntity, SearchEnterParam searchEnterParam) {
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
}

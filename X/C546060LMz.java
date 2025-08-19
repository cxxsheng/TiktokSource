package X;

import com.ss.android.ugc.aweme.common.presenter.IFilterCommentCardModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;

/* renamed from: X.0LMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546060LMz {
    public static C427601eh LIZ(C0LNC c0lnc) {
        String str = c0lnc.LIZLLL;
        Object obj = c0lnc.LIZIZ;
        List<Aweme> list = c0lnc.LIZ;
        Aweme aweme = c0lnc.LIZJ;
        int i = c0lnc.LJ;
        if (str != null && obj != null && list != null && aweme != null) {
            if (str.equals("general_search") && (obj instanceof IFilterCommentCardModel)) {
                IFilterCommentCardModel iFilterCommentCardModel = (IFilterCommentCardModel) obj;
                if (iFilterCommentCardModel.needRemove(list)) {
                    iFilterCommentCardModel.removeCommentCardDuplicateAwemes(list, aweme);
                    return new C427601eh(list.indexOf(aweme), list);
                }
            }
            return new C427601eh(i, list);
        }
        return new C427601eh(i, list);
    }

    public static boolean LIZIZ(FeedParam feedParam) {
        if ((!feedParam.isVideoDiary() || (!"monthly_diary".equals(feedParam.getEventType()) && !"diary_detail".equals(feedParam.getEventType()))) && !"meal_calendar".equals(feedParam.getEventType())) {
            return false;
        }
        return true;
    }
}

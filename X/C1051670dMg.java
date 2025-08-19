package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051670dMg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1051700dMj param) {
        String cid;
        String authorUid;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("product_scene", "comment_product_tab");
        Comment comment = param.LIZIZ;
        String strLJIJI = null;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        Aweme aweme = param.LIZJ;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(authorUid) ? 1 : 0);
        Comment comment2 = param.LIZIZ;
        if (comment2 != null) {
            strLJIJI = C1044620dBJ.LJIJI(comment2);
        }
        eventMapBuilderNewBuilder.appendParam("comment_category", strLJIJI);
        eventMapBuilderNewBuilder.appendParam("product_id", param.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("product_comment_id", param.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(param.LIZ, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.commentlist.statistics.CommentProductStatistics", "com.ss.android.ugc.aweme.commerce.sdk.commentlist.statistics.CommentProductStatistics", "productMobReport", "(Lcom/ss/android/ugc/aweme/commerce/sdk/commentlist/statistics/CommentProductMobParam;)V", "0");
    }
}

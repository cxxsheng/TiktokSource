package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035670cws {
    public boolean LIZ;

    public final boolean LIZ(C1032040cr1 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = CommentListMergeManager.LIZ;
        return CommentListMergeManager.LIZLLL(params.LIZIZ);
    }

    public final void LIZJ(C1032040cr1 params) {
        String productId;
        int size;
        SimplePromotion promotion;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", "video_comment_mix_page");
        eventMapBuilderNewBuilder.appendParam("comment_module", "video_product_comment");
        eventMapBuilderNewBuilder.appendParam("comment_entrance", params.LIZ);
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(params.LIZJ);
        if (awemeLIZIZ != null && (promotion = awemeLIZIZ.getPromotion()) != null) {
            productId = promotion.getProductId();
        } else {
            productId = null;
        }
        eventMapBuilderNewBuilder.appendParam("product_id", productId);
        eventMapBuilderNewBuilder.appendParam("comment_id", params.LIZIZ.getCid());
        eventMapBuilderNewBuilder.appendParam("comment_rank", params.LJ);
        eventMapBuilderNewBuilder.appendParam("rank_type", 1);
        List<CommentImageStruct> imageList = params.LIZIZ.getImageList();
        if (imageList != null) {
            size = imageList.size();
        } else {
            size = 0;
        }
        eventMapBuilderNewBuilder.appendParam("picture_num", size);
        eventMapBuilderNewBuilder.appendParam("video_num", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("single_comment_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.merge.CommentListMergeProductTracker", "com.ss.android.ugc.aweme.comment.merge.CommentListMergeProductTracker", "trackItemShow", "(Lcom/ss/android/ugc/aweme/comment/merge/MergeItemTrackParam;)V", "0");
        this.LIZ = true;
    }

    public final void LIZIZ(String clickAreaType, C1032040cr1 params) {
        Intrinsics.checkNotNullParameter(clickAreaType, "clickAreaType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(clickAreaType, "user_info")) {
            clickAreaType = "user_info";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_area", clickAreaType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("single_comment_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.merge.CommentListMergeProductTracker", "com.ss.android.ugc.aweme.comment.merge.CommentListMergeProductTracker", "trackItemClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/merge/MergeItemTrackParam;)V", "0");
    }
}

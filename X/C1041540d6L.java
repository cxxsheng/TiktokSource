package X;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ad.settings.AdjustAdCommentViewOldStyle;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041540d6L {
    public static final /* synthetic */ int LIZ = 0;

    public static Rect LIZIZ(AbstractC1042930d8a adapter, int i) {
        int basicItemViewType;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        int basicItemViewType2 = adapter.getBasicItemViewType(i);
        int i2 = Constants.LJIIIIZZ;
        if (i <= 0) {
            basicItemViewType = -1;
        } else {
            basicItemViewType = adapter.getBasicItemViewType(i - 1);
        }
        if (i != 0 && ((basicItemViewType2 == 1 || basicItemViewType2 == 0 || basicItemViewType2 == 10) && basicItemViewType != 1 && basicItemViewType != 0 && basicItemViewType != 10)) {
            i2 = Constants.LJIIIZ;
        }
        if (basicItemViewType2 == 305) {
            if (basicItemViewType == 11) {
                return new Rect(Constants.LJIIJ, Constants.LJIIJJI, 0, Constants.LJ);
            }
            return new Rect(Constants.LJIIJ, Constants.LJIIIZ, 0, Constants.LJ);
        }
        if (AdjustAdCommentViewOldStyle.LIZ() && basicItemViewType2 == 10) {
            i2 = 0;
        }
        return new Rect(-1, i2, -1, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(RecyclerView.ViewHolder holder, InterfaceC1041790d6k adapterContext, int i) {
        String groupId;
        String authorUid;
        int pageType;
        String commentTag;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        if (holder instanceof InterfaceC1041550d6M) {
            VideoCommentPageParam videoCommentPageParamLIZ = adapterContext.LIZ();
            CommentAdapter adapter = adapterContext.getAdapter();
            InterfaceC1041550d6M interfaceC1041550d6M = (InterfaceC1041550d6M) holder;
            String eventType = null;
            if (videoCommentPageParamLIZ != null) {
                groupId = videoCommentPageParamLIZ.getGroupId();
            } else {
                groupId = null;
            }
            interfaceC1041550d6M.setAwemeId(groupId);
            if (videoCommentPageParamLIZ != null) {
                authorUid = videoCommentPageParamLIZ.getAuthorUid();
            } else {
                authorUid = null;
            }
            interfaceC1041550d6M.setAuthorId(authorUid);
            if (videoCommentPageParamLIZ != null) {
                pageType = videoCommentPageParamLIZ.getPageType();
            } else {
                pageType = 0;
            }
            interfaceC1041550d6M.setPageType(pageType);
            if (videoCommentPageParamLIZ != null) {
                videoCommentPageParamLIZ.isSlidesDetail();
            }
            interfaceC1041550d6M.LLLL();
            if (videoCommentPageParamLIZ != null) {
                commentTag = videoCommentPageParamLIZ.getCommentTag();
            } else {
                commentTag = null;
            }
            interfaceC1041550d6M.d1(commentTag);
            if (videoCommentPageParamLIZ != null) {
                eventType = videoCommentPageParamLIZ.getEventType();
            }
            interfaceC1041550d6M.setPreviousPage(eventType);
            interfaceC1041550d6M.LLILZIL(adapter.getData().get(i), LIZIZ(adapter, i));
        }
        CommentAdapter adapter2 = adapterContext.getAdapter();
        CommentAdapterMobs commentAdapterMobsLJI = adapterContext.LJI();
        if (CommentHelper.LJFF(adapter2.getData().get(i))) {
            commentAdapterMobsLJI.LJFF(holder.getAdapterPosition(), UGCMonitor.EVENT_COMMENT);
        }
    }
}

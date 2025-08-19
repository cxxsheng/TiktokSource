package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041560d6N extends AbstractC1041740d6f {
    @Override // X.InterfaceC1042970d8e
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        String commentTag;
        String eventType;
        String groupId;
        Intrinsics.checkNotNullParameter(holder, "holder");
        VideoCommentPageParam videoCommentPageParamLIZ = LJFF().LIZ();
        VideoCommentPageParam videoCommentPageParamLIZ2 = LJFF().LIZ();
        String authorUid = null;
        if (videoCommentPageParamLIZ2 != null) {
            commentTag = videoCommentPageParamLIZ2.getCommentTag();
        } else {
            commentTag = null;
        }
        VideoCommentPageParam videoCommentPageParamLIZ3 = LJFF().LIZ();
        if (videoCommentPageParamLIZ3 != null) {
            eventType = videoCommentPageParamLIZ3.getEventType();
        } else {
            eventType = null;
        }
        InterfaceC1041550d6M interfaceC1041550d6M = (InterfaceC1041550d6M) holder;
        if (videoCommentPageParamLIZ != null) {
            groupId = videoCommentPageParamLIZ.getGroupId();
        } else {
            groupId = null;
        }
        interfaceC1041550d6M.setAwemeId(groupId);
        if (videoCommentPageParamLIZ != null) {
            authorUid = videoCommentPageParamLIZ.getAuthorUid();
        }
        interfaceC1041550d6M.setAuthorId(authorUid);
        if (videoCommentPageParamLIZ != null) {
            videoCommentPageParamLIZ.isSlidesDetail();
        }
        interfaceC1041550d6M.LLLL();
        interfaceC1041550d6M.d1(commentTag);
        interfaceC1041550d6M.setPreviousPage(eventType);
        List<ICommentItem> data = LJFF().getAdapter().getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        interfaceC1041550d6M.D0(data.get(i));
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
        AbstractC1040100d41 abstractC1040100d41LIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1041590d6Q c1041590d6QLIZLLL = LJFF().LIZLLL();
        c1041590d6QLIZLLL.getClass();
        RecyclerView.ViewHolder viewHolderLJFF = c1041590d6QLIZLLL.LJFF(2);
        if (viewHolderLJFF instanceof C1039490d32) {
            abstractC1040100d41LIZ = (AbstractC1040100d41) viewHolderLJFF;
        } else {
            abstractC1040100d41LIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onCreateBasicViewHolder: , type = [");
        sb.append(i);
        sb.append("], cache hit = ");
        if (abstractC1040100d41LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (abstractC1040100d41LIZ == null) {
            VideoCommentPageParam videoCommentPageParamLJ = c1041590d6QLIZLLL.LJ();
            if (videoCommentPageParamLJ != null) {
                videoCommentPageParamLJ.setReplyCacheMissCount(videoCommentPageParamLJ.getReplyCacheMissCount() + 1);
            }
            abstractC1040100d41LIZ = c1041590d6QLIZLLL.LIZ(parent, c1041590d6QLIZLLL.LIZ, c1041590d6QLIZLLL.LIZLLL, c1041590d6QLIZLLL.LIZIZ);
        }
        VideoCommentPageParam videoCommentPageParamLJ2 = c1041590d6QLIZLLL.LJ();
        if (videoCommentPageParamLJ2 != null) {
            videoCommentPageParamLJ2.getAuthorUid();
        }
        VideoCommentPageParam videoCommentPageParamLJ3 = c1041590d6QLIZLLL.LJ();
        if (videoCommentPageParamLJ3 != null) {
            videoCommentPageParamLJ3.getGroupId();
        }
        VideoCommentPageParam videoCommentPageParamLLLZIL = c1041590d6QLIZLLL.LIZ.LLLZIL();
        if (videoCommentPageParamLLLZIL != null) {
            videoCommentPageParamLLLZIL.getEventType();
        }
        c1041590d6QLIZLLL.LIZJ();
        abstractC1040100d41LIZ.e = c1041590d6QLIZLLL.LJFF;
        VideoCommentPageParam videoCommentPageParamLJ4 = c1041590d6QLIZLLL.LJ();
        if (videoCommentPageParamLJ4 != null) {
            videoCommentPageParamLJ4.isSlidesDetail();
        }
        return abstractC1040100d41LIZ;
    }
}

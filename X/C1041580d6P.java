package X;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041580d6P extends AbstractC1041740d6f {
    @Override // X.InterfaceC1042970d8e
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(11);
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<ICommentItem> data = LJFF().getAdapter().getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        if ((holder instanceof C1042300d7Z) && (data.get(i) instanceof CommentReplyButtonStruct)) {
            ICommentItem iCommentItem = data.get(i);
            Intrinsics.checkNotNull(iCommentItem, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct");
            ((C1042300d7Z) holder).h2((CommentReplyButtonStruct) iCommentItem);
        }
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1041590d6Q c1041590d6QLIZLLL = LJFF().LIZLLL();
        c1041590d6QLIZLLL.getClass();
        RecyclerView.ViewHolder viewHolderLJFF = c1041590d6QLIZLLL.LJFF(11);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onCreateBasicViewHolder: , type = [");
        sb.append(i);
        sb.append("], cache hit = ");
        if (viewHolderLJFF != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (viewHolderLJFF == null) {
            VideoCommentPageParam videoCommentPageParamLJ = c1041590d6QLIZLLL.LJ();
            if (videoCommentPageParamLJ != null) {
                videoCommentPageParamLJ.setButtonCacheMissCount(videoCommentPageParamLJ.getButtonCacheMissCount() + 1);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0465, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            viewHolderLJFF = new C1042300d7Z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1041590d6QLIZLLL.LIZJ);
        }
        if (viewHolderLJFF instanceof C1042300d7Z) {
            C1042300d7Z c1042300d7Z = (C1042300d7Z) viewHolderLJFF;
            BaseCommentAdapter<ICommentItem> baseCommentAdapter = c1041590d6QLIZLLL.LIZ;
            c1042300d7Z.o = baseCommentAdapter.G;
            c1042300d7Z.p = baseCommentAdapter.F;
        }
        return viewHolderLJFF;
    }
}

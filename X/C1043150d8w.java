package X;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionInfo;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043150d8w extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 502;
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d045e, parent, false);
        Fragment fragment = LJFF().getFragment();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1044430dB0(fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        CommentIntentionInfo commentIntentionInfo;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1044430dB0) {
            VideoCommentPageParam videoCommentPageParamLIZ = LJFF().LIZ();
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ICommentItem iCommentItem = data.get(i);
            String commentTag = null;
            if (iCommentItem instanceof CommentIntentionInfo) {
                commentIntentionInfo = (CommentIntentionInfo) iCommentItem;
            } else {
                commentIntentionInfo = null;
            }
            C1044430dB0 c1044430dB0 = (C1044430dB0) holder;
            c1044430dB0.k = videoCommentPageParamLIZ;
            CommentRoot<?> commentRootLJIIJJI = LJFF().LJIIJJI();
            if (commentRootLJIIJJI != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
            } else {
                awemeLIZIZ = null;
            }
            VideoCommentPageParam videoCommentPageParamLIZ2 = LJFF().LIZ();
            if (videoCommentPageParamLIZ2 != null) {
                commentTag = videoCommentPageParamLIZ2.getCommentTag();
            }
            c1044430dB0.h2(commentIntentionInfo, awemeLIZIZ, commentTag);
        }
    }
}

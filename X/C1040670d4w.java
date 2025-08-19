package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.EmojiComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.TimeComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1040670d4w extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public int LJI() {
        return 225;
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1039510d34) {
            List<ICommentItem> data = LJFF().getAdapter().getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ((AbstractC1040100d41) holder).LLILZIL(data.get(i), null);
        }
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Fragment fragment = LJFF().getFragment();
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0463, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        final C1040640d4t c1040640d4t = new C1040640d4t(LJFF(), LJFF().getContext(), fragment);
        final C644350P9a c644350P9aLJII = LJFF().LJII();
        return new AbstractC1040100d41(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1040640d4t, c644350P9aLJII) { // from class: X.0d34
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1040350d4Q[]{new VHSharedDataComponent(c1040640d4t, c644350P9aLJII, 4), new C1039820d3Z(false), new UserNameComponent(), new C1039890d3g(), new C1038290d16(), new ReplyRelationComponent(), new C1039540d37(), new C1039330d2m(), new TimeComponent(), new C1038520d1T(), new ReplyComponent(), new C1039550d38(), new C1038590d1a(), new C1033840ctv(), new EmojiComponent(), new C1040500d4f(), new ImageCommentComponent(), new C1037040cz5(), new C1063470dfi(0), new C1039630d3G(), new ContentComponent(), new C1039360d2p(false, false), new C1039270d2g(), new C1039290d2i(), new FoldableViewComponent(), new C1035240cwB()}));
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
            }
        };
    }
}

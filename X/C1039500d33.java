package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.EmojiComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.PublishComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.TimeComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039500d33 extends AbstractC1040100d41 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1039500d33(View itemView, C1040640d4t c1040640d4t, C644350P9a c644350P9a) {
        super(itemView, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1040350d4Q[]{new VHSharedDataComponent(c1040640d4t, c644350P9a, 4), new C1039820d3Z(false), new UserNameComponent(), new C1039890d3g(), new C1038290d16(), new ReplyRelationComponent(), new C1039330d2m(), new TimeComponent(), new C1038520d1T(), new ReplyComponent(), new PublishComponent(), new C1039550d38(), new C1039300d2j(), new C1039310d2k(), new C1038590d1a(), new C1033840ctv(), new C1035250cwC(), new EmojiComponent(), new C1040500d4f(), new ImageCommentComponent(), new C1037040cz5(), new C1063470dfi(0), new C1039630d3G(), new ContentComponent(), new AbstractC1040350d4Q<C961320b0x>() { // from class: X.0cwr
            public View LJI;

            @Override // X.AbstractC1040350d4Q
            public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
                C961320b0x state = (C961320b0x) interfaceC961310b0w;
                Intrinsics.checkNotNullParameter(state, "state");
                View view = this.LJI;
                if (view != null) {
                    view.setVisibility(state.LIZ);
                }
            }

            @Override // X.AbstractC1040350d4Q
            public final void LJIILJJIL(View itemView2, RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(itemView2, "itemView");
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.LJIILJJIL(itemView2, holder);
                this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.divider);
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
            @Override // X.AbstractC1040350d4Q
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC961310b0w LJIJJ(java.lang.Object r4, java.lang.Object r5) {
                /*
                    r3 = this;
                    boolean r0 = r4 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
                    if (r0 == 0) goto L14
                    com.ss.android.ugc.aweme.comment.model.CommentItemViewState r4 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r4
                    r2 = 0
                    if (r4 == 0) goto L14
                    int r1 = r4.getViewType()
                    r0 = 228(0xe4, float:3.2E-43)
                    if (r1 == r0) goto L16
                    r4.getViewType()
                L14:
                    r2 = 8
                L16:
                    X.0b0x r0 = new X.0b0x
                    r0.<init>(r2)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1035660cwr.LJIJJ(java.lang.Object, java.lang.Object):X.0b0w");
            }
        }, new C1039970d3o(), new C1039360d2p(false, false), new C1039270d2g(), new C1039290d2i(), new FoldableViewComponent(), new C1035240cwB()}));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}

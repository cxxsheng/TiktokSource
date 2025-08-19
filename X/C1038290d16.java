package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d16, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038290d16 extends AbstractC1040340d4P<InterfaceC961310b0w> {
    @Override // X.AbstractC1040340d4P
    public final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LJJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1040350d4Q[]{new C1038270d14(), new AbstractC1040350d4Q<C1038250d12>() { // from class: X.0d11
            public TextView LJI;
            public CommentItemViewState LJII;
            public Comment LJIIIIZZ;
            public VideoCommentPageParam LJIIIZ;

            @Override // X.AbstractC1040350d4Q
            public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
                VideoCommentPageParam videoCommentPageParamLJJIIZI;
                C1039360d2p c1039360d2p;
                TextView textView;
                C1038250d12 state = (C1038250d12) interfaceC961310b0w;
                Intrinsics.checkNotNullParameter(state, "state");
                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                Comment comment = null;
                if (vHSharedDataComponentLIZIZ != null) {
                    videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ.LJJIIZI();
                } else {
                    videoCommentPageParamLJJIIZI = null;
                }
                this.LJIIIZ = videoCommentPageParamLJJIIZI;
                CommentItemViewState commentItemViewState = state.LIZ;
                this.LJII = commentItemViewState;
                if (commentItemViewState != null) {
                    comment = commentItemViewState.getComment();
                }
                this.LJIIIIZZ = comment;
                TextView textView2 = this.LJI;
                if (textView2 != null) {
                    textView2.setVisibility(state.LIZIZ);
                }
                if (state.LIZIZ == 0) {
                    String strLIZIZ = C1037100czB.LIZIZ(this.LJIIIIZZ);
                    if (!TextUtils.isEmpty(strLIZIZ) && (textView = this.LJI) != null) {
                        textView.setText(strLIZIZ);
                    }
                    C1037100czB.LJ(this.LJI, C1038390d1G.LIZ(this));
                }
                int iDp2px = 0;
                if (C213900lK.LIZ == 1 && (c1039360d2p = (C1039360d2p) LJIIIIZZ(C1039360d2p.class)) != null) {
                    if (state.LIZIZ == 0) {
                        iDp2px = UnitUtils.dp2px(5);
                    }
                    View view = c1039360d2p.LJIIIZ;
                    if (view != null) {
                        view.setPadding(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), iDp2px);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
            @Override // X.AbstractC1040350d4Q
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC961310b0w LJIJI(java.lang.Object r8) {
                /*
                    r7 = this;
                    boolean r0 = r8 instanceof X.C1038180d0v
                    r6 = 0
                    if (r0 == 0) goto L6f
                    X.0d0v r8 = (X.C1038180d0v) r8
                    if (r8 == 0) goto L6f
                    com.ss.android.ugc.aweme.comment.model.CommentItemViewState r5 = r8.LIZ
                    if (r5 != 0) goto Lf
                    com.ss.android.ugc.aweme.comment.model.CommentItemViewState r5 = r7.LJII
                Lf:
                    X.0d12 r4 = new X.0d12
                    if (r5 == 0) goto L6d
                    com.ss.android.ugc.aweme.comment.model.Comment r0 = r5.getComment()
                L17:
                    boolean r3 = X.C1037100czB.LIZLLL(r0)
                    if (r5 == 0) goto L6b
                    com.ss.android.ugc.aweme.comment.model.Comment r2 = r5.getComment()
                L21:
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentAuthorLikeSettings.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    r1 = 0
                    if (r0 != 0) goto L45
                    if (r3 == 0) goto L69
                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r7.LJIIIZ
                    if (r0 == 0) goto L3a
                    java.lang.String r6 = r0.getAuthorUid()
                L3a:
                    java.lang.String r0 = X.C1044620dBJ.LJIIIIZZ(r2)
                    boolean r0 = android.text.TextUtils.equals(r6, r0)
                    if (r0 != 0) goto L69
                    r3 = 1
                L45:
                    android.content.Context r0 = r7.LJIIIZ()
                    boolean r0 = X.C1045080dC3.LIZ(r0)
                    if (r3 == 0) goto L66
                    if (r0 != 0) goto L66
                    if (r5 == 0) goto L5d
                    boolean r0 = r5.LJIJJ()
                    if (r0 != 0) goto L5d
                L59:
                    r4.<init>(r1, r5)
                    return r4
                L5d:
                    android.widget.TextView r0 = r7.LJI
                    if (r0 == 0) goto L66
                    int r1 = r0.getVisibility()
                    goto L59
                L66:
                    r1 = 8
                    goto L59
                L69:
                    r3 = 0
                    goto L45
                L6b:
                    r2 = r6
                    goto L21
                L6d:
                    r0 = r6
                    goto L17
                L6f:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1038240d11.LJIJI(java.lang.Object):X.0b0w");
            }

            @Override // X.AbstractC1040350d4Q
            public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.LJIILJJIL(itemView, holder);
                this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osm);
            }
        }});
    }
}

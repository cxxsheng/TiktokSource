package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039330d2m extends AbstractC1037950d0Y {
    public TextView LJII;

    public final void LJJ(Comment comment) {
        TextView textView;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        String strLJJIIJ;
        String strLJJIIJZLJL;
        TextView textView2;
        String eventType = null;
        if (comment.getUser() != null) {
            User user = comment.getUser();
            Intrinsics.checkNotNull(user);
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
            } else {
                strLJJIIJ = null;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ2 != null) {
                strLJJIIJZLJL = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
            } else {
                strLJJIIJZLJL = null;
            }
            C1054440dR9.LJIIIIZZ(comment, strLJJIIJ, uid, strLJJIIJZLJL);
            if (comment.getLabelType() == 6 || comment.getLabelType() == 5) {
                User user2 = comment.getUser();
                Intrinsics.checkNotNull(user2);
                C1048920dIF.LJI(user2);
                List<Integer> list = VHSharedDataComponent.LJIILJJIL;
                if (C1039470d30.LJFF(LJIIJJI()) && (textView2 = this.LJII) != null) {
                    textView2.setVisibility(8);
                }
            }
            if (comment.getLabelType() == 2 || comment.getLabelType() == 8) {
                User user3 = comment.getUser();
                Intrinsics.checkNotNull(user3);
                C1048920dIF.LIZJ(user3);
            }
        }
        if (comment.getLabelType() == 3 && (textView = this.LJII) != null && textView.getVisibility() == 0) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ3 != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ3.LJJIIZI()) != null) {
                eventType = videoCommentPageParamLJJIIZI.getEventType();
            }
            C1048920dIF.LJIILIIL(eventType);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        TextView textView;
        String strLJJIIJ;
        String strLJJIIJZLJL;
        String strLJJIFFI;
        String strLJJIIJ2;
        String strLJJIIJZLJL2;
        InterfaceC1039280d2h interfaceC1039280d2h2;
        VHSharedDataComponent vHSharedDataComponentLIZIZ2;
        InterfaceC1039280d2h interfaceC1039280d2h3;
        VHSharedDataComponent vHSharedDataComponentLIZIZ3;
        InterfaceC1039280d2h interfaceC1039280d2h4;
        InterfaceC1039280d2h interfaceC1039280d2h5;
        TextView textView2;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        CommentItemViewState commentItemViewState = state.LIZ;
        if (commentItemViewState != null && (comment = commentItemViewState.getComment()) != null) {
            List<Integer> list = VHSharedDataComponent.LJIILJJIL;
            if ((C1039470d30.LIZIZ(LJIIJJI()) || C1039470d30.LJ(LJIIJJI())) && (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null && interfaceC1039280d2h.LIZIZ(comment) && (textView = this.LJII) != null) {
                textView.setVisibility(8);
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ4 != null && (interfaceC1039280d2h5 = vHSharedDataComponentLIZIZ4.LJII) != null && interfaceC1039280d2h5.LJ() && (textView2 = this.LJII) != null) {
                textView2.setVisibility(8);
            }
            String strLJJIFFI2 = null;
            if (C1039470d30.LIZLLL(LJIIJJI()) || ((C1039470d30.LIZIZ(LJIIJJI()) && ((vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this)) == null || (interfaceC1039280d2h4 = vHSharedDataComponentLIZIZ3.LJII) == null || !interfaceC1039280d2h4.LIZIZ(comment))) || (C1039470d30.LJ(LJIIJJI()) && ((vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this)) == null || (interfaceC1039280d2h3 = vHSharedDataComponentLIZIZ2.LJII) == null || !interfaceC1039280d2h3.LIZIZ(comment))))) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ5 != null) {
                    strLJJIIJ = vHSharedDataComponentLIZIZ5.LJJIIJ();
                } else {
                    strLJJIIJ = null;
                }
                VHSharedDataComponent vHSharedDataComponentLIZIZ6 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ6 != null) {
                    strLJJIIJZLJL = vHSharedDataComponentLIZIZ6.LJJIIJZLJL();
                } else {
                    strLJJIIJZLJL = null;
                }
                VHSharedDataComponent vHSharedDataComponentLIZIZ7 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ7 != null) {
                    strLJJIFFI = vHSharedDataComponentLIZIZ7.LJJIFFI();
                } else {
                    strLJJIFFI = null;
                }
                C1037100czB.LIZJ(strLJJIIJ, strLJJIIJZLJL, strLJJIFFI, comment, this.LJII, C1038390d1G.LIZ(this));
                LJJ(comment);
            }
            if (C1039470d30.LJFF(LJIIJJI())) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ8 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ8 != null && (interfaceC1039280d2h2 = vHSharedDataComponentLIZIZ8.LJII) != null && interfaceC1039280d2h2.LIZIZ(comment)) {
                    TextView textView3 = this.LJII;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                        return;
                    }
                    return;
                }
                VHSharedDataComponent vHSharedDataComponentLIZIZ9 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ9 != null) {
                    strLJJIIJ2 = vHSharedDataComponentLIZIZ9.LJJIIJ();
                } else {
                    strLJJIIJ2 = null;
                }
                VHSharedDataComponent vHSharedDataComponentLIZIZ10 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ10 != null) {
                    strLJJIIJZLJL2 = vHSharedDataComponentLIZIZ10.LJJIIJZLJL();
                } else {
                    strLJJIIJZLJL2 = null;
                }
                VHSharedDataComponent vHSharedDataComponentLIZIZ11 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ11 != null) {
                    strLJJIFFI2 = vHSharedDataComponentLIZIZ11.LJJIFFI();
                }
                C1037100czB.LIZJ(strLJJIIJ2, strLJJIIJZLJL2, strLJJIFFI2, comment, this.LJII, C1038390d1G.LIZ(this));
                LJJ(comment);
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eda);
    }
}

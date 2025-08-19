package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033840ctv extends AbstractC1037950d0Y {
    public TextView LJII;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        Comment comment;
        CommentItemViewState commentItemViewState;
        CommentItemViewState commentItemViewState2;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        Comment comment2 = null;
        if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState2.getComment();
        } else {
            comment = null;
        }
        if (!C1047160dFP.LJI(comment)) {
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null) {
                comment2 = commentItemViewState.getComment();
            }
            C1047160dFP.LJIIIZ(comment2, this.LJII);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        CommentItemViewState commentItemViewState = state.LIZ;
        Comment comment2 = null;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        if (!C1047160dFP.LJI(comment)) {
            CommentItemViewState commentItemViewState2 = state.LIZ;
            if (commentItemViewState2 != null) {
                comment2 = commentItemViewState2.getComment();
            }
            C1047160dFP.LJIIIZ(comment2, this.LJII);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Comment comment;
        TextView textView;
        CommentItemViewState commentItemViewState;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ud1);
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        if (C1047160dFP.LJI(comment) && (textView = this.LJII) != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.LJII;
        if (textView2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, new ViewOnTouchListenerC1362880lSd());
        }
        TextView textView3 = this.LJII;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS61S0100000_24(this, 33));
        }
    }
}

package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.RelationLabelTextView;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d3G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039630d3G extends AbstractC1037950d0Y {
    public RelationLabelTextView LJII;
    public final C1039640d3H LJIIIIZZ = new AbstractC1033910cu2() { // from class: X.0d3H
        @Override // X.AbstractC1033910cu2
        public final void LIZLLL(View view) {
            String userId;
            CommentItemViewState commentItemViewState;
            Comment comment;
            List<Comment> replyComments;
            Comment comment2;
            String secUid;
            CommentItemViewState commentItemViewState2;
            Comment comment3;
            User user;
            String secUid2;
            CommentItemViewState commentItemViewState3;
            Comment comment4;
            RelationDynamicLabel relationLabel;
            Intrinsics.checkNotNullParameter(view, "view");
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this.a);
            if (vHSharedDataComponentLIZIZ != null && vHSharedDataComponentLIZIZ.LJJ(2)) {
                return;
            }
            C644350P9a c644350P9a = null;
            String str = "";
            if (view.getId() == R.id._25h_res_0x7f0abd02) {
                C1037960d0Z c1037960d0Z = (C1037960d0Z) this.a.LIZLLL;
                if (c1037960d0Z == null || (commentItemViewState3 = c1037960d0Z.LIZ) == null || (comment4 = commentItemViewState3.getComment()) == null || (relationLabel = comment4.getRelationLabel()) == null || (userId = relationLabel.getUserId()) == null) {
                    userId = "";
                }
                C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.a.LIZLLL;
                if (c1037960d0Z2 != null && (commentItemViewState2 = c1037960d0Z2.LIZ) != null && (comment3 = commentItemViewState2.getComment()) != null && (user = comment3.getUser()) != null && (secUid2 = user.getSecUid()) != null) {
                    str = secUid2;
                }
            } else {
                C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.a.LIZLLL;
                if (c1037960d0Z3 != null && (commentItemViewState = c1037960d0Z3.LIZ) != null && (comment = commentItemViewState.getComment()) != null && (replyComments = comment.getReplyComments()) != null && (comment2 = (Comment) CollectionsKt___CollectionsKt.getOrNull(replyComments, 0)) != null) {
                    RelationDynamicLabel relationLabel2 = comment2.getRelationLabel();
                    if (relationLabel2 == null || (userId = relationLabel2.getUserId()) == null) {
                        userId = "";
                    }
                    User user2 = comment2.getUser();
                    if (user2 != null && (secUid = user2.getSecUid()) != null) {
                        str = secUid;
                    }
                } else {
                    userId = null;
                    str = null;
                }
            }
            if (StringUtilsKt.isNonNullOrEmpty(userId)) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this.a);
                if (vHSharedDataComponentLIZIZ2 != null) {
                    c644350P9a = vHSharedDataComponentLIZIZ2.LJIIIIZZ;
                }
                C1039670d3K.LJIIJ(c644350P9a, userId, str);
            }
        }
    };

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        RelationDynamicLabel relationLabel;
        Comment comment;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        RelationLabelTextView relationLabelTextView = this.LJII;
        if (relationLabelTextView != null) {
            CommentItemViewState commentItemViewState = state.LIZ;
            if (commentItemViewState != null && (comment = commentItemViewState.getComment()) != null) {
                relationLabel = comment.getRelationLabel();
            } else {
                relationLabel = null;
            }
            relationLabelTextView.LJIL(relationLabel);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        RelationLabelTextView relationLabelTextView = (RelationLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._25h_res_0x7f0abd02);
        this.LJII = relationLabelTextView;
        if (relationLabelTextView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(relationLabelTextView, this.LJIIIIZZ);
        }
        if (C1038390d1G.LJ(this)) {
            RelationLabelTextView relationLabelTextView2 = this.LJII;
            if (relationLabelTextView2 != null) {
                relationLabelTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060198));
            }
            RelationLabelTextView relationLabelTextView3 = this.LJII;
            if (relationLabelTextView3 != null) {
                relationLabelTextView3.setBackgroundResource(R.drawable.__res_0x7f080814);
                return;
            }
            return;
        }
        if (!C1038390d1G.LIZLLL(this)) {
            return;
        }
        RelationLabelTextView relationLabelTextView4 = this.LJII;
        if (relationLabelTextView4 != null) {
            relationLabelTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060097));
        }
        RelationLabelTextView relationLabelTextView5 = this.LJII;
        if (relationLabelTextView5 == null) {
            return;
        }
        relationLabelTextView5.setBackgroundResource(R.drawable.__res_0x7f080813);
    }
}

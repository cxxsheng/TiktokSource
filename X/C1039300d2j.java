package X;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.widget.DynamicLabelTextView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039300d2j extends AbstractC1040350d4Q<C961380b13> {
    public final boolean LJI = true;
    public DynamicLabelTextView LJII;
    public DynamicLabelTextView LJIIIIZZ;

    @Override // X.AbstractC1040350d4Q
    public final boolean LJIIJ() {
        return this.LJI;
    }

    public static int LJJ(CommentItemViewState commentItemViewState) {
        Comment comment;
        List<CommentImageStruct> imageList;
        Emoji emoji = null;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        if (CommentHelper.LJFF(commentItemViewState)) {
            if (comment != null) {
                emoji = comment.getEmoji();
            }
            if ((emoji != null || ((comment != null && (((imageList = comment.getImageList()) != null && !imageList.isEmpty()) || (comment != null && comment.getAliasAweme() != null))) || C1044620dBJ.LJJJJIZL(comment) || C1044620dBJ.LJJI(comment))) && commentItemViewState != null) {
                if (!commentItemViewState.LJIJJ() || (commentItemViewState.LJIJJ() && comment != null && !comment.getUserBuried())) {
                    return 0;
                }
                return 8;
            }
            return 8;
        }
        return 8;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        DynamicLabelTextView dynamicLabelTextView;
        DynamicLabelTextView dynamicLabelTextView2;
        KeyEvent.Callback callback;
        KeyEvent.Callback callback2;
        DynamicLabelTextView dynamicLabelTextView3;
        DynamicLabelTextView dynamicLabelTextView4;
        C961380b13 state = (C961380b13) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C961380b13 c961380b13 = (C961380b13) this.LIZLLL;
        if ((c961380b13 == null || c961380b13.LIZ != state.LIZ || (dynamicLabelTextView4 = this.LJII) == null || dynamicLabelTextView4.getVisibility() != state.LIZ) && (dynamicLabelTextView = this.LJII) != null) {
            dynamicLabelTextView.setVisibility(state.LIZ);
        }
        C961380b13 c961380b132 = (C961380b13) this.LIZLLL;
        if ((c961380b132 == null || c961380b132.LIZIZ != state.LIZIZ || (dynamicLabelTextView3 = this.LJIIIIZZ) == null || dynamicLabelTextView3.getVisibility() != state.LIZIZ) && (dynamicLabelTextView2 = this.LJIIIIZZ) != null) {
            dynamicLabelTextView2.setVisibility(state.LIZIZ);
        }
        C1039820d3Z c1039820d3Z = (C1039820d3Z) LJIIIIZZ(C1039820d3Z.class);
        ConstraintLayout constraintLayout = null;
        if (c1039820d3Z != null) {
            callback = c1039820d3Z.LJIIIIZZ;
        } else {
            callback = null;
        }
        if (callback instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) callback;
        } else {
            C1039360d2p c1039360d2p = (C1039360d2p) LJIIIIZZ(C1039360d2p.class);
            if (c1039360d2p != null) {
                callback2 = c1039360d2p.LJIIIZ;
            } else {
                callback2 = null;
            }
            if (callback2 instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) callback2;
            }
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        DynamicLabelTextView dynamicLabelTextView5 = this.LJIIIIZZ;
        if (dynamicLabelTextView5 != null && ViewExtensionsKt.isVisibile(dynamicLabelTextView5)) {
            constraintSet.connect(R.id.d_t_res_0x7f0a1fe7, 3, R.id.ed7, 4, UnitUtils.dp2px(5.0d));
        }
        constraintSet.applyTo(constraintLayout);
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
        CommentItemViewState commentItemViewState;
        Comment comment;
        String ipLabel = null;
        if (obj instanceof CommentItemViewState) {
            commentItemViewState = (CommentItemViewState) obj;
            if (commentItemViewState != null && (comment = commentItemViewState.getComment()) != null) {
                ipLabel = comment.getIpLabel();
            }
        } else {
            commentItemViewState = null;
        }
        if (TextUtils.isEmpty(ipLabel)) {
            return new C961380b13(LJJ(commentItemViewState), 8);
        }
        return new C961380b13(8, LJJ(commentItemViewState));
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = (DynamicLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ed8);
        this.LJIIIIZZ = (DynamicLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ed7);
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
        if (foldableViewComponent != null) {
            foldableViewComponent.LJJ(this.LJII);
        }
        FoldableViewComponent foldableViewComponent2 = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
        if (foldableViewComponent2 != null) {
            foldableViewComponent2.LJJ(this.LJIIIIZZ);
        }
        DynamicLabelTextView dynamicLabelTextView = this.LJII;
        if (dynamicLabelTextView != null) {
            dynamicLabelTextView.setCornerRadius(Constants.LIZLLL);
        }
        DynamicLabelTextView dynamicLabelTextView2 = this.LJIIIIZZ;
        if (dynamicLabelTextView2 != null) {
            dynamicLabelTextView2.setCornerRadius(Constants.LIZLLL);
        }
        if (C1038390d1G.LJ(this)) {
            DynamicLabelTextView dynamicLabelTextView3 = this.LJII;
            if (dynamicLabelTextView3 != null) {
                dynamicLabelTextView3.setFillColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060056));
            }
            DynamicLabelTextView dynamicLabelTextView4 = this.LJII;
            if (dynamicLabelTextView4 != null) {
                dynamicLabelTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary));
            }
            DynamicLabelTextView dynamicLabelTextView5 = this.LJIIIIZZ;
            if (dynamicLabelTextView5 != null) {
                dynamicLabelTextView5.setFillColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060056));
            }
            DynamicLabelTextView dynamicLabelTextView6 = this.LJIIIIZZ;
            if (dynamicLabelTextView6 != null) {
                dynamicLabelTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary));
                return;
            }
            return;
        }
        if (!C1038390d1G.LIZLLL(this)) {
            return;
        }
        DynamicLabelTextView dynamicLabelTextView7 = this.LJII;
        if (dynamicLabelTextView7 != null) {
            dynamicLabelTextView7.setFillColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060078));
        }
        DynamicLabelTextView dynamicLabelTextView8 = this.LJII;
        if (dynamicLabelTextView8 != null) {
            dynamicLabelTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060097));
        }
        DynamicLabelTextView dynamicLabelTextView9 = this.LJIIIIZZ;
        if (dynamicLabelTextView9 != null) {
            dynamicLabelTextView9.setFillColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060078));
        }
        DynamicLabelTextView dynamicLabelTextView10 = this.LJIIIIZZ;
        if (dynamicLabelTextView10 == null) {
            return;
        }
        dynamicLabelTextView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060097));
    }
}

package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039970d3o extends AbstractC1037950d0Y {
    public ViewStubDelegate<LinearLayout> LJII;
    public SmartAvatarImageView LJIIIIZZ;
    public DuxTextView LJIIIZ;

    public final void LJJ() {
        View viewLIZJ;
        CommentItemViewState commentItemViewState;
        Integer numValueOf;
        CommentItemViewState commentItemViewState2;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        View viewLIZJ2;
        View viewLIZJ3;
        CommentItemViewState commentItemViewState5;
        SmartAvatarImageView smartAvatarImageView;
        String strLJJIIJ;
        String strLJJIFFI;
        CommentItemViewState commentItemViewState6;
        CommentItemViewState commentItemViewState7;
        View viewLIZJ4;
        View viewLIZJ5;
        GenericDraweeHierarchy hierarchy;
        RoundingParams roundingParams;
        CommentItemViewState commentItemViewState8;
        ViewStubDelegate<LinearLayout> viewStubDelegate = this.LJII;
        if (viewStubDelegate != null) {
            C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z != null && (commentItemViewState8 = c1037960d0Z.LIZ) != null && commentItemViewState8.LIZJ() == 0 && !viewStubDelegate.LIZJ) {
                return;
            }
            SmartAvatarImageView smartAvatarImageView2 = (SmartAvatarImageView) viewStubDelegate.LIZLLL(R.id.f6c);
            this.LJIIIIZZ = smartAvatarImageView2;
            if (smartAvatarImageView2 != null && (hierarchy = smartAvatarImageView2.getHierarchy()) != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
                int i = Constants.LIZ;
                roundingParams.setBorderWidth(Constants.LIZIZ);
                roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIL().getContext(), R.color.const_lSecondary));
            }
            ViewStubDelegate<LinearLayout> viewStubDelegate2 = this.LJII;
            String strLJJIIJZLJL = null;
            if (viewStubDelegate2 != null) {
                viewLIZJ = viewStubDelegate2.LIZJ();
            } else {
                viewLIZJ = null;
            }
            FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
            if (foldableViewComponent != null) {
                foldableViewComponent.LJJ(viewLIZJ);
            }
            this.LJIIIZ = (DuxTextView) viewStubDelegate.LIZLLL(R.id.f6d);
            if (C1038390d1G.LJ(this)) {
                DuxTextView duxTextView = this.LJIIIZ;
                if (duxTextView != null) {
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060187));
                }
                DuxTextView duxTextView2 = this.LJIIIZ;
                if (duxTextView2 != null) {
                    duxTextView2.setBackgroundResource(R.drawable.__res_0x7f08073a);
                }
            } else if (C1038390d1G.LIZLLL(this)) {
                DuxTextView duxTextView3 = this.LJIIIZ;
                if (duxTextView3 != null) {
                    duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060098));
                }
                DuxTextView duxTextView4 = this.LJIIIZ;
                if (duxTextView4 != null) {
                    duxTextView4.setBackgroundResource(R.drawable.__res_0x7f08073b);
                }
            } else {
                DuxTextView duxTextView5 = this.LJIIIZ;
                if (duxTextView5 != null) {
                    duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060192));
                }
                DuxTextView duxTextView6 = this.LJIIIZ;
                if (duxTextView6 != null) {
                    duxTextView6.setBackgroundResource(R.drawable.__res_0x7f08073c);
                }
            }
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null && (numValueOf = Integer.valueOf(commentItemViewState.LIZJ())) != null) {
                if (numValueOf.intValue() == 3) {
                    ViewStubDelegate<LinearLayout> viewStubDelegate3 = this.LJII;
                    if (viewStubDelegate3 != null && (viewLIZJ5 = viewStubDelegate3.LIZJ()) != null) {
                        viewLIZJ5.setVisibility(0);
                    }
                    ViewStubDelegate<LinearLayout> viewStubDelegate4 = this.LJII;
                    if (viewStubDelegate4 != null) {
                        smartAvatarImageView = (SmartAvatarImageView) viewStubDelegate4.LIZLLL(R.id.f6c);
                    } else {
                        smartAvatarImageView = null;
                    }
                    this.LJIIIIZZ = smartAvatarImageView;
                    FrescoHelper.LIZJ(this.LJIIIIZZ, C10W6.LIZJ().getAvatarThumb());
                    VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ != null) {
                        strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
                    } else {
                        strLJJIIJ = null;
                    }
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        strLJJIFFI = vHSharedDataComponentLIZIZ2.LJJIFFI();
                    } else {
                        strLJJIFFI = null;
                    }
                    VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ3 != null) {
                        strLJJIIJZLJL = vHSharedDataComponentLIZIZ3.LJJIIJZLJL();
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", strLJJIIJ);
                    eventMapBuilderNewBuilder.appendParam("author_id", strLJJIFFI);
                    eventMapBuilderNewBuilder.appendParam("group_id", strLJJIIJZLJL);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_shortcut_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobDiggCmtGuideShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                    ViewStubDelegate<LinearLayout> viewStubDelegate5 = this.LJII;
                    if (viewStubDelegate5 != null && (viewLIZJ4 = viewStubDelegate5.LIZJ()) != null) {
                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation.setDuration(200L);
                        viewLIZJ4.startAnimation(alphaAnimation);
                    }
                    C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z3 != null && (commentItemViewState7 = c1037960d0Z3.LIZ) != null) {
                        commentItemViewState7.LJJIIZ(1);
                    }
                    C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z4 != null && (commentItemViewState6 = c1037960d0Z4.LIZ) != null) {
                        commentItemViewState6.LJJIIJ(true);
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 1) {
                    viewStubDelegate.LIZJ().setVisibility(0);
                    FrescoHelper.LIZJ(this.LJIIIIZZ, C10W6.LIZJ().getAvatarThumb());
                    C1037960d0Z c1037960d0Z5 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z5 == null || (commentItemViewState5 = c1037960d0Z5.LIZ) == null) {
                        return;
                    }
                    commentItemViewState5.LJJIIJ(true);
                    return;
                }
                if (numValueOf == null) {
                    return;
                }
                if (numValueOf.intValue() == 2) {
                    ViewStubDelegate<LinearLayout> viewStubDelegate6 = this.LJII;
                    if (viewStubDelegate6 != null && (viewLIZJ3 = viewStubDelegate6.LIZJ()) != null) {
                        viewLIZJ3.setVisibility(8);
                    }
                    ViewStubDelegate<LinearLayout> viewStubDelegate7 = this.LJII;
                    if (viewStubDelegate7 != null && (viewLIZJ2 = viewStubDelegate7.LIZJ()) != null) {
                        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                        alphaAnimation2.setDuration(200L);
                        viewLIZJ2.startAnimation(alphaAnimation2);
                    }
                    C1037960d0Z c1037960d0Z6 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z6 != null && (commentItemViewState4 = c1037960d0Z6.LIZ) != null) {
                        commentItemViewState4.LJJIIZ(0);
                    }
                    C1037960d0Z c1037960d0Z7 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z7 == null || (commentItemViewState3 = c1037960d0Z7.LIZ) == null) {
                        return;
                    }
                    commentItemViewState3.LJJIIJ(false);
                    return;
                }
                if (numValueOf.intValue() != 0) {
                    return;
                }
                viewStubDelegate.LJII(8);
                C1037960d0Z c1037960d0Z8 = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z8 == null || (commentItemViewState2 = c1037960d0Z8.LIZ) == null) {
                    return;
                }
                commentItemViewState2.LJJIIJ(false);
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LJJ();
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        ViewStubDelegate<LinearLayout> viewStubDelegateLIZ = C1037840d0N.LIZ(R.id.f6e, itemView, false);
        this.LJII = viewStubDelegateLIZ;
        if (viewStubDelegateLIZ != null) {
            viewStubDelegateLIZ.LJFF(new ACListenerS61S0100000_24(this, 31));
        }
    }
}

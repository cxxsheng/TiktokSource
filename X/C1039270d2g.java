package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishImageCmtExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039270d2g extends AbstractC1037950d0Y {
    public View LJII;
    public ImageView LJIIIIZZ;
    public DmtTextView LJIIIZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        Comment comment;
        CommentItemViewState commentItemViewState;
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        if (c1047160dFP.isDuringPosting(comment)) {
            LJJIFFI(false);
        } else {
            if (!LJJ()) {
                return;
            }
            LJJIFFI(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            r2 = 0
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel r0 = r0.LJIIJJI
            if (r0 == 0) goto L2b
            boolean r1 = r0.dl1()
            r0 = 1
            if (r1 != r0) goto L2b
        L12:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentXiguaToFeedExperiment.LIZ(r0)
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJJIII()
        L22:
            boolean r0 = X.C1047100dFJ.LJII(r0)
            if (r0 == 0) goto L2d
            return r2
        L29:
            r0 = 0
            goto L22
        L2b:
            r0 = 0
            goto L12
        L2d:
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig r0 = r0.LJJII()
            if (r0 == 0) goto L3d
            boolean r2 = r0.isHasItemReplyButton()
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1039270d2g.LJJ():boolean");
    }

    public final boolean LJJI() {
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        Context context;
        boolean z;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        CommentRoot<?> commentRootLJIIJJI;
        InterfaceC1039280d2h interfaceC1039280d2h2;
        InterfaceC1039280d2h interfaceC1039280d2h3;
        InterfaceC1039280d2h interfaceC1039280d2h4;
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        Fragment fragment = null;
        if (vHSharedDataComponentLIZIZ2 != null) {
            videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ2.LJJIIZI();
        } else {
            videoCommentPageParamLJJIIZI = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ3 != null && (interfaceC1039280d2h4 = vHSharedDataComponentLIZIZ3.LJII) != null) {
            context = interfaceC1039280d2h4.getContext();
        } else {
            context = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ4 != null && (interfaceC1039280d2h3 = vHSharedDataComponentLIZIZ4.LJII) != null) {
            fragment = interfaceC1039280d2h3.getFragment();
        }
        if (videoCommentPageParamLJJIIZI != null) {
            if (videoCommentPageParamLJJIIZI.isInFlow()) {
                z = true;
            } else {
                z = false;
                if (videoCommentPageParamLJJIIZI == null) {
                    return false;
                }
            }
            if (!videoCommentPageParamLJJIIZI.isLandscape() && videoCommentPageParamLJJIIZI.isLandscapeStatus() == 0 && !C1045080dC3.LIZ(context)) {
                if (!(fragment instanceof ReplyTreeListFragment) || z) {
                    VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(this);
                    if ((vHSharedDataComponentLIZIZ5 == null || (interfaceC1039280d2h2 = vHSharedDataComponentLIZIZ5.LJII) == null || interfaceC1039280d2h2.LJI()) && (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null && (commentRootLJIIJJI = interfaceC1039280d2h.LJIIJJI()) != null && C1052020dNF.LJIILJJIL(commentRootLJIIJJI)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        CommentRoot<?> commentRootLJJIII;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Context contextLJIIIZ = LJIIIZ();
        CommentItemViewState commentItemViewState = state.LIZ;
        Comment comment2 = null;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ.LJJIII();
        } else {
            commentRootLJJIII = null;
        }
        new C1041510d6I(contextLJIIIZ, comment, commentRootLJJIII, false);
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        CommentItemViewState commentItemViewState2 = state.LIZ;
        if (commentItemViewState2 != null) {
            comment2 = commentItemViewState2.getComment();
        }
        if (c1047160dFP.isDuringPosting(comment2)) {
            LJJIFFI(false);
        } else {
            if (!LJJ()) {
                return;
            }
            LJJIFFI(true);
        }
    }

    public final void LJJII(boolean z) {
        KeyEvent.Callback callback;
        KeyEvent.Callback callback2;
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
        if (z) {
            constraintSet.connect(R.id.lhd, 3, R.id.lif, 3);
            constraintSet.connect(R.id.lhd, 4, R.id.lif, 4);
        } else {
            constraintSet.connect(R.id.lhd, 3, R.id._4io_res_0x7f0ac607, 3);
            constraintSet.connect(R.id.lhd, 4, R.id._4io_res_0x7f0ac607, 4);
        }
        constraintSet.applyTo(constraintLayout);
    }

    public final void LJJIFFI(boolean z) {
        List<CommentImageStruct> imageList;
        CommentItemViewState commentItemViewState;
        Comment comment;
        Aweme aliasAweme;
        View view;
        View view2;
        Comment comment2;
        String strLJJIIJ;
        String strLJJIIJZLJL;
        String strLIZ;
        String strLJIIJ;
        Integer numValueOf;
        DmtTextView dmtTextView;
        Drawable drawableTintDrawable;
        CommentItemViewState commentItemViewState2;
        Comment comment3;
        CommentItemViewState commentItemViewState3;
        Comment comment4;
        CommentItemViewState commentItemViewState4;
        CommentItemViewState commentItemViewState5;
        CommentItemViewState commentItemViewState6;
        Comment comment5;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        Drawable drawableLIZIZ = null;
        if (c1037960d0Z != null && (commentItemViewState6 = c1037960d0Z.LIZ) != null && (comment5 = commentItemViewState6.getComment()) != null) {
            imageList = comment5.getImageList();
        } else {
            imageList = null;
        }
        if (imageList != null) {
            LJJII(true);
        } else {
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null && (comment = commentItemViewState.getComment()) != null && (aliasAweme = comment.getAliasAweme()) != null && aliasAweme.getAwemeType() == 134) {
                LJJII(false);
            }
        }
        if (z) {
            if (CommentPublishImageCmtExperiment.LIZIZ()) {
                C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z3 != null && (commentItemViewState5 = c1037960d0Z3.LIZ) != null) {
                    comment2 = commentItemViewState5.getComment();
                } else {
                    comment2 = null;
                }
                if (C1044620dBJ.LJJJI(comment2) && LJJI()) {
                    View view3 = this.LJII;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    ImageView imageView = this.LJIIIIZZ;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    DmtTextView dmtTextView2 = this.LJIIIZ;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(0);
                    }
                    String curUserId = AccountProxyService.userService().getCurUserId();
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
                    C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z4 != null && (commentItemViewState4 = c1037960d0Z4.LIZ) != null) {
                        strLIZ = C1043910dAA.LIZ(commentItemViewState4);
                    } else {
                        strLIZ = null;
                    }
                    C1037960d0Z c1037960d0Z5 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z5 != null && (commentItemViewState3 = c1037960d0Z5.LIZ) != null && (comment4 = commentItemViewState3.getComment()) != null) {
                        strLJIIJ = C1044620dBJ.LJIIJ(comment4);
                    } else {
                        strLJIIJ = null;
                    }
                    C1037960d0Z c1037960d0Z6 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z6 != null && (commentItemViewState2 = c1037960d0Z6.LIZ) != null && (comment3 = commentItemViewState2.getComment()) != null) {
                        numValueOf = Integer.valueOf(C1044620dBJ.LJII(comment3));
                    } else {
                        numValueOf = null;
                    }
                    C1054250dQq.LIZIZ(numValueOf, curUserId, strLJJIIJ, strLJJIIJZLJL, strLIZ, strLJIIJ);
                    ImageView imageView2 = this.LJIIIIZZ;
                    if (imageView2 != null) {
                        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
                        if (commentColorModeLIZ != null) {
                            drawableTintDrawable = CommentColorUtil.tintDrawable(LJIIIZ(), R.drawable.__res_0x7f082bb1, R.color.TextPrimary, commentColorModeLIZ);
                        } else {
                            drawableTintDrawable = null;
                        }
                        imageView2.setImageDrawable(drawableTintDrawable);
                    }
                    ImageView imageView3 = this.LJIIIIZZ;
                    if (imageView3 != null) {
                        CommentColorMode commentColorModeLIZ2 = C1038390d1G.LIZ(this);
                        if (commentColorModeLIZ2 != null) {
                            drawableLIZIZ = CommentColorUtil.LIZIZ(LJIIIZ(), R.drawable.__res_0x7f0807f9, commentColorModeLIZ2);
                        }
                        imageView3.setBackground(drawableLIZIZ);
                    }
                    CommentColorMode commentColorModeLIZ3 = C1038390d1G.LIZ(this);
                    if (commentColorModeLIZ3 != null && (dmtTextView = this.LJIIIZ) != null) {
                        dmtTextView.setTextColor(CommentColorUtil.LIZ(LJIIIZ(), R.color.TextPrimary, commentColorModeLIZ3));
                        return;
                    }
                    return;
                }
            }
            if (!CommentPublishImageCmtExperiment.LIZIZ() || (view2 = this.LJII) == null) {
                return;
            }
            view2.setVisibility(8);
            return;
        }
        if (!CommentPublishImageCmtExperiment.LIZIZ() || (view = this.LJII) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        if (CommentPublishImageCmtExperiment.LIZIZ()) {
            this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lhd);
            this.LJIIIIZZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5s);
            this.LJIIIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5t);
            FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
            if (foldableViewComponent != null) {
                foldableViewComponent.LJJ(this.LJII);
            }
        }
    }
}

package X;

import Y.ACListenerS26S0200000_13;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishImageCmtExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040500d4f extends AbstractC1037950d0Y {
    public RemoteImageView LJII;
    public ImageView LJIIIIZZ;
    public CircularProgressView LJIIIZ;
    public TextView LJIIJ;
    public TextView LJIIJJI;
    public C678740Qd3 LJIIL;
    public ViewStubDelegate<ConstraintLayout> LJIILIIL;
    public View LJIILJJIL;
    public View LJIILL;
    public ImageView LJIILLIIL;
    public DmtTextView LJIIZILJ;
    public View LJIJ;
    public ImageView LJIJI;
    public DmtTextView LJIJJ;
    public C1041510d6I LJIJJLI;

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
            if (!LJJI()) {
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
    public final boolean LJJI() {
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1040500d4f.LJJI():boolean");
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
        LJJII(comment);
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        CommentItemViewState commentItemViewState2 = state.LIZ;
        if (commentItemViewState2 != null) {
            comment2 = commentItemViewState2.getComment();
        }
        if (c1047160dFP.isDuringPosting(comment2)) {
            LJJIFFI(false);
        } else {
            if (!LJJI()) {
                return;
            }
            LJJIFFI(true);
        }
    }

    public final void LJJ(boolean z) {
        View view;
        TextView textView;
        View view2;
        C1039270d2g c1039270d2g;
        View view3;
        CommentItemViewState commentItemViewState;
        Comment comment;
        C1039270d2g c1039270d2g2;
        CommentItemViewState commentItemViewState2;
        Comment comment2;
        C1039270d2g c1039270d2g3;
        TextView textView2;
        CommentItemViewState commentItemViewState3;
        Comment comment3;
        C1039270d2g c1039270d2g4;
        View view4;
        CommentItemViewState commentItemViewState4;
        Comment comment4 = null;
        if (z) {
            if (CommentPublishImageCmtExperiment.LIZIZ()) {
                C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z != null && (commentItemViewState4 = c1037960d0Z.LIZ) != null) {
                    comment3 = commentItemViewState4.getComment();
                } else {
                    comment3 = null;
                }
                if (C1044620dBJ.LJJJI(comment3) && (c1039270d2g4 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) != null && c1039270d2g4.LJJI()) {
                    C1039270d2g c1039270d2g5 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class);
                    if (c1039270d2g5 != null && (view4 = c1039270d2g5.LJII) != null) {
                        view4.setVisibility(0);
                        return;
                    }
                    return;
                }
            }
            if (CommentPublishImageCmtExperiment.LIZJ()) {
                C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z2 != null && (commentItemViewState3 = c1037960d0Z2.LIZ) != null) {
                    comment2 = commentItemViewState3.getComment();
                } else {
                    comment2 = null;
                }
                if (C1044620dBJ.LJJJI(comment2) && (c1039270d2g3 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) != null && c1039270d2g3.LJJI()) {
                    C1039290d2i c1039290d2i = (C1039290d2i) LJIIIIZZ(C1039290d2i.class);
                    if (c1039290d2i == null || (textView2 = c1039290d2i.LJII) == null) {
                        return;
                    }
                    textView2.setVisibility(0);
                    return;
                }
            }
            C1041510d6I c1041510d6I = this.LJIJJLI;
            if (c1041510d6I != null && c1041510d6I.LIZJ()) {
                C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z3 != null && (commentItemViewState2 = c1037960d0Z3.LIZ) != null) {
                    comment = commentItemViewState2.getComment();
                } else {
                    comment = null;
                }
                if (C1044620dBJ.LJJJI(comment) && (c1039270d2g2 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) != null && c1039270d2g2.LJJI()) {
                    View view5 = this.LJIILL;
                    if (view5 == null) {
                        return;
                    }
                    view5.setVisibility(0);
                    return;
                }
            }
            if (!CommentPublishImageCmtExperiment.LIZLLL()) {
                return;
            }
            C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z4 != null && (commentItemViewState = c1037960d0Z4.LIZ) != null) {
                comment4 = commentItemViewState.getComment();
            }
            if (!C1044620dBJ.LJJJI(comment4) || (c1039270d2g = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) == null || !c1039270d2g.LJJI() || (view3 = this.LJIJ) == null) {
                return;
            }
            view3.setVisibility(0);
            return;
        }
        if (CommentPublishImageCmtExperiment.LIZIZ()) {
            C1039270d2g c1039270d2g6 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class);
            if (c1039270d2g6 == null || (view2 = c1039270d2g6.LJII) == null) {
                return;
            }
            view2.setVisibility(8);
            return;
        }
        if (CommentPublishImageCmtExperiment.LIZJ()) {
            C1039290d2i c1039290d2i2 = (C1039290d2i) LJIIIIZZ(C1039290d2i.class);
            if (c1039290d2i2 == null || (textView = c1039290d2i2.LJII) == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (this.LJIJJLI != null && C1041510d6I.LIZ()) {
            View view6 = this.LJIILL;
            if (view6 == null) {
                return;
            }
            view6.setVisibility(8);
            return;
        }
        if (!CommentPublishImageCmtExperiment.LIZLLL() || (view = this.LJIJ) == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void LJJIFFI(boolean z) {
        View view;
        View view2;
        boolean z2;
        C1039270d2g c1039270d2g;
        Comment comment;
        View viewLIZLLL;
        ImageView imageView;
        DmtTextView dmtTextView;
        String strLJJIIJ;
        String strLJJIIJZLJL;
        String strLIZ;
        String strLJIIJ;
        CommentItemViewState commentItemViewState;
        Comment comment2;
        CommentItemViewState commentItemViewState2;
        Comment comment3;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        C1039270d2g c1039270d2g2;
        Comment comment4;
        View viewLIZLLL2;
        ImageView imageView2;
        DmtTextView dmtTextView2;
        String strLJJIIJ2;
        String strLJJIIJZLJL2;
        String strLIZ2;
        String strLJIIJ2;
        CommentItemViewState commentItemViewState5;
        Comment comment5;
        CommentItemViewState commentItemViewState6;
        Comment comment6;
        CommentItemViewState commentItemViewState7;
        CommentItemViewState commentItemViewState8;
        if (CommentPublishImageCmtExperiment.LIZLLL()) {
            View view3 = this.LJIJ;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else if (this.LJIJJLI != null && C1041510d6I.LIZ() && (view = this.LJIILL) != null) {
            view.setVisibility(8);
        }
        if (z) {
            C1041510d6I c1041510d6I = this.LJIJJLI;
            if (c1041510d6I != null && c1041510d6I.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Integer numValueOf = null;
            if (z2 && (c1039270d2g2 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) != null && c1039270d2g2.LJJI()) {
                C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z != null && (commentItemViewState8 = c1037960d0Z.LIZ) != null) {
                    comment4 = commentItemViewState8.getComment();
                } else {
                    comment4 = null;
                }
                if (C1044620dBJ.LJJJI(comment4)) {
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate = this.LJIILIIL;
                    if (viewStubDelegate != null) {
                        viewLIZLLL2 = viewStubDelegate.LIZLLL(R.id._4h6_res_0x7f0ac5f1);
                    } else {
                        viewLIZLLL2 = null;
                    }
                    this.LJIILL = viewLIZLLL2;
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.LJIILIIL;
                    if (viewStubDelegate2 != null) {
                        imageView2 = (ImageView) viewStubDelegate2.LIZLLL(R.id._4fa_res_0x7f0ac57f);
                    } else {
                        imageView2 = null;
                    }
                    this.LJIILLIIL = imageView2;
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate3 = this.LJIILIIL;
                    if (viewStubDelegate3 != null) {
                        dmtTextView2 = (DmtTextView) viewStubDelegate3.LIZLLL(R.id._4fb_res_0x7f0ac580);
                    } else {
                        dmtTextView2 = null;
                    }
                    this.LJIIZILJ = dmtTextView2;
                    View view4 = this.LJIILL;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    ImageView imageView3 = this.LJIILLIIL;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    DmtTextView dmtTextView3 = this.LJIIZILJ;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(0);
                    }
                    View view5 = this.LJIILL;
                    if (view5 != null) {
                        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view5);
                        c1317904z0LIZ.LIZ(R.color.__res_0x7f061793);
                        float f = Constants.LJ;
                        c1317904z0LIZ.LIZIZ(0.0f, 0.0f, f, f);
                        c1317904z0LIZ.LIZJ();
                    }
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ != null) {
                        strLJJIIJ2 = vHSharedDataComponentLIZIZ.LJJIIJ();
                    } else {
                        strLJJIIJ2 = null;
                    }
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        strLJJIIJZLJL2 = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
                    } else {
                        strLJJIIJZLJL2 = null;
                    }
                    C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z2 != null && (commentItemViewState7 = c1037960d0Z2.LIZ) != null) {
                        strLIZ2 = C1043910dAA.LIZ(commentItemViewState7);
                    } else {
                        strLIZ2 = null;
                    }
                    C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z3 != null && (commentItemViewState6 = c1037960d0Z3.LIZ) != null && (comment6 = commentItemViewState6.getComment()) != null) {
                        strLJIIJ2 = C1044620dBJ.LJIIJ(comment6);
                    } else {
                        strLJIIJ2 = null;
                    }
                    C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z4 != null && (commentItemViewState5 = c1037960d0Z4.LIZ) != null && (comment5 = commentItemViewState5.getComment()) != null) {
                        numValueOf = Integer.valueOf(C1044620dBJ.LJII(comment5));
                    }
                    C1054250dQq.LIZIZ(numValueOf, curUserId, strLJJIIJ2, strLJJIIJZLJL2, strLIZ2, strLJIIJ2);
                    ImageView imageView4 = this.LJIILLIIL;
                    if (imageView4 != null) {
                        imageView4.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082af1, R.color.ConstTextInverse, LJIIIZ()));
                    }
                    View view6 = this.LJIILL;
                    if (view6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS26S0200000_13(view6, this, 12));
                        return;
                    }
                    return;
                }
            }
            if (!CommentPublishImageCmtExperiment.LIZLLL() || (c1039270d2g = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) == null || !c1039270d2g.LJJI()) {
                return;
            }
            C1037960d0Z c1037960d0Z5 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z5 != null && (commentItemViewState4 = c1037960d0Z5.LIZ) != null) {
                comment = commentItemViewState4.getComment();
            } else {
                comment = null;
            }
            if (!C1044620dBJ.LJJJI(comment)) {
                return;
            }
            ViewStubDelegate<ConstraintLayout> viewStubDelegate4 = this.LJIILIIL;
            if (viewStubDelegate4 != null) {
                viewLIZLLL = viewStubDelegate4.LIZLLL(R.id._4h__res_0x7f0ac5f5);
            } else {
                viewLIZLLL = null;
            }
            this.LJIJ = viewLIZLLL;
            ViewStubDelegate<ConstraintLayout> viewStubDelegate5 = this.LJIILIIL;
            if (viewStubDelegate5 != null) {
                imageView = (ImageView) viewStubDelegate5.LIZLLL(R.id._4ij_res_0x7f0ac602);
            } else {
                imageView = null;
            }
            this.LJIJI = imageView;
            ViewStubDelegate<ConstraintLayout> viewStubDelegate6 = this.LJIILIIL;
            if (viewStubDelegate6 != null) {
                dmtTextView = (DmtTextView) viewStubDelegate6.LIZLLL(R.id._4ik_res_0x7f0ac603);
            } else {
                dmtTextView = null;
            }
            this.LJIJJ = dmtTextView;
            View view7 = this.LJIJ;
            if (view7 != null) {
                view7.setVisibility(0);
            }
            ImageView imageView5 = this.LJIJI;
            if (imageView5 != null) {
                imageView5.setVisibility(0);
            }
            DmtTextView dmtTextView4 = this.LJIJJ;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(0);
            }
            String curUserId2 = AccountProxyService.userService().getCurUserId();
            VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ3 != null) {
                strLJJIIJ = vHSharedDataComponentLIZIZ3.LJJIIJ();
            } else {
                strLJJIIJ = null;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ4 != null) {
                strLJJIIJZLJL = vHSharedDataComponentLIZIZ4.LJJIIJZLJL();
            } else {
                strLJJIIJZLJL = null;
            }
            C1037960d0Z c1037960d0Z6 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z6 != null && (commentItemViewState3 = c1037960d0Z6.LIZ) != null) {
                strLIZ = C1043910dAA.LIZ(commentItemViewState3);
            } else {
                strLIZ = null;
            }
            C1037960d0Z c1037960d0Z7 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z7 != null && (commentItemViewState2 = c1037960d0Z7.LIZ) != null && (comment3 = commentItemViewState2.getComment()) != null) {
                strLJIIJ = C1044620dBJ.LJIIJ(comment3);
            } else {
                strLJIIJ = null;
            }
            C1037960d0Z c1037960d0Z8 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z8 != null && (commentItemViewState = c1037960d0Z8.LIZ) != null && (comment2 = commentItemViewState.getComment()) != null) {
                numValueOf = Integer.valueOf(C1044620dBJ.LJII(comment2));
            }
            C1054250dQq.LIZIZ(numValueOf, curUserId2, strLJJIIJ, strLJJIIJZLJL, strLIZ, strLJIIJ);
            ImageView imageView6 = this.LJIJI;
            if (imageView6 != null) {
                imageView6.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082bb0, R.color.__res_0x7f060095, LJIIIZ()));
            }
            View view8 = this.LJIJ;
            if (view8 == null) {
                return;
            }
            C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(view8);
            c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(16.0d));
            c1317904z0LIZ2.LIZ(R.color.__res_0x7f06103a);
            c1317904z0LIZ2.LIZJ();
            return;
        }
        if (this.LJIJJLI != null && C1041510d6I.LIZ()) {
            View view9 = this.LJIILL;
            if (view9 == null) {
                return;
            }
            view9.setVisibility(8);
            return;
        }
        if (!CommentPublishImageCmtExperiment.LIZLLL() || (view2 = this.LJIJ) == null) {
            return;
        }
        view2.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016f  */
    /* JADX WARN: Type inference failed for: r0v60, types: [X.0Qd3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(com.ss.android.ugc.aweme.comment.model.Comment r11) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1040500d4f.LJJII(com.ss.android.ugc.aweme.comment.model.Comment):void");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIILIIL = C1037840d0N.LIZ(R.id._4io_res_0x7f0ac607, itemView, false);
    }
}

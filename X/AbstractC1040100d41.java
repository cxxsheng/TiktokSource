package X;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.CommentImageViewWrapper;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.PublishComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.BuryComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.DiggComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateEntranceComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.experiment.CommentTranslateVhExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.experiment.CommentOptSettingsForRootComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d41, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1040100d41 extends AbstractC1040360d4R implements InterfaceC1041550d6M, InterfaceC1041660d6X, InterfaceC1041650d6W<Comment> {
    public Comment c;
    public ICommentItem d;
    public InterfaceC1041670d6Y e;

    @Override // X.InterfaceC1041550d6M
    public final void LLLL() {
    }

    @Override // X.InterfaceC1041550d6M
    public final void d1(String str) {
    }

    @Override // X.InterfaceC1041650d6W
    public final /* bridge */ /* synthetic */ void onBind(Comment comment) {
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAuthorId(String str) {
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAweme(Aweme aweme) {
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAwemeId(String str) {
    }

    @Override // X.InterfaceC1041550d6M
    public final void setPageType(int i) {
    }

    @Override // X.InterfaceC1041550d6M
    public final void setPreviousPage(String str) {
    }

    @Override // X.InterfaceC1041550d6M
    public final ICommentItem LLJJ() {
        return this.d;
    }

    @Override // X.InterfaceC1041550d6M
    public final Comment getComment() {
        return this.c;
    }

    @Override // X.InterfaceC1041550d6M
    public final View getItemView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final View getRootView() {
        C1039820d3Z c1039820d3Z = (C1039820d3Z) h2(C1039820d3Z.class);
        if (c1039820d3Z != null) {
            return c1039820d3Z.LJIIIIZZ;
        }
        return null;
    }

    public final void i2() {
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) h2(FoldableViewComponent.class);
        if (foldableViewComponent != null) {
            foldableViewComponent.LJJII();
        }
    }

    @Override // X.InterfaceC1041550d6M
    public final void LJJIIJ() {
        C1038060d0j c1038060d0j;
        C1038270d14 c1038270d14 = (C1038270d14) h2(C1038270d14.class);
        if (c1038270d14 != null && (c1038060d0j = (C1038060d0j) c1038270d14.LIZLLL) != null) {
            c1038270d14.LJIILL(c1038060d0j);
            c1038270d14.LJJI(c1038060d0j);
        }
    }

    @Override // X.InterfaceC1041550d6M
    public final void LLLI() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((AbstractC1040350d4Q) it.next()).LJIJJLI();
        }
    }

    @Override // X.InterfaceC1041660d6X
    public final View getAnchorView() {
        BuryComponent buryComponent = (BuryComponent) h2(BuryComponent.class);
        if (buryComponent != null) {
            BuryView2 buryView2 = buryComponent.LJI;
            if (buryView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            } else {
                return buryView2;
            }
        }
        return null;
    }

    public final void j2() {
        C1037960d0Z c1037960d0Z;
        CommentItemViewState commentItemViewState;
        CommentItemViewState commentItemViewState2;
        CommentItemViewState commentItemViewState3;
        C1039970d3o c1039970d3o = (C1039970d3o) h2(C1039970d3o.class);
        if (c1039970d3o != null && (c1037960d0Z = (C1037960d0Z) c1039970d3o.LIZLLL) != null && (commentItemViewState = c1037960d0Z.LIZ) != null && commentItemViewState.LJIILL()) {
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) c1039970d3o.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState3 = c1037960d0Z2.LIZ) != null && commentItemViewState3.LJIILIIL()) {
                return;
            }
            C1037960d0Z c1037960d0Z3 = (C1037960d0Z) c1039970d3o.LIZLLL;
            if (c1037960d0Z3 != null && (commentItemViewState2 = c1037960d0Z3.LIZ) != null) {
                commentItemViewState2.LJJIIZ(3);
            }
            c1039970d3o.LJJ();
        }
    }

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
        TranslateEntranceComponent translateEntranceComponent;
        if (((Number) CommentTranslateVhExp.LIZ.getValue()).intValue() == 1 && (translateEntranceComponent = (TranslateEntranceComponent) h2(TranslateEntranceComponent.class)) != null) {
            DuxPopover duxPopover = translateEntranceComponent.LJIIJ;
            if (duxPopover != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            Runnable runnable = translateEntranceComponent.LJIIJJI;
            if (runnable != null) {
                ThreadUtils.LIZ(runnable);
            }
            C1040130d44 c1040130d44 = translateEntranceComponent.LJIIZILJ;
            if (c1040130d44 != null) {
                c1040130d44.a.clear();
            }
        }
        PublishComponent publishComponent = (PublishComponent) h2(PublishComponent.class);
        if (publishComponent != null) {
            DuxPopover duxPopover2 = publishComponent.LJIIJ;
            if (duxPopover2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
            }
            RunnableC1040060d3x runnableC1040060d3x = publishComponent.LJIIJJI;
            if (runnableC1040060d3x != null) {
                ThreadUtils.LIZ(runnableC1040060d3x);
            }
        }
    }

    @Override // X.InterfaceC1041550d6M
    public final void V() {
        C1037960d0Z c1037960d0Z;
        CommentItemViewState commentItemViewState;
        Comment comment;
        List<CommentImageStruct> imageList;
        int size;
        CommentItemViewState commentItemViewState2;
        Comment comment2;
        List<CommentImageStruct> imageList2;
        CommentImageStruct commentImageStruct;
        CommentItemViewState commentItemViewState3;
        Comment comment3;
        List<CommentImageStruct> imageList3;
        CommentImageStruct commentImageStruct2;
        CommentItemViewState commentItemViewState4;
        Comment comment4;
        List<CommentImageStruct> imageList4;
        ImageCommentComponent imageCommentComponent = (ImageCommentComponent) h2(ImageCommentComponent.class);
        if (imageCommentComponent != null) {
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) imageCommentComponent.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState4 = c1037960d0Z2.LIZ) != null && (comment4 = commentItemViewState4.getComment()) != null && (imageList4 = comment4.getImageList()) != null) {
                commentImageStruct2 = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList4, 0);
            } else {
                commentImageStruct2 = null;
            }
            imageCommentComponent.LJJIJIIJI(commentImageStruct2);
        }
        C1037040cz5 c1037040cz5 = (C1037040cz5) h2(C1037040cz5.class);
        if (c1037040cz5 != null && C1037030cz4.LIZ() && (c1037960d0Z = (C1037960d0Z) c1037040cz5.LIZLLL) != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (comment = commentItemViewState.getComment()) != null && (imageList = comment.getImageList()) != null && imageList.size() > 1) {
            C1037960d0Z c1037960d0Z3 = (C1037960d0Z) c1037040cz5.LIZLLL;
            if (c1037960d0Z3 != null && (commentItemViewState3 = c1037960d0Z3.LIZ) != null && (comment3 = commentItemViewState3.getComment()) != null && (imageList3 = comment3.getImageList()) != null) {
                size = imageList3.size();
            } else {
                size = 0;
            }
            int iMin = Math.min(size, 3);
            for (int i = 0; i < iMin; i++) {
                C1037960d0Z c1037960d0Z4 = (C1037960d0Z) c1037040cz5.LIZLLL;
                if (c1037960d0Z4 != null && (commentItemViewState2 = c1037960d0Z4.LIZ) != null && (comment2 = commentItemViewState2.getComment()) != null && (imageList2 = comment2.getImageList()) != null && (commentImageStruct = imageList2.get(i)) != null) {
                    ((CommentImageViewWrapper) ((ArrayList) c1037040cz5.LJIIIIZZ).get(i)).LIZLLL(commentImageStruct);
                }
            }
        }
    }

    @Override // X.InterfaceC1041550d6M
    public final void D0(ICommentItem iCommentItem) {
        LLILZIL(iCommentItem, null);
    }

    @Override // X.InterfaceC1041550d6M
    public final void t1(C1040310d4M c1040310d4M) {
        DiggComponent diggComponent = (DiggComponent) h2(DiggComponent.class);
        if (diggComponent != null) {
            diggComponent.LJJII(c1040310d4M);
        }
    }

    public final void l2(Comment comment) {
        CommentItemViewState commentItemViewState;
        Comment comment2;
        CommentItemViewState commentItemViewState2;
        Comment comment3;
        CommentItemViewState commentItemViewState3;
        Comment comment4;
        Intrinsics.checkNotNullParameter(comment, "comment");
        Comment comment5 = this.c;
        if (comment5 != null) {
            comment5.setUserBuried(comment.getUserBuried());
        }
        Comment comment6 = this.c;
        if (comment6 != null) {
            comment6.setUserDigged(comment.getUserDigged());
        }
        Comment comment7 = this.c;
        if (comment7 != null) {
            comment7.setLabelList(comment.getLabelList());
        }
        ICommentItem iCommentItem = this.d;
        if ((iCommentItem instanceof CommentItemViewState) && (commentItemViewState3 = (CommentItemViewState) iCommentItem) != null && (comment4 = commentItemViewState3.getComment()) != null) {
            comment4.setUserBuried(comment.getUserBuried());
        }
        ICommentItem iCommentItem2 = this.d;
        if ((iCommentItem2 instanceof CommentItemViewState) && (commentItemViewState2 = (CommentItemViewState) iCommentItem2) != null && (comment3 = commentItemViewState2.getComment()) != null) {
            comment3.setUserDigged(comment.getUserDigged());
        }
        ICommentItem iCommentItem3 = this.d;
        if ((iCommentItem3 instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItem3) != null && (comment2 = commentItemViewState.getComment()) != null) {
            comment2.setLabelList(comment.getLabelList());
        }
        AbstractC1040350d4Q abstractC1040350d4QH2 = h2(C1038290d16.class);
        if (abstractC1040350d4QH2 != null) {
            abstractC1040350d4QH2.LJIIZILJ(this.d, null);
        }
        AbstractC1040350d4Q abstractC1040350d4QH22 = h2(FoldableViewComponent.class);
        if (abstractC1040350d4QH22 != null) {
            abstractC1040350d4QH22.LJIIZILJ(this.d, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1040100d41(View itemView, final List<? extends AbstractC1040350d4Q<? extends InterfaceC961310b0w>> componentList) {
        super(itemView, ((Boolean) CommentOptSettingsForRootComponent.LIZ.getValue()).booleanValue() ? CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1040340d4P<InterfaceC961310b0w>(componentList) { // from class: X.0d1B
            public final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LJII;

            @Override // X.AbstractC1040340d4P
            public final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LJJ() {
                return this.LJII;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(componentList, "list");
                this.LJII = componentList;
            }
        }) : componentList);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(componentList, "componentList");
    }

    @Override // X.InterfaceC1041550d6M
    public final void LLILZIL(ICommentItem iCommentItem, Rect rect) {
        if (iCommentItem instanceof InterfaceC1040120d43) {
            this.c = ((InterfaceC1040120d43) iCommentItem).getComment();
        }
        this.d = iCommentItem;
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((AbstractC1040350d4Q) it.next()).LJIIZILJ(iCommentItem, rect);
        }
    }

    public final void k2(int i, CommentItemViewState commentItemViewState) {
        View view;
        final C1039360d2p c1039360d2p = (C1039360d2p) h2(C1039360d2p.class);
        if (c1039360d2p != null) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && (view = c1039360d2p.LJIIIZ) != null) {
                        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0d42
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2;
                                CommentItemViewState commentItemViewState2;
                                C1039360d2p c1039360d2p2 = c1039360d2p;
                                View view2 = c1039360d2p2.LJIIIZ;
                                int[] iArr = new int[2];
                                Context context = c1039360d2p2.LJIIL().getContext();
                                if (C1038390d1G.LJ(c1039360d2p)) {
                                    i2 = R.color.__res_0x7f060040;
                                } else if (C1038390d1G.LIZLLL(c1039360d2p)) {
                                    i2 = R.color.__res_0x7f060091;
                                } else {
                                    i2 = R.color.BGInputReverse;
                                }
                                iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2);
                                iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1039360d2p.LJIIL().getContext(), R.color.SDQuaternary);
                                c1039360d2p2.LJIIJ = ObjectAnimator.ofInt(view2, "backgroundColor", iArr);
                                ValueAnimator valueAnimator = c1039360d2p.LJIIJ;
                                if (valueAnimator != null) {
                                    valueAnimator.setDuration(PageSessionHandleDelay.DEFAULT);
                                }
                                ValueAnimator valueAnimator2 = c1039360d2p.LJIIJ;
                                if (valueAnimator2 != null) {
                                    valueAnimator2.setEvaluator(new ArgbEvaluator());
                                }
                                ValueAnimator valueAnimator3 = c1039360d2p.LJIIJ;
                                if (valueAnimator3 != null) {
                                    valueAnimator3.start();
                                }
                                C1037960d0Z c1037960d0Z = (C1037960d0Z) c1039360d2p.LIZLLL;
                                if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null) {
                                    commentItemViewState2.LJJIL(false);
                                }
                            }
                        }, 300L);
                        return;
                    }
                    return;
                }
                commentItemViewState.LJJIJL(false);
                c1039360d2p.LJJI(false);
                return;
            }
            commentItemViewState.LJJIJL(true);
            c1039360d2p.LJJI(true);
        }
    }
}

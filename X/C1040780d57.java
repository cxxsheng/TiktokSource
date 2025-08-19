package X;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d57, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040780d57 extends AbstractC1040700d4z {
    @Override // X.AbstractC1040700d4z
    public final int LJI() {
        return 0;
    }

    @Override // X.AbstractC1041740d6f, X.InterfaceC1043320d9D
    public final void LJ(InterfaceC1041790d6k context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1059710dZe.LIZ(context.getAdapter(), C1040850d5E.class, new Consumer() { // from class: X.0d54
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                boolean zLJIL;
                final View view;
                CommentItemViewState commentItemViewState;
                RecyclerView.ViewHolder viewHolder = ((C1040850d5E) obj).LIZIZ;
                if (viewHolder instanceof ViewOnClickListenerC1040410d4W) {
                    final ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W = (ViewOnClickListenerC1040410d4W) viewHolder;
                    ICommentItem iCommentItem = viewOnClickListenerC1040410d4W.e;
                    if ((iCommentItem instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItem) != null) {
                        zLJIL = commentItemViewState.LJIL();
                    } else {
                        zLJIL = false;
                    }
                    if (viewOnClickListenerC1040410d4W.d != null && zLJIL && (view = viewOnClickListenerC1040410d4W.f2834t) != null) {
                        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0d52
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                CommentItemViewState commentItemViewState2;
                                View view2 = view;
                                int[] iArr = new int[2];
                                Context context2 = view2.getContext();
                                boolean zP2 = viewOnClickListenerC1040410d4W.p2();
                                int i = R.color.__res_0x7f060040;
                                if (!zP2 && !viewOnClickListenerC1040410d4W.isDarkMode()) {
                                    i = R.color.BGInputReverse;
                                }
                                iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i);
                                iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.SDQuaternary);
                                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view2, "backgroundColor", iArr);
                                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                                objectAnimatorOfInt.setDuration(PageSessionHandleDelay.DEFAULT);
                                objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                                objectAnimatorOfInt.start();
                                ICommentItem iCommentItem2 = viewOnClickListenerC1040410d4W.e;
                                if ((iCommentItem2 instanceof CommentItemViewState) && (commentItemViewState2 = (CommentItemViewState) iCommentItem2) != null) {
                                    commentItemViewState2.LJJIL(false);
                                }
                            }
                        }, 300L);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1042970d8e
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1041540d6L.LIZ(holder, LJFF(), i);
    }

    @Override // X.InterfaceC1042970d8e
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent, int i) throws Throwable {
        ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W;
        String authorUid;
        String groupId;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1041590d6Q c1041590d6QLIZLLL = LJFF().LIZLLL();
        c1041590d6QLIZLLL.getClass();
        RecyclerView.ViewHolder viewHolderLJFF = c1041590d6QLIZLLL.LJFF(i);
        String eventType = null;
        if (!(viewHolderLJFF instanceof ViewOnClickListenerC1040410d4W) || (viewOnClickListenerC1040410d4W = (ViewOnClickListenerC1040410d4W) viewHolderLJFF) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0462, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            viewOnClickListenerC1040410d4W = new ViewOnClickListenerC1040410d4W(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1041590d6QLIZLLL.LIZJ);
        }
        VideoCommentPageParam videoCommentPageParamLJ = c1041590d6QLIZLLL.LJ();
        if (videoCommentPageParamLJ != null) {
            authorUid = videoCommentPageParamLJ.getAuthorUid();
        } else {
            authorUid = null;
        }
        viewOnClickListenerC1040410d4W.s = authorUid;
        VideoCommentPageParam videoCommentPageParamLJ2 = c1041590d6QLIZLLL.LJ();
        if (videoCommentPageParamLJ2 != null) {
            groupId = videoCommentPageParamLJ2.getGroupId();
        } else {
            groupId = null;
        }
        viewOnClickListenerC1040410d4W.r = groupId;
        VideoCommentPageParam videoCommentPageParamLLLZIL = c1041590d6QLIZLLL.LIZ.LLLZIL();
        if (videoCommentPageParamLLLZIL != null) {
            eventType = videoCommentPageParamLLLZIL.getEventType();
        }
        viewOnClickListenerC1040410d4W.p = eventType;
        VideoCommentPageParam videoCommentPageParamLJ3 = c1041590d6QLIZLLL.LJ();
        if (videoCommentPageParamLJ3 != null) {
            videoCommentPageParamLJ3.getPageType();
        }
        viewOnClickListenerC1040410d4W.q = c1041590d6QLIZLLL.LIZJ();
        viewOnClickListenerC1040410d4W.getClass();
        viewOnClickListenerC1040410d4W.T1 = c1041590d6QLIZLLL.LIZ;
        VideoCommentPageParam videoCommentPageParamLJ4 = c1041590d6QLIZLLL.LJ();
        if (videoCommentPageParamLJ4 != null) {
            videoCommentPageParamLJ4.isSlidesDetail();
        }
        return viewOnClickListenerC1040410d4W;
    }
}

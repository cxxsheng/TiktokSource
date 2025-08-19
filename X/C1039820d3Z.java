package X;

import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.BuryComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentListUISpaceOptReplyLeftAreaExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.popview.OnCommentListShowTrigger;
import com.ss.android.ugc.aweme.comment.settings.CommentAdjustHighlightBackgroundAreaSettings;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d3Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039820d3Z extends AbstractC1037950d0Y {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final boolean LJII;
    public View LJIIIIZZ;
    public LongPressLayout LJIIIZ;
    public long LJIIJ;

    public C1039820d3Z() {
        this(false);
    }

    public final BuryView2 LJJ() {
        BuryComponent buryComponent = (BuryComponent) LJIIIIZZ(BuryComponent.class);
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

    public C1039820d3Z(boolean z) {
        this.LJII = z;
    }

    public final boolean LJJI(int i) {
        CommentItemViewState commentItemViewState;
        Comment comment;
        C644350P9a c644350P9a;
        C1037960d0Z c1037960d0Z;
        CommentItemViewState commentItemViewState2;
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
        if (foldableViewComponent != null && foldableViewComponent.LJJIFFI() && (c1037960d0Z = (C1037960d0Z) this.LIZLLL) != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null && commentItemViewState2.LJIJJ()) {
            return false;
        }
        C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z2 == null || (commentItemViewState = c1037960d0Z2.LIZ) == null || (comment = commentItemViewState.getComment()) == null) {
            return true;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ != null) {
            c644350P9a = vHSharedDataComponentLIZIZ.LJIIIIZZ;
        } else {
            c644350P9a = null;
        }
        C1039670d3K.LJIIIZ(c644350P9a, comment, i);
        return true;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        CmtModel cmtModel;
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        View view;
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        View view2;
        View view3;
        Comment comment;
        Comment comment2;
        Comment comment3;
        View view4;
        View view5;
        ViewTreeObserver viewTreeObserver;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C847350X5u.LIZ(state.LIZIZ, this.LJIIIIZZ);
        if (C1059010dYW.LIZIZ != null && (view5 = this.LJIIIIZZ) != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0dIW
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                    C1059030dYY c1059030dYYLJ = C1059010dYW.LJ(false);
                    if (c1059030dYYLJ != null && c1059030dYYLJ.LJIIJ > 0) {
                        c1059030dYYLJ.LJIILJJIL = "none_block";
                        HandlerC1059040dYZ handlerC1059040dYZ2 = C1059010dYW.LIZ;
                        QmiHandler.removeMessages2(handlerC1059040dYZ2, 4);
                        Message message = new Message();
                        message.what = 4;
                        Bundle bundle = new Bundle();
                        bundle.putLong("key_finish_ts", System.currentTimeMillis());
                        message.setData(bundle);
                        handlerC1059040dYZ2.sendMessageDelayed(message, 300L);
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CommentHolderRootComponent$observeViewDrawListener$1_onDraw");
                    final C1039820d3Z c1039820d3Z = this.a;
                    transmitHandler.post(new Runnable() { // from class: X.0dIX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewTreeObserver viewTreeObserver2;
                            View view6;
                            ViewTreeObserver viewTreeObserver3;
                            View view7 = c1039820d3Z.LJIIIIZZ;
                            if (view7 != null && (viewTreeObserver2 = view7.getViewTreeObserver()) != null && viewTreeObserver2.isAlive() && (view6 = c1039820d3Z.LJIIIIZZ) != null && (viewTreeObserver3 = view6.getViewTreeObserver()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver3, this);
                            }
                        }
                    });
                }
            });
        }
        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
        if (C1039470d30.LIZJ(LJIIJJI()) && (view4 = this.LJIIIIZZ) != null) {
            TimonTransmit.android_view_View_postDelayed(view4, new Runnable() { // from class: X.0dUn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1043750d9u c1043750d9u;
                    C1039820d3Z c1039820d3Z = this.a;
                    c1039820d3Z.getClass();
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(c1039820d3Z);
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        C1043750d9u c1043750d9u2 = vHSharedDataComponentLIZIZ2.LJIIJ;
                        if (c1043750d9u2 == null || !c1043750d9u2.E) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("anchor_position", c1039820d3Z.LJIIJJI().getAdapterPosition());
                            Context contextLJIIIZ = c1039820d3Z.LJIIIZ();
                            Intrinsics.checkNotNull(contextLJIIIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            PopViewManager.LJIIIIZZ((ComponentActivity) contextLJIIIZ, new String[]{"BuryGuideRegistry"}, new ALambdaS855S0100000_24(bundle, 212));
                            C112K c112k = C112J.LIZJ;
                            Context contextLJIIIZ2 = c1039820d3Z.LJIIIZ();
                            Context contextLJIIIZ3 = c1039820d3Z.LJIIIZ();
                            Intrinsics.checkNotNull(contextLJIIIZ3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            PopViewManager.LJIIJJI(C112K.LIZ(c112k, contextLJIIIZ2, (ComponentActivity) contextLJIIIZ3), OnCommentListShowTrigger.LIZ);
                            VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(c1039820d3Z);
                            if (vHSharedDataComponentLIZIZ3 != null && (c1043750d9u = vHSharedDataComponentLIZIZ3.LJIIJ) != null) {
                                c1043750d9u.E = true;
                            }
                        }
                    }
                }
            }, 200L);
        }
        if (C1039470d30.LIZIZ(LJIIJJI())) {
            CommentItemViewState commentItemViewState = state.LIZ;
            if (commentItemViewState != null && (comment3 = commentItemViewState.getComment()) != null && comment3.getCommentType() == 228) {
                View view6 = this.LJIIIIZZ;
                if (view6 != null) {
                    view6.setPadding(Constants.LJIIJ, Constants.LJIILIIL, 0, 0);
                }
            } else {
                CommentItemViewState commentItemViewState2 = state.LIZ;
                if (commentItemViewState2 != null && (comment2 = commentItemViewState2.getComment()) != null && comment2.getCommentType() == 224) {
                    View view7 = this.LJIIIIZZ;
                    if (view7 != null) {
                        view7.setPadding(Constants.LJIIJ, Constants.LJIIIZ, 0, 0);
                    }
                } else {
                    CommentItemViewState commentItemViewState3 = state.LIZ;
                    if ((commentItemViewState3 == null || (comment = commentItemViewState3.getComment()) == null || comment.getCommentType() != 305) && (view3 = this.LJIIIIZZ) != null) {
                        int i5 = Constants.LJIIJ;
                        int i6 = Constants.LJIIIZ;
                        view3.setPadding(i5, i6, 0, i6);
                    }
                }
            }
        } else if (C1039470d30.LIZ(LJIIJJI()) && (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) != null && (cmtModel = vHSharedDataComponentLIZIZ.LJIIL) != null && (c1046170dDo = cmtModel.a) != null && (mutableLiveData = c1046170dDo.LIZIZ) != null && (value = mutableLiveData.getValue()) != null) {
            if (value.intValue() == 1) {
                View view8 = this.LJIIIIZZ;
                if (view8 != null) {
                    view8.setPadding(Constants.LJIILL, 0, 0, 0);
                }
            } else {
                View view9 = this.LJIIIIZZ;
                if (view9 != null) {
                    view9.setPadding(0, 0, 0, 0);
                }
            }
        }
        if (C1039470d30.LJFF(LJIIJJI()) && (view2 = this.LJIIIIZZ) != null) {
            view2.setBackgroundResource(R.drawable.__res_0x7f0807e8);
        }
        if (((Boolean) CommentAdjustHighlightBackgroundAreaSettings.LIZ.getValue()).booleanValue() && (view = this.LJIIIIZZ) != null) {
            int paddingLeft = view.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i = marginLayoutParams4.leftMargin;
            } else {
                i = 0;
            }
            view.setPadding(paddingLeft + i, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                i2 = marginLayoutParams3.topMargin;
            } else {
                i2 = 0;
            }
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                i3 = marginLayoutParams2.rightMargin;
            } else {
                i3 = 0;
            }
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                i4 = marginLayoutParams.bottomMargin;
            } else {
                i4 = 0;
            }
            UIUtils.updateLayoutMargin(view, 0, i2, i3, i4);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k46);
        if (this.LJII && ((Boolean) CommentListUISpaceOptReplyLeftAreaExperiment.LIZ.getValue()).booleanValue()) {
            View view = this.LJIIIIZZ;
            ViewGroup.LayoutParams layoutParams = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.setMarginStart(0);
            }
        }
        LongPressLayout longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p23);
        this.LJIIIZ = longPressLayout;
        if (longPressLayout != null) {
            longPressLayout.setVisibility(0);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {android.R.attr.state_pressed};
        Context contextLJIIIZ = LJIIIZ();
        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
        if (commentColorModeLIZ == null) {
            commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
        }
        stateListDrawable.addState(iArr, new ColorDrawable(CommentColorUtil.LIZ(contextLJIIIZ, R.color.__res_0x7f06050f, commentColorModeLIZ)));
        stateListDrawable.addState(new int[0], new ColorDrawable(0));
        LongPressLayout longPressLayout2 = this.LJIIIZ;
        if (longPressLayout2 != null) {
            longPressLayout2.setBackground(stateListDrawable);
        }
        LongPressLayout longPressLayout3 = this.LJIIIZ;
        if (longPressLayout3 != null) {
            longPressLayout3.setTimeInterval(LivePhotoEditExperiments.DEFAULT);
            longPressLayout3.setListener(new InterfaceC1312030k8c() { // from class: X.0d3a
                @Override // X.InterfaceC1312030k8c
                public final void LIZ(float f, float f2) {
                    this.LIZ.LJJI(0);
                }
            });
            longPressLayout3.setTapListener(new ATListenerS630S0100000_24(this, 8));
        }
        LongPressLayout longPressLayout4 = this.LJIIIZ;
        if (longPressLayout4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(longPressLayout4, new ViewOnTouchListenerC1039860d3d(this));
        }
    }
}

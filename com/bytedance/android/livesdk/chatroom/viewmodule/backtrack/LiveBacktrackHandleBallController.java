package com.bytedance.android.livesdk.chatroom.viewmodule.backtrack;

import X.C05F3;
import X.C1610470rty;
import X.C1621630sBy;
import X.C1769906pi;
import X.C1963207fn;
import X.C1963307fo;
import X.InterfaceC1962807fj;
import X.RunnableC1963407fp;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragContainer;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragParentView;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.widget.ReverseHorizontalLinearLayout;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveBacktrackHandleBallController {
    public final InterfaceC1962807fj LIZ;
    public final RecordDragParentView LIZIZ;
    public final RecordDragContainer LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final ReverseHorizontalLinearLayout LJFF;
    public final View LJI;
    public final LiveCircleProgressView LJII;
    public final TextView LJIIIIZZ;
    public final TextView LJIIIZ;
    public final C1963207fn LJIIJ;
    public final RunnableC1963407fp LJIIJJI;
    public Disposable LJIIL;
    public final ManyAnimator.Controller LJIILIIL;

    public final void LIZ() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        this.LIZJ.setEnableDrag(true);
        Disposable disposable = this.LJIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIL = null;
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 557);
        ManyAnimator.Companion.getClass();
        C1963307fo.LIZIZ(aLambdaS887S0100000_3, C1610470rty.LIZ()).LIZJ();
    }

    public final void LIZIZ() {
        LIZLLL(0);
        RecordDragParentView recordDragParentView = this.LIZIZ;
        View view = recordDragParentView.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(recordDragParentView, view);
        }
        recordDragParentView.a = null;
        UtilityKotlinExtentionsKt.LJIJI(this.LIZIZ);
        this.LJFF.setReverse(false);
        this.LJ = 0;
        Disposable disposable = this.LJIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIL = null;
    }

    public final void LIZLLL(int i) {
        this.LJII.setProgress(i);
        TextView textView = this.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        textView.setText(StringBuilderCache.release(sb));
    }

    public final void LIZJ(boolean z) {
        LIZIZ();
        this.LIZJ.setDragParentView(this.LIZIZ);
        if (this.LIZ.isPortrait()) {
            this.LIZIZ.LIZ(this.LIZJ);
        } else {
            RecordDragParentView recordDragParentView = this.LIZIZ;
            RecordDragContainer dragView = this.LIZJ;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 81;
            recordDragParentView.getClass();
            Intrinsics.checkNotNullParameter(dragView, "dragView");
            recordDragParentView.addView(dragView, layoutParams);
            recordDragParentView.a = dragView;
        }
        if (z) {
            LIZ();
        } else if (this.LIZLLL) {
            this.LIZLLL = false;
            this.LIZJ.setEnableDrag(false);
            C1963207fn c1963207fn = this.LJIIJ;
            c1963207fn.setAlpha(178);
            c1963207fn.LIZ(UtilityKotlinExtentionsKt.LJIIJ(146));
            this.LJIIIZ.setAlpha(1.0f);
            UtilityKotlinExtentionsKt.LJIL(this.LJIIIZ);
            UIUtils.setLayoutParams(this.LJFF, UtilityKotlinExtentionsKt.LJIIJ(146), UtilityKotlinExtentionsKt.LJIIJ(40));
            if (this.LJ == 1) {
                this.LIZJ.setX((this.LIZIZ.getWidth() - this.LIZIZ.getAreaMarginRight()) - UtilityKotlinExtentionsKt.LJIIJ(146));
            }
            Disposable disposable = this.LJIIL;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJIIL = null;
            this.LJIIL = AndroidSchedulers.mainThread().scheduleDirect(this.LJIIJJI, 2000L, TimeUnit.MILLISECONDS);
        }
        UtilityKotlinExtentionsKt.LJIL(this.LIZIZ);
        C1963307fo.LIZ(this.LJIILIIL);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.07fp] */
    public LiveBacktrackHandleBallController(InterfaceC1962807fj bridge, RecordDragParentView dragParentView, RecordDragContainer handleBall) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(dragParentView, "dragParentView");
        Intrinsics.checkNotNullParameter(handleBall, "handleBall");
        this.LIZ = bridge;
        this.LIZIZ = dragParentView;
        this.LIZJ = handleBall;
        this.LIZLLL = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.khj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ReverseHorizontalLinearLayout reverseHorizontalLinearLayout = (ReverseHorizontalLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = reverseHorizontalLinearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.q3_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.progress_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        LiveCircleProgressView liveCircleProgressView = (LiveCircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJII = liveCircleProgressView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.vov);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.xh6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIIZ = textView;
        C1963207fn c1963207fn = new C1963207fn();
        c1963207fn.setAlpha(178);
        c1963207fn.LIZ(UtilityKotlinExtentionsKt.LJIIJ(146));
        this.LJIIJ = c1963207fn;
        this.LJIIJJI = new Runnable() { // from class: X.07fp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 559);
        ManyAnimator.Companion.getClass();
        this.LJIILIIL = C1963307fo.LIZIZ(aLambdaS887S0100000_3, C1610470rty.LIZ());
        reverseHorizontalLinearLayout.setReverse(false);
        reverseHorizontalLinearLayout.setBackground(c1963207fn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 550)));
        handleBall.setOnMoveToSideListener(new ALambdaS887S0100000_3(this, 551));
        dragParentView.setOnOtherAreaTouchListener(new ALambdaS834S0100000_3(this, 261));
        if (!bridge.isPortrait()) {
            handleBall.setEnableDrag(false);
        }
        liveCircleProgressView.setProgressColor(-1);
        liveCircleProgressView.setBgCircleColor(C1621630sBy.LJ(R.color.__res_0x7f0623ac));
        liveCircleProgressView.setCircleWidth(UtilityKotlinExtentionsKt.LJIIJ(3));
        liveCircleProgressView.setBgCircleWidth(UtilityKotlinExtentionsKt.LJIIJ(3));
        if (bridge.isAnchor()) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1190d6));
        } else {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1190d7, C1769906pi.LIZ.getValue()));
        }
    }
}

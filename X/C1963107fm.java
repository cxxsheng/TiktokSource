package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragContainer;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragParentView;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.widget.ReverseHorizontalLinearLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS16S0100001_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1963107fm {
    public final InterfaceC1962707fi LIZ;
    public final RecordDragParentView LIZIZ;
    public final RecordDragContainer LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final ReverseHorizontalLinearLayout LJFF;
    public final View LJI;
    public final View LJII;
    public final TextView LJIIIIZZ;
    public final ImageView LJIIIZ;
    public final ImageView LJIIJ;
    public final ImageView LJIIJJI;
    public final C1963207fn LJIIL;
    public final ManyAnimator.Controller LJIILIIL;
    public final ManyAnimator.Controller LJIILJJIL;

    public final void LIZIZ() {
        LIZ();
        RecordDragParentView recordDragParentView = this.LIZIZ;
        View view = recordDragParentView.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(recordDragParentView, view);
        }
        recordDragParentView.a = null;
        UtilityKotlinExtentionsKt.LJIJI(this.LIZIZ);
        this.LJFF.setReverse(false);
        this.LJ = 0;
    }

    public final void LIZ() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        this.LIZJ.setEnableDrag(true);
        int i = this.LJ;
        if (i != 0) {
            if (i == 1) {
                ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 583);
                ManyAnimator.Companion.getClass();
                C1963307fo.LIZIZ(aLambdaS887S0100000_3, C1610470rty.LIZ()).LIZJ();
                return;
            }
            return;
        }
        ALambdaS887S0100000_3 aLambdaS887S0100000_32 = new ALambdaS887S0100000_3(this, 571);
        ManyAnimator.Companion.getClass();
        C1963307fo.LIZIZ(aLambdaS887S0100000_32, C1610470rty.LIZ()).LIZJ();
    }

    public final void LIZLLL() {
        if (this.LIZLLL) {
            this.LIZLLL = false;
            this.LIZJ.setEnableDrag(false);
            UtilityKotlinExtentionsKt.LJIJI(this.LJIIJJI);
            LIZJ(((ViewOnClickListenerC1960807fP) this.LIZ).u);
            this.LJIILJJIL.LIZ();
            this.LJIIIZ.setAlpha(0.0f);
            this.LJIIJ.setAlpha(0.0f);
            UtilityKotlinExtentionsKt.LJIL(this.LJIIIZ);
            UtilityKotlinExtentionsKt.LJIL(this.LJIIJ);
            int i = this.LJ;
            if (i != 0) {
                if (i == 1) {
                    ALambdaS16S0100001_3 aLambdaS16S0100001_3 = new ALambdaS16S0100001_3(this, this.LJIIJJI.getAlpha(), 5);
                    ManyAnimator.Companion.getClass();
                    C1963307fo.LIZIZ(aLambdaS16S0100001_3, C1610470rty.LIZ()).LIZJ();
                    return;
                }
                return;
            }
            ALambdaS16S0100001_3 aLambdaS16S0100001_32 = new ALambdaS16S0100001_3(this, this.LJIIJJI.getAlpha(), 2);
            ManyAnimator.Companion.getClass();
            C1963307fo.LIZIZ(aLambdaS16S0100001_32, C1610470rty.LIZ()).LIZJ();
            return;
        }
        LIZ();
    }

    public final void LIZJ(boolean z) {
        if (z) {
            this.LJIIIZ.setImageResource(R.drawable.__res_0x7f086b29);
        } else {
            this.LJIIIZ.setImageResource(R.drawable.__res_0x7f086b28);
        }
    }

    public C1963107fm(ViewOnClickListenerC1960807fP bridge, RecordDragParentView dragParentView, RecordDragContainer handleBall) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(dragParentView, "dragParentView");
        Intrinsics.checkNotNullParameter(handleBall, "handleBall");
        this.LIZ = bridge;
        this.LIZIZ = dragParentView;
        this.LIZJ = handleBall;
        this.LIZLLL = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.vn9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ReverseHorizontalLinearLayout reverseHorizontalLinearLayout = (ReverseHorizontalLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = reverseHorizontalLinearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.vnu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.bmj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id._24n_res_0x7f0abcdf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.mq1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIIZ = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.nfd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIJ = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(handleBall, R.id.nfc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIJJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        C1963207fn c1963207fn = new C1963207fn();
        c1963207fn.setAlpha(128);
        c1963207fn.LIZ(UtilityKotlinExtentionsKt.LJIIJ(40));
        this.LJIIL = c1963207fn;
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 594);
        ManyAnimator.Companion.getClass();
        this.LJIILIIL = C1963307fo.LIZIZ(aLambdaS887S0100000_3, C1610470rty.LIZ());
        ALambdaS887S0100000_3 aLambdaS887S0100000_32 = new ALambdaS887S0100000_3(this, 590);
        ManyAnimator.Companion.getClass();
        C1963307fo.LIZIZ(aLambdaS887S0100000_32, C1610470rty.LIZ());
        ALambdaS887S0100000_3 aLambdaS887S0100000_33 = new ALambdaS887S0100000_3(this, 592);
        ManyAnimator.Companion.getClass();
        this.LJIILJJIL = C1963307fo.LIZIZ(aLambdaS887S0100000_33, C1610470rty.LIZ());
        reverseHorizontalLinearLayout.setReverse(false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(c1963207fn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 561)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 562)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 563)));
        handleBall.setOnMoveToSideListener(new ALambdaS887S0100000_3(this, 564));
        dragParentView.setOnOtherAreaTouchListener(new ALambdaS834S0100000_3(this, 263));
        if (!bridge.isScreenPortrait()) {
            handleBall.setEnableDrag(false);
        }
    }
}

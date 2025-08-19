package X;

import Y.ACListenerS57S0100000_20;
import android.animation.AnimatorSet;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.skylight.container.SkylightEntranceHelper$handler$2;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XW4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XW4 {
    public final ViewGroup LIZ;
    public final Function0<Unit> LIZIZ;
    public final Lazy LIZJ;
    public final ViewGroup LIZLLL;
    public final TextView LJ;
    public final ViewGroup LJFF;
    public final ViewGroup LJI;
    public final C0WTD LJII;
    public Boolean LJIIIIZZ;
    public final AnimatorSet LJIIIZ;

    public final void LIZ() {
        if (this.LIZLLL.getVisibility() == 0) {
            this.LIZLLL.setVisibility(8);
            LIZIZ();
        }
    }

    public final void LIZIZ() {
        if (this.LJFF.getVisibility() != 0) {
            this.LJFF.setVisibility(0);
            C0WTD c0wtd = this.LJII;
            if (c0wtd != null) {
                c0wtd.LIZ.setVisibility(8);
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
        }
    }

    public C0XW4(ViewGroup rootView, ALambdaS871S0100000_40 entranceClickListener, C202386140v c202386140v) {
        int iDp2px;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(entranceClickListener, "entranceClickListener");
        this.LIZ = rootView;
        this.LIZIZ = entranceClickListener;
        this.LIZJ = LazyKt__LazyJVMKt.lazy((SkylightEntranceHelper$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.skylight.container.SkylightEntranceHelper$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SkylightEntranceHelper$handler$2_invoke");
                return transmitHandler;
            }
        });
        int paddingLeft = rootView.getPaddingLeft();
        int paddingTop = rootView.getPaddingTop();
        if (AnonymousClass1415.LIZ()) {
            iDp2px = UnitUtils.dp2px(-10.0d);
        } else {
            iDp2px = 0;
        }
        rootView.setPadding(paddingLeft, paddingTop + UnitUtils.dp2px(58.0d) + ScreenUtils.getStatusBarHeight() + iDp2px, rootView.getPaddingRight(), rootView.getPaddingBottom());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.psk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pfu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.psm);
        this.LJI = viewGroup2;
        if (viewGroup2 != null) {
            this.LJII = new C0WTD(viewGroup2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS57S0100000_20(this, 108));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2_b_res_0x7f0abe3f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIZ = new AnimatorSet();
    }
}

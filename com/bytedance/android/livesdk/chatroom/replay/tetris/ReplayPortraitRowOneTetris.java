package com.bytedance.android.livesdk.chatroom.replay.tetris;

import X.AbstractC1711206gF;
import X.C06IF;
import X.C06NI;
import X.C06NL;
import X.C06NN;
import X.C06YM;
import X.C06YQ;
import X.C1699506eM;
import X.InterfaceC1669606Yx;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.livesdk.chatroom.replay.widget.ReplayTopTitleBarWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPortraitRowOneTetris extends LiveTetris {
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(146));
    public ViewGroup p;
    public ViewGroup q;
    public ViewGroup r;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        C06YM c06ymProvideVSPlayerViewControlService = ((InterfaceC1669606Yx) this.o.getValue()).provideVSPlayerViewControlService(((C06IF) LJJIJIIJI()).LIZLLL);
        if (c06ymProvideVSPlayerViewControlService != null) {
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PortraitRowOne);
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C06NI.class);
        View view = LJJIJIIJIL();
        abstractC1711206gFLIZ.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (abstractC1711206gFLIZ.LJIIL()) {
            C06YQ c06yq = new C06YQ(0.0f, view, null, PlayerViewControl.KEY.PortraitRowOne, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.ALPHA, false, false, false);
            C06YM c06ymProvideVSPlayerViewControlService = ((InterfaceC1669606Yx) this.o.getValue()).provideVSPlayerViewControlService(((C06IF) LJJIJIIJI()).LIZLLL);
            if (c06ymProvideVSPlayerViewControlService != null) {
                c06ymProvideVSPlayerViewControlService.LIZIZ(c06yq);
            }
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoContainer");
            viewGroup = null;
        }
        LJJIL(viewGroup, ReplayTopTitleBarWidget.class, false, false, null);
        ViewGroup viewGroup2 = this.q;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeContainer");
            viewGroup2 = null;
        }
        LJJIL(viewGroup2, C06NN.class, false, false, null);
        ViewGroup viewGroup3 = this.r;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchCountContainer");
            viewGroup3 = null;
        }
        LJJIL(viewGroup3, C06NL.class, false, false, null);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d40f2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._1de_res_0x7f0ab24a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._1dd_res_0x7f0ab249);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.q = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._1df_res_0x7f0ab24b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        return viewLIZJ;
    }
}

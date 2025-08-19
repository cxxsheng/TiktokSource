package com.bytedance.android.format.live.rips.forground.videomask;

import X.C0UU1;
import X.C1164504aG;
import X.C2277291Dy8;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS133S0110000_20;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveVideoMaskUI extends RipsUI<FormatLiveVideoMaskLogic, C0UU1> {
    public static final C2277291Dy8 Companion = new Object() { // from class: X.1Dy8
    };
    public View vMask;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b90;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UU1 initialState() {
        return new C0UU1(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLiveVideoMaskLogic provideLogic() {
        return new FormatLiveVideoMaskLogic(getInjectionAware());
    }

    public final void startAnimation(boolean z) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS133S0110000_20(z, this, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveVideoMaskUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.vMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._3_t_res_0x7f0ac451);
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1164504aG(new ALambdaS933S0100000_49(this, 31)));
    }
}

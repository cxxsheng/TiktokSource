package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player;

import X.C1708080uRP;
import X.C1878740ysf;
import X.C969780bEb;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveConvContentPlayerUI extends NestedRipsUI<FormatLiveConvContentPlayerLogic, C1708080uRP> {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b82;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS880S0100000_49(this, 50));
    }

    public final void bindNormalUI() {
        FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI = new FormatLiveVideoContentPlayerUI(getRipsContext());
        linkToParent(formatLiveVideoContentPlayerUI);
        getRipsContext().bindInternal(formatLiveVideoContentPlayerUI, R.id._4hg_res_0x7f0ac5d7, FormatLiveVideoContentPlayerUI.class, FormatLiveVideoContentPlayerLogic.class, C1878740ysf.class);
        FormatLiveComponentContentPlayerUI formatLiveComponentContentPlayerUI = new FormatLiveComponentContentPlayerUI(getRipsContext());
        linkToParent(formatLiveComponentContentPlayerUI);
        getRipsContext().bindInternal(formatLiveComponentContentPlayerUI, R.id.evz, FormatLiveComponentContentPlayerUI.class, FormatLiveComponentContentPlayerLogic.class, C969780bEb.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveConvContentPlayerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}

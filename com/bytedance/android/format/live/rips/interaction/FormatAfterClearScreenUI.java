package com.bytedance.android.format.live.rips.interaction;

import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.format.live.rips.interaction.aftercleanscreen.FormatExitClearScreenUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatAfterClearScreenUI extends NestedRipsUI<FormatAfterClearScreenLogic, C1708080uRP> {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d122a;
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
        attach(new ALambdaS865S0100000_34(this, 2));
    }

    public final void bindNormaUI() {
        FormatExitClearScreenUI formatExitClearScreenUI = new FormatExitClearScreenUI(getRipsContext());
        linkToParent(formatExitClearScreenUI);
        getRipsContext().bindInternal(formatExitClearScreenUI, R.id.iy1, FormatExitClearScreenUI.class, NothingLogic.class, C1708080uRP.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatAfterClearScreenUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}

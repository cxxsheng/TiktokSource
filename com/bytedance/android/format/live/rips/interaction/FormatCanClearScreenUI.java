package com.bytedance.android.format.live.rips.interaction;

import X.C0UU9;
import X.C0UUB;
import X.C1708080uRP;
import X.C20548915Me;
import X.C2277401DyJ;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.actionbar.FormatLiveActionBarLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.actionbar.FormatLiveActionBarUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatLiveInputLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatLiveInputUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatCanClearScreenUI extends NestedRipsUI<FormatClearScreenLogic, C1708080uRP> {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d122e;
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
        attach(new ALambdaS880S0100000_49(this, 41));
    }

    public final void bindNormalUI() {
        FormatLiveMessageUI formatLiveMessageUI = new FormatLiveMessageUI(getRipsContext());
        linkToParent(formatLiveMessageUI);
        getRipsContext().bindInternal(formatLiveMessageUI, R.id.i17, FormatLiveMessageUI.class, FormatLiveMessageLogic.class, C20548915Me.class);
        FormatLivePromotionCardUI formatLivePromotionCardUI = new FormatLivePromotionCardUI(getRipsContext());
        linkToParent(formatLivePromotionCardUI);
        getRipsContext().bindInternal(formatLivePromotionCardUI, R.id.i4__res_0x7f0a3e6e, FormatLivePromotionCardUI.class, FormatLivePromotionCardLogic.class, C2277401DyJ.class);
        FormatLiveInputUI formatLiveInputUI = new FormatLiveInputUI(getRipsContext());
        linkToParent(formatLiveInputUI);
        getRipsContext().bindInternal(formatLiveInputUI, R.id.j43, FormatLiveInputUI.class, FormatLiveInputLogic.class, C0UU9.class);
        FormatLiveActionBarUI formatLiveActionBarUI = new FormatLiveActionBarUI(getRipsContext());
        linkToParent(formatLiveActionBarUI);
        getRipsContext().bindInternal(formatLiveActionBarUI, R.id.it3, FormatLiveActionBarUI.class, FormatLiveActionBarLogic.class, C0UUB.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatCanClearScreenUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}

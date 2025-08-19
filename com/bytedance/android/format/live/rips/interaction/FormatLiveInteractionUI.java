package com.bytedance.android.format.live.rips.interaction;

import X.C1708080uRP;
import X.C2277181Dxx;
import X.C777160UTv;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveBackUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveBgmSwitchUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveBottomNoticeUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveErrorPageUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveLoadingUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveMiniPlayUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveOnlineNumUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveScriptEntryUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.title.FormatLiveTitleLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.title.FormatLiveTitleUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.titleattached.FormatLiveTitleAttachedLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.titleattached.FormatLiveTitleAttachedUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveInteractionUI extends NestedRipsUI<FormatLiveInteractionLogic, C1708080uRP> {
    public ConstraintLayout mClearScreenLayout;
    public ConstraintLayout mExitClearScreenBtn;
    public FormatLiveInteractGestureDetectView mParentView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1244;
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
        attach(new ALambdaS880S0100000_49(this, 42));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        FormatLiveInteractGestureDetectView formatLiveInteractGestureDetectView = this.mParentView;
        if (formatLiveInteractGestureDetectView != null) {
            EventBusWrapper.unregister(formatLiveInteractGestureDetectView);
        }
    }

    public final void bindNormalUI() {
        FormatCanClearScreenUI formatCanClearScreenUI = new FormatCanClearScreenUI(getRipsContext());
        linkToParent(formatCanClearScreenUI);
        getRipsContext().bindInternal(formatCanClearScreenUI, R.id.iwt, FormatCanClearScreenUI.class, FormatClearScreenLogic.class, C1708080uRP.class);
        FormatLiveLoadingUI formatLiveLoadingUI = new FormatLiveLoadingUI(getRipsContext());
        linkToParent(formatLiveLoadingUI);
        getRipsContext().bindInternal(formatLiveLoadingUI, R.id.geg, FormatLiveLoadingUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveErrorPageUI formatLiveErrorPageUI = new FormatLiveErrorPageUI(getRipsContext());
        linkToParent(formatLiveErrorPageUI);
        getRipsContext().bindInternal(formatLiveErrorPageUI, R.id.iyx, FormatLiveErrorPageUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveTitleUI formatLiveTitleUI = new FormatLiveTitleUI(getRipsContext());
        linkToParent(formatLiveTitleUI);
        getRipsContext().bindInternal(formatLiveTitleUI, R.id.i8h, FormatLiveTitleUI.class, FormatLiveTitleLogic.class, C777160UTv.class);
        FormatLiveBackUI formatLiveBackUI = new FormatLiveBackUI(getRipsContext());
        linkToParent(formatLiveBackUI);
        getRipsContext().bindInternal(formatLiveBackUI, R.id.iu9, FormatLiveBackUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveScriptEntryUI formatLiveScriptEntryUI = new FormatLiveScriptEntryUI(getRipsContext());
        linkToParent(formatLiveScriptEntryUI);
        getRipsContext().bindInternal(formatLiveScriptEntryUI, R.id.i6b, FormatLiveScriptEntryUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveBottomNoticeUI formatLiveBottomNoticeUI = new FormatLiveBottomNoticeUI(getRipsContext());
        linkToParent(formatLiveBottomNoticeUI);
        getRipsContext().bindInternal(formatLiveBottomNoticeUI, R.id.ivr, FormatLiveBottomNoticeUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveOnlineNumUI formatLiveOnlineNumUI = new FormatLiveOnlineNumUI(getRipsContext());
        linkToParent(formatLiveOnlineNumUI);
        getRipsContext().bindInternal(formatLiveOnlineNumUI, R.id.i3m, FormatLiveOnlineNumUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveTitleAttachedUI formatLiveTitleAttachedUI = new FormatLiveTitleAttachedUI(getRipsContext());
        linkToParent(formatLiveTitleAttachedUI);
        getRipsContext().bindInternal(formatLiveTitleAttachedUI, R.id.i8c, FormatLiveTitleAttachedUI.class, FormatLiveTitleAttachedLogic.class, C2277181Dxx.class);
        FormatLiveMiniPlayUI formatLiveMiniPlayUI = new FormatLiveMiniPlayUI(getRipsContext());
        linkToParent(formatLiveMiniPlayUI);
        getRipsContext().bindInternal(formatLiveMiniPlayUI, R.id.i1_, FormatLiveMiniPlayUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveBgmSwitchUI formatLiveBgmSwitchUI = new FormatLiveBgmSwitchUI(getRipsContext());
        linkToParent(formatLiveBgmSwitchUI);
        getRipsContext().bindInternal(formatLiveBgmSwitchUI, R.id.ivf, FormatLiveBgmSwitchUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveAudioUI formatLiveAudioUI = new FormatLiveAudioUI(getRipsContext());
        linkToParent(formatLiveAudioUI);
        getRipsContext().bindInternal(formatLiveAudioUI, R.id.iu0, FormatLiveAudioUI.class, FormatLiveAudioLogic.class, C1708080uRP.class);
        FormatAfterClearScreenUI formatAfterClearScreenUI = new FormatAfterClearScreenUI(getRipsContext());
        linkToParent(formatAfterClearScreenUI);
        getRipsContext().bindInternal(formatAfterClearScreenUI, R.id.it__res_0x7f0a3cb5, FormatAfterClearScreenUI.class, FormatAfterClearScreenLogic.class, C1708080uRP.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveInteractionUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.mParentView = (FormatLiveInteractGestureDetectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.cp8);
        return viewOnCreateView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.mClearScreenLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.dnq);
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.dmv);
        this.mExitClearScreenBtn = constraintLayout;
        FormatLiveInteractGestureDetectView formatLiveInteractGestureDetectView = this.mParentView;
        if (formatLiveInteractGestureDetectView != null) {
            formatLiveInteractGestureDetectView.a = this.mClearScreenLayout;
            formatLiveInteractGestureDetectView.b = constraintLayout;
            EventBusWrapper.register(formatLiveInteractGestureDetectView);
        }
    }
}

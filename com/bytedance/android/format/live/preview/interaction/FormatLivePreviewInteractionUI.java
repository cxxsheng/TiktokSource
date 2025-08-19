package com.bytedance.android.format.live.preview.interaction;

import X.C0UU9;
import X.C1708080uRP;
import X.C20540215Iv;
import X.C20548915Me;
import X.C2277181Dxx;
import X.C2277491DyS;
import X.C777160UTv;
import X.C969800bEd;
import X.InterfaceC1728110uxi;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatLiveInputLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatLiveInputUI;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageLogic;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicPanelLogic;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicPanelUI;
import com.bytedance.android.format.live.rips.interaction.edit.tools.FormatLiveEditToolsLogic;
import com.bytedance.android.format.live.rips.interaction.edit.tools.FormatLiveEditToolsUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveBottomNoticeUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveErrorPageUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveLoadingUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.title.FormatLiveTitleLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.title.FormatLiveTitleUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.titleattached.FormatLiveTitleAttachedLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.titleattached.FormatLiveTitleAttachedUI;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.formatapi.roomenter.FormatLivePreviewType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLivePreviewInteractionUI extends NestedRipsUI<FormatLivePreviewInteractionLogic, C1708080uRP> {
    public final Bundle arguments;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1242;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Bundle getArguments() {
        return this.arguments;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS880S0100000_49(this, 35));
    }

    private final void bindCustomUI() {
        int i;
        Bundle bundle;
        Bundle bundle2 = this.arguments;
        if (bundle2 != null) {
            i = bundle2.getInt("format_live_preview_type");
        } else {
            i = 0;
        }
        Bundle bundle3 = this.arguments;
        if (bundle3 == null || (bundle = bundle3.getBundle("format_live_extra_param")) == null) {
            bundle = new Bundle();
        }
        int i2 = bundle.getInt("task_type");
        if (i == FormatLivePreviewType.MANUFACTURE_EDIT.getType()) {
            if (i2 == FormatLivePlayInfo.TaskType.TopicInteract.getType()) {
                FormatLiveEditToolsUI formatLiveEditToolsUI = new FormatLiveEditToolsUI(getRipsContext());
                linkToParent(formatLiveEditToolsUI);
                getRipsContext().bindInternal(formatLiveEditToolsUI, R.id.iyp, FormatLiveEditToolsUI.class, FormatLiveEditToolsLogic.class, C969800bEd.class);
            }
            FormatLivePublishUI formatLivePublishUI = new FormatLivePublishUI(getRipsContext());
            linkToParent(formatLivePublishUI);
            getRipsContext().bindInternal(formatLivePublishUI, R.id.i5g, FormatLivePublishUI.class, FormatLivePublishLogic.class, C20540215Iv.class);
            return;
        }
        FormatLiveSettingsUI formatLiveSettingsUI = new FormatLiveSettingsUI(getRipsContext());
        linkToParent(formatLiveSettingsUI);
        getRipsContext().bindInternal(formatLiveSettingsUI, R.id.i6t, FormatLiveSettingsUI.class, NothingLogic.class, C1708080uRP.class);
    }

    public final void bindNormalUI() {
        FormatLiveMusicPanelUI formatLiveMusicPanelUI = new FormatLiveMusicPanelUI(getRipsContext());
        linkToParent(formatLiveMusicPanelUI);
        getRipsContext().bindInternal(formatLiveMusicPanelUI, R.id.i2k, FormatLiveMusicPanelUI.class, FormatLiveMusicPanelLogic.class, C2277491DyS.class);
        FormatLiveTitleUI formatLiveTitleUI = new FormatLiveTitleUI(getRipsContext());
        linkToParent(formatLiveTitleUI);
        getRipsContext().bindInternal(formatLiveTitleUI, R.id.i8h, FormatLiveTitleUI.class, FormatLiveTitleLogic.class, C777160UTv.class);
        FormatLiveLeftBackUI formatLiveLeftBackUI = new FormatLiveLeftBackUI(getRipsContext());
        linkToParent(formatLiveLeftBackUI);
        getRipsContext().bindInternal(formatLiveLeftBackUI, R.id.iu9, FormatLiveLeftBackUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveTitleAttachedUI formatLiveTitleAttachedUI = new FormatLiveTitleAttachedUI(getRipsContext());
        linkToParent(formatLiveTitleAttachedUI);
        getRipsContext().bindInternal(formatLiveTitleAttachedUI, R.id.i8c, FormatLiveTitleAttachedUI.class, FormatLiveTitleAttachedLogic.class, C2277181Dxx.class);
        FormatLiveLoadingUI formatLiveLoadingUI = new FormatLiveLoadingUI(getRipsContext());
        linkToParent(formatLiveLoadingUI);
        getRipsContext().bindInternal(formatLiveLoadingUI, R.id.geg, FormatLiveLoadingUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveErrorPageUI formatLiveErrorPageUI = new FormatLiveErrorPageUI(getRipsContext());
        linkToParent(formatLiveErrorPageUI);
        getRipsContext().bindInternal(formatLiveErrorPageUI, R.id.iyx, FormatLiveErrorPageUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLiveMessageUI formatLiveMessageUI = new FormatLiveMessageUI(getRipsContext());
        linkToParent(formatLiveMessageUI);
        getRipsContext().bindInternal(formatLiveMessageUI, R.id.i17, FormatLiveMessageUI.class, FormatLiveMessageLogic.class, C20548915Me.class);
        FormatLiveInputUI formatLiveInputUI = new FormatLiveInputUI(getRipsContext());
        linkToParent(formatLiveInputUI);
        getRipsContext().bindInternal(formatLiveInputUI, R.id.j43, FormatLiveInputUI.class, FormatLiveInputLogic.class, C0UU9.class);
        FormatLiveAudioUI formatLiveAudioUI = new FormatLiveAudioUI(getRipsContext());
        linkToParent(formatLiveAudioUI);
        getRipsContext().bindInternal(formatLiveAudioUI, R.id.iu0, FormatLiveAudioUI.class, FormatLiveAudioLogic.class, C1708080uRP.class);
        FormatLiveBottomNoticeUI formatLiveBottomNoticeUI = new FormatLiveBottomNoticeUI(getRipsContext());
        linkToParent(formatLiveBottomNoticeUI);
        getRipsContext().bindInternal(formatLiveBottomNoticeUI, R.id.ivr, FormatLiveBottomNoticeUI.class, NothingLogic.class, C1708080uRP.class);
        bindCustomUI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLivePreviewInteractionUI(InterfaceC1728110uxi ripsContext, Bundle bundle) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.arguments = bundle;
    }
}

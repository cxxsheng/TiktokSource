package com.bytedance.android.format.live.preview;

import X.C0UUA;
import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.format.live.preview.interaction.FormatLivePreviewInteractionLogic;
import com.bytedance.android.format.live.preview.interaction.FormatLivePreviewInteractionUI;
import com.bytedance.android.format.live.preview.logic.FormatLivePreviewRootLogic;
import com.bytedance.android.format.live.rips.FormatLiveRoomRootLogic;
import com.bytedance.android.format.live.rips.forground.FormatLiveFullscreenMaskUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.FormatLiveConvContentPlayerLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.FormatLiveConvContentPlayerUI;
import com.bytedance.android.format.live.rips.stream.FormatRtcStreamAudioLogic;
import com.bytedance.android.format.live.rips.stream.FormatRtcStreamAudioUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RootUI;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLivePreviewRoomRootUI extends RootUI<FormatLiveRoomRootLogic> {
    public final Bundle arguments;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1241;
    }

    @Override // com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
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
        attach(new ALambdaS880S0100000_49(this, 33));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLivePreviewRootLogic provideLogic() {
        return new FormatLivePreviewRootLogic(getInjectionAware());
    }

    public final void bindNormalUI() {
        FormatRtcStreamAudioUI formatRtcStreamAudioUI = new FormatRtcStreamAudioUI(getRipsContext());
        linkToParent(formatRtcStreamAudioUI);
        getRipsContext().bindInternal(formatRtcStreamAudioUI, R.id.jhd, FormatRtcStreamAudioUI.class, FormatRtcStreamAudioLogic.class, C0UUA.class);
        FormatLiveConvContentPlayerUI formatLiveConvContentPlayerUI = new FormatLiveConvContentPlayerUI(getRipsContext());
        linkToParent(formatLiveConvContentPlayerUI);
        getRipsContext().bindInternal(formatLiveConvContentPlayerUI, R.id.jhe, FormatLiveConvContentPlayerUI.class, FormatLiveConvContentPlayerLogic.class, C1708080uRP.class);
        FormatLiveFullscreenMaskUI formatLiveFullscreenMaskUI = new FormatLiveFullscreenMaskUI(getRipsContext());
        linkToParent(formatLiveFullscreenMaskUI);
        getRipsContext().bindInternal(formatLiveFullscreenMaskUI, R.id.jg__res_0x7f0a40f3, FormatLiveFullscreenMaskUI.class, NothingLogic.class, C1708080uRP.class);
        FormatLivePreviewInteractionUI formatLivePreviewInteractionUI = new FormatLivePreviewInteractionUI(getRipsContext(), this.arguments);
        linkToParent(formatLivePreviewInteractionUI);
        getRipsContext().bindInternal(formatLivePreviewInteractionUI, R.id.jhc, FormatLivePreviewInteractionUI.class, FormatLivePreviewInteractionLogic.class, C1708080uRP.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLivePreviewRoomRootUI(InterfaceC1728110uxi ripsContext, Bundle bundle) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.arguments = bundle;
    }
}

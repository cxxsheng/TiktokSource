package com.bytedance.android.format.live.rips;

import X.C0UUA;
import X.C0UUC;
import X.C1708080uRP;
import X.C777130UTs;
import X.C777140UTt;
import X.InterfaceC1728110uxi;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.format.live.rips.forground.FormatLiveForegroundUI;
import com.bytedance.android.format.live.rips.forground.FormatLiveForgroundLogic;
import com.bytedance.android.format.live.rips.interaction.FormatLiveInteractionLogic;
import com.bytedance.android.format.live.rips.interaction.FormatLiveInteractionUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.FormatLiveConvContentPlayerLogic;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.FormatLiveConvContentPlayerUI;
import com.bytedance.android.format.live.rips.stream.FormatRtcStreamAudioLogic;
import com.bytedance.android.format.live.rips.stream.FormatRtcStreamAudioUI;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoUI;
import com.bytedance.android.format.live.rips.xplay.FormatLiveXplayLogic;
import com.bytedance.android.format.live.rips.xplay.FormatLiveXplayUI;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RootUI;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveRoomRootUI extends RootUI<FormatLiveRoomRootLogic> {
    public final Bundle arguments;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1243;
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
        attach(new ALambdaS880S0100000_49(this, 36));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLiveRoomRootLogic provideLogic() {
        return new FormatLiveRoomRootLogic(getInjectionAware());
    }

    private final void bindXplayUI() {
        Bundle bundle;
        try {
            Bundle bundle2 = this.arguments;
            if (bundle2 == null || (bundle = bundle2.getBundle("format_live_extra_param")) == null) {
                bundle = new Bundle();
            }
            if (bundle.getInt("play_type") == FormatLiveRoom.PlayType.V3.getType()) {
                FormatLiveXplayUI formatLiveXplayUI = new FormatLiveXplayUI(getRipsContext());
                linkToParent(formatLiveXplayUI);
                getRipsContext().bindInternal(formatLiveXplayUI, R.id.jho, FormatLiveXplayUI.class, FormatLiveXplayLogic.class, C0UUC.class);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.FormatLiveRoomRootUI", "bindXplayUI", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void bindNormalUI() {
        FormatLiveBackgroundUI formatLiveBackgroundUI = new FormatLiveBackgroundUI(getRipsContext());
        linkToParent(formatLiveBackgroundUI);
        getRipsContext().bindInternal(formatLiveBackgroundUI, R.id.jg8, FormatLiveBackgroundUI.class, NothingLogic.class, C1708080uRP.class);
        FormatRtcStreamAudioUI formatRtcStreamAudioUI = new FormatRtcStreamAudioUI(getRipsContext());
        linkToParent(formatRtcStreamAudioUI);
        getRipsContext().bindInternal(formatRtcStreamAudioUI, R.id.jhi, FormatRtcStreamAudioUI.class, FormatRtcStreamAudioLogic.class, C0UUA.class);
        bindVideoUI();
        bindXplayUI();
        FormatLiveForegroundUI formatLiveForegroundUI = new FormatLiveForegroundUI(getRipsContext());
        linkToParent(formatLiveForegroundUI);
        getRipsContext().bindInternal(formatLiveForegroundUI, R.id.jg_, FormatLiveForegroundUI.class, FormatLiveForgroundLogic.class, C777130UTs.class);
        FormatLiveInteractionUI formatLiveInteractionUI = new FormatLiveInteractionUI(getRipsContext());
        linkToParent(formatLiveInteractionUI);
        getRipsContext().bindInternal(formatLiveInteractionUI, R.id.jha, FormatLiveInteractionUI.class, FormatLiveInteractionLogic.class, C1708080uRP.class);
    }

    private final void bindVideoUI() {
        Bundle bundle;
        try {
            Bundle bundle2 = this.arguments;
            if (bundle2 == null || (bundle = bundle2.getBundle("format_live_extra_param")) == null) {
                bundle = new Bundle();
            }
            int i = bundle.getInt("format_live_room_type");
            int i2 = bundle.getInt("task_type", FormatLivePlayInfo.TaskType.Default.getType());
            int i3 = bundle.getInt("play_type");
            if (i2 != FormatLivePlayInfo.TaskType.ScriptInteract.getType() && i2 != FormatLivePlayInfo.TaskType.TopicInteract.getType()) {
                if (i != FormatLiveRoomType.SHARED.getValue() && i3 != FormatLiveRoom.PlayType.V3.getType()) {
                    FormatLiveVideoUI formatLiveVideoUI = new FormatLiveVideoUI(getRipsContext());
                    linkToParent(formatLiveVideoUI);
                    getRipsContext().bindInternal(formatLiveVideoUI, R.id.jhl, FormatLiveVideoUI.class, FormatLiveVideoLogic.class, C777140UTt.class);
                }
            } else {
                FormatLiveConvContentPlayerUI formatLiveConvContentPlayerUI = new FormatLiveConvContentPlayerUI(getRipsContext());
                linkToParent(formatLiveConvContentPlayerUI);
                getRipsContext().bindInternal(formatLiveConvContentPlayerUI, R.id.jhl, FormatLiveConvContentPlayerUI.class, FormatLiveConvContentPlayerLogic.class, C1708080uRP.class);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.FormatLiveRoomRootUI", "bindVideoUI", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveRoomRootUI(InterfaceC1728110uxi ripsContext, Bundle bundle) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.arguments = bundle;
    }
}

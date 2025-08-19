package com.bytedance.android.format.live.preview.interaction;

import X.C20540215Iv;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FormatLivePublishUI extends RipsUI<FormatLivePublishLogic, C20540215Iv> {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1231;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.15Iv] */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C20540215Iv initialState() {
        return new State() { // from class: X.15Iv
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLivePublishUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS42S0100000_4(this, 16));
    }
}

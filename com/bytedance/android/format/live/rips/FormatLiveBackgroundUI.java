package com.bytedance.android.format.live.rips;

import X.C1708080uRP;
import X.C2268291Djc;
import X.C2277931DzA;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes46.dex */
public final class FormatLiveBackgroundUI extends RipsUI<NothingLogic, C1708080uRP> {
    public final boolean isFragmentReCreated;
    public View mBackgroundView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1238;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    public void setVisible(boolean z) {
        int i;
        View view = this.mBackgroundView;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Subscribe
    public final void onEvent(FormatLiveEvent$FormatCommonEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C2268291Djc.LIZ[event.LIZ.ordinal()] == 1) {
            setVisible(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveBackgroundUI(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "isFragmentReCreated");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.isFragmentReCreated = zBooleanValue;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        C2277931DzA c2277931DzA;
        InterfaceC1702306eo<String> interfaceC1702306eoMl1;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.mBackgroundView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jg9);
        String value = null;
        FormatLiveServiceLogic formatLiveServiceLogic = (FormatLiveServiceLogic) RipsDslKt.getRipsService((Context) getInjectionAware().get(Context.class, null), FormatLiveServiceLogic.class, RipsScene.FamiliarList);
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1702306eoMl1 = c2277931DzA.ml1()) != null) {
            value = interfaceC1702306eoMl1.getValue();
        }
        if (this.isFragmentReCreated || !Intrinsics.areEqual(value, "homepage_hot")) {
            setVisible(true);
        }
        EventBusWrapper.register(this);
    }
}

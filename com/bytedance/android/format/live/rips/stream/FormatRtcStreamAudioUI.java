package com.bytedance.android.format.live.rips.stream;

import X.C0UUA;
import X.C1164604aH;
import X.InterfaceC1728110uxi;
import X.InterfaceC2278411Dzw;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatRtcStreamAudioApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatRtcStreamAudioUI extends RipsUI<FormatRtcStreamAudioLogic, C0UUA> implements IFormatRtcStreamAudioApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public FrameLayout container;
    public final Lazy formatRtcService$delegate;
    public final ReadOnlyProperty formatRtcServiceLogic$delegate;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1246;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatRtcStreamAudioApi
    public void mute() {
        getLogic().onPause();
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatRtcStreamAudioApi
    public void unMute() {
        getLogic().onResume();
    }

    public final InterfaceC2278411Dzw getFormatRtcService() {
        return (InterfaceC2278411Dzw) this.formatRtcService$delegate.getValue();
    }

    public final FormatLiveRtcServiceLogic getFormatRtcServiceLogic() {
        return (FormatLiveRtcServiceLogic) this.formatRtcServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UUA initialState() {
        return new C0UUA(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatRtcStreamAudioLogic provideLogic() {
        return new FormatRtcStreamAudioLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatRtcStreamAudioUI.class, "formatRtcServiceLogic", "getFormatRtcServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveRtcServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatRtcStreamAudioUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatRtcStreamAudioUI.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.container = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jhj);
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1164604aH(new ALambdaS933S0100000_49(this, 68)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatRtcStreamAudioUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatRtcServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveRtcServiceLogic.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.formatRtcService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 60));
    }
}

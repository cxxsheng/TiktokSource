package com.bytedance.android.format.live.rips.forground;

import X.AbstractC1443570nYm;
import X.C1708080uRP;
import X.C2277931DzA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import Y.AConsumerS136S0100000_49;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveStatusTagApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveStatusTagUI extends RipsUI<NothingLogic, C1708080uRP> implements IFormatLiveStatusTagApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public View container;
    public final Lazy formatRoomContext$delegate;
    public final ReadOnlyProperty liveServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b8b;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveStatusTagApi
    public int getViewWidth() {
        return getMyView().getMeasuredWidth();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveStatusTagUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveStatusTagUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 38));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View view) {
        C2277931DzA formatRoomContext;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        Observable<AbstractC1443570nYm<FormatLivePlayInfo>> observableOnValueChanged;
        View view2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        this.container = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y1d);
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (((formatRoomContext2 != null && (interfaceC1162204ZtAl12 = formatRoomContext2.Al1()) != null && interfaceC1162204ZtAl12.getValue().intValue() == FormatLivePlayType.V2.getType()) || ((formatRoomContext = getFormatRoomContext()) != null && (interfaceC1162204ZtAl1 = formatRoomContext.Al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == FormatLivePlayType.V3.getType())) && (view2 = this.container) != null) {
            view2.setVisibility(0);
        }
        C2277931DzA formatRoomContext3 = getFormatRoomContext();
        if (formatRoomContext3 != null && (interfaceC1162704ZyOl1 = formatRoomContext3.ol1()) != null && (observableOnValueChanged = interfaceC1162704ZyOl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 25), 14));
        }
    }
}

package com.bytedance.android.format.live.rips.interaction.nocleanscreen;

import X.C1708080uRP;
import X.C2277931DzA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import io.reactivex.Observable;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatLiveOnlineNumUI extends RipsUI<NothingLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public long onlineNum;
    public TextView onlineNumTextView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1230;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveOnlineNumUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void setOnlineNumVisibility(boolean z) {
        if (z && this.onlineNum > 0) {
            TextView textView = this.onlineNumTextView;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.onlineNumTextView;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveOnlineNumUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
    }

    public final void updateOnlineNum(long j) {
        TextView textView = this.onlineNumTextView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.onlineNumTextView;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append("人在线");
            textView2.setText(StringBuilderCache.release(sb));
        }
        this.onlineNum = j;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtWl1;
        Observable<Long> observableOnValueChanged2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtWl12;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.onlineNumTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.sjh);
        C2277931DzA c2277931DzA = getLiveServiceLogic().c;
        if (c2277931DzA != null && (interfaceC1162204ZtWl12 = c2277931DzA.wl1()) != null) {
            long jLongValue = interfaceC1162204ZtWl12.getValue().longValue();
            if (jLongValue > 0) {
                updateOnlineNum(jLongValue);
            }
        }
        C2277931DzA c2277931DzA2 = getLiveServiceLogic().c;
        if (c2277931DzA2 != null && (interfaceC1162204ZtWl1 = c2277931DzA2.wl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtWl1.onValueChanged()) != null) {
            observableOnValueChanged2.subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 5), 1));
        }
        C2277931DzA c2277931DzA3 = getLiveServiceLogic().c;
        if (c2277931DzA3 != null && (interfaceC1162204ZtXl1 = c2277931DzA3.xl1()) != null && (observableOnValueChanged = interfaceC1162204ZtXl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 6), 1));
        }
    }
}

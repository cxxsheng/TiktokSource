package com.bytedance.android.live.broadcast.widget;

import X.C1423190n1u;
import X.C1441520nVT;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewEndWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] s;
    public long p;
    public boolean q;
    public final Lazy r = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewEndWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d439c;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewEndWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        s = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (Jg().fl1().getValue().booleanValue()) {
            zh();
        } else {
            Disposable disposableSubscribe = Jg().fl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 388), 189));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        if (C1441520nVT.LIZJ().booleanValue()) {
            C1423190n1u.LIZ();
        }
        ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class).getValue()).el1().setValue(Boolean.TRUE);
    }

    public final void zh() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        long jLongValue;
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (this.q) {
            return;
        }
        this.q = true;
        if (this.p == 0) {
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.r, this, s[0]);
            if (startLiveViewModel != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModel.z.LIZ(startLiveViewModel, StartLiveViewModel.B4[21])) != null) {
                jLongValue = ((Number) interfaceC1162304Zu.getValue()).longValue();
            } else {
                jLongValue = 0;
            }
            this.p = jLongValue;
        }
        if (this.p == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.p;
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_page_ui_loading_duration", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis))), new Object[0]);
        boolean zBooleanValue = Jg().pl1().getValue().booleanValue();
        LiveBroadcastBaseMonitor.LIZLLL("guide_component_all_load_time", jCurrentTimeMillis, Jg().gl1().getValue(), zBooleanValue);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all component Load durationTime: ");
        sb.append(jCurrentTimeMillis);
        ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
        StartLiveViewModel startLiveViewModel2 = (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.r, this, s[0]);
        if (startLiveViewModel2 != null && (interfaceC1162204ZtAl1 = startLiveViewModel2.Al1()) != null) {
            Long lValueOf = Long.valueOf(interfaceC1162204ZtAl1.getValue().longValue());
            if (lValueOf.longValue() > 0) {
                jCurrentTimeMillis = lValueOf.longValue() - this.p;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("p0Load durationTime: ");
        sb2.append(jCurrentTimeMillis);
        ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb2));
        if (1 <= jCurrentTimeMillis && jCurrentTimeMillis < 50000) {
            LiveBroadcastBaseMonitor.LIZLLL("guide_first_ui_load_time", jCurrentTimeMillis, Jg().gl1().getValue(), zBooleanValue);
        }
    }
}

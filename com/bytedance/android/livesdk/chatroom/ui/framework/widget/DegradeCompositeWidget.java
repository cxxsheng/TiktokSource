package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.AbstractC212611182c;
import X.C1527505ri;
import X.C1572805z1;
import X.C1633706Lc;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import android.animation.ValueAnimator;
import android.provider.Settings;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class DegradeCompositeWidget extends MiddlewareRoomWidget implements Observer<KVData> {
    public InterfaceC1540405tn a;
    public InterfaceC1554905w8 b;
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = null;
        this.c.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws JSONException {
        PropertyOwner loadState;
        Disposable disposableLJFF;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LIZ(getComponentContext());
        if (C1527505ri.LIZ.getValue().booleanValue()) {
            try {
                Reflect reflectOn = Reflect.on((Class<?>) ValueAnimator.class);
                JSONObject jSONObject = new JSONObject();
                if (getContext() != null && getContext().getContentResolver() != null) {
                    float f = Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f);
                    jSONObject.put("globalAnimatorDurationScale", f);
                    LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("globalAnimatorDurationScale: ");
                    sb.append(f);
                    String strRelease = StringBuilderCache.release(sb);
                    liveTraceLoggerInst.getClass();
                    AbstractC212611182c.LJIIJ("LiveAnimator", strRelease);
                }
                Float f2 = (Float) reflectOn.get("sDurationScale", new Class[0]);
                LiveTraceLogger liveTraceLoggerInst2 = LiveTraceLogger.inst();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sDurationScale: ");
                sb2.append(f2);
                String strRelease2 = StringBuilderCache.release(sb2);
                liveTraceLoggerInst2.getClass();
                AbstractC212611182c.LJIIJ("LiveAnimator", strRelease2);
                if (f2.floatValue() <= 0.0f) {
                    jSONObject.put("sDurationScale", f2.floatValue());
                    LiveTracingMonitor.LJ("ttlive_value_animator_duration_scale_error", LiveTracingMonitor.EventModule.common, jSONObject, new JSONObject(), new JSONObject());
                    reflectOn.call("setDurationScale", new Class[]{Float.TYPE}, Float.valueOf(1.0f));
                }
            } catch (ReflectException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.DegradeCompositeWidget", "res6ani3dusca1", "com/bytedance/common/utility/reflect/ReflectException", ProfileManager.VERSION);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.fra1.w.DegradeCompositeWidget", "res6ani3dusca1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        ALogger.i("DeviceDegrade", "LivePlayFragment observePlayerEventHub reSetHasFirstFrame false");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("interaction_on_first_frame", this, true);
        }
        InterfaceC1554905w8 interfaceC1554905w8 = this.b;
        if (interfaceC1554905w8 != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLJFF = IComponentAbilityKt.LJFF(loadState, new ALambdaS834S0100000_3(this, 224))) != null) {
            RxUtilKt.LIZIZ(disposableLJFF, this.c);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1922181771 && key.equals("interaction_on_first_frame")) {
            Boolean bool = (Boolean) this.dataCenter.get("interaction_on_first_frame", (String) Boolean.FALSE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbsInteractionFragment setHasFirstFrame = ");
            sb.append(bool);
            ALogger.i("DeviceDegrade", StringBuilderCache.release(sb));
            bool.booleanValue();
        }
    }
}

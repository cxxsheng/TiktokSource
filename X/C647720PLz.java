package X;

import Y.AObjectS153S0100000_15;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastRoomMediaCorePath;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647720PLz extends C0PM0 implements Observer<KVData> {
    public final InterfaceC639450Ovs a;
    public final long b;
    public boolean c;
    public Room d;
    public LiveMode e;
    public float f;
    public C0QK6 g;
    public final HandlerC638720Ouh h;

    @Override // X.C0PM0, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.C0PM0, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0PM0, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.c = false;
        QmiHandler.removeMessages2(this.h, 100042);
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(this.e)) {
            this.dataCenter.removeObserver(this);
        }
    }

    @Override // X.C0PM0
    public final void Ig(float f) {
        this.f = f;
    }

    public final void Kg(InterfaceC1445080nbD scene) {
        C0QK6 c0qk6;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene instanceof C0QK6) {
            c0qk6 = (C0QK6) scene;
        } else {
            c0qk6 = null;
        }
        this.g = c0qk6;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_anchor_broadcast_end")) {
            onUnload();
        }
    }

    public C647720PLz(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.a = liveStream;
        this.b = C0PM4.LIZ.getValue().getLive_anchor_clarity_frozen_duration() * 1000;
        this.e = LiveMode.VIDEO;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Ouh
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 100042) {
                    PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_DIALOG_LAST_SHOW;
                    Long lLIZ = pluginProperty.LIZ();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Intrinsics.checkNotNull(lLIZ);
                    long jLongValue = jCurrentTimeMillis - lLIZ.longValue();
                    C0PM4 c0pm4 = C0PM4.LIZ;
                    if (jLongValue > c0pm4.getValue().getLive_anchor_clarity_alert_duration() * 60 * 1000) {
                        C289910BHu.LJ(pluginProperty, Long.valueOf(System.currentTimeMillis()));
                        if (this.r.c) {
                            AnchorVideoResolutionManager.LIZ.getClass();
                            AnchorVideoResolutionManager.LJIIZILJ("start request server for recommend resolution");
                            float f = msg.getData().getFloat("band_width");
                            C647720PLz c647720PLz = this.r;
                            AnchorVideoResolutionManager.LIZ(c647720PLz.context, c647720PLz.d, f * 1000);
                            return;
                        }
                    } else {
                        AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(' ');
                        sb.append(c0pm4.getValue().getLive_anchor_clarity_alert_duration());
                        sb.append(" minute show alert dialog !");
                        String strRelease = StringBuilderCache.release(sb);
                        anchorVideoResolutionManager.getClass();
                        AnchorVideoResolutionManager.LJIIZILJ(strRelease);
                    }
                    AnchorVideoResolutionManager.LIZ.getClass();
                    AnchorVideoResolutionManager.LJIIZILJ("cannot show caton dialog");
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AnchorResolutionMonitorWidget_<init>_handler");
        this.h = (HandlerC638720Ouh) transmitHandler;
    }

    @Override // X.C0PM0
    public final void Jg(int i) {
        if (C0PM2.LIZ.getValue().booleanValue() && i == 3 && !QmiHandler.hasMessages2(this.h, 100042)) {
            AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNetworkStatus : ");
            sb.append(i);
            sb.append(" , add caton message");
            String strRelease = StringBuilderCache.release(sb);
            anchorVideoResolutionManager.getClass();
            AnchorVideoResolutionManager.LJIIZILJ(strRelease);
            Message messageObtain = Message.obtain(this.h, 100042);
            messageObtain.getData().putFloat("band_width", this.f);
            sendMessageDelayed(messageObtain, this.b);
        }
    }

    @Override // X.C0PM0, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        BroadcastRoomMediaCorePath broadcastRoomMediaCorePath;
        ALogger.d("anchor_resolution", "load AnchorResolutionMonitorWidget");
        this.c = true;
        this.d = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        Object obj = this.dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.e = (LiveMode) obj;
        ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII().observe(this, new AObjectS153S0100000_15(this, 10));
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(this.e)) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.observe("cmd_anchor_broadcast_end", this);
            }
            C0QK6 c0qk6 = this.g;
            if (c0qk6 != null && (broadcastRoomMediaCorePath = c0qk6.j) != null) {
                broadcastRoomMediaCorePath.LJIIIZ(new C0PM3() { // from class: X.0PM1
                    @Override // X.C0PM3, X.InterfaceC631080OiN
                    public final void onInfo(float f) {
                        this.a.f = f;
                    }

                    @Override // X.C0PM3, X.InterfaceC631080OiN
                    public final void onNetworkStatus(int i) {
                        LiveStreamCallback$CC.$default$onNetworkStatus(this, i);
                        this.a.Jg(i);
                    }
                });
            }
        }
    }
}

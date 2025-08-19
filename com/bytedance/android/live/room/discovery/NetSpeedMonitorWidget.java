package com.bytedance.android.live.room.discovery;

import X.C06GI;
import X.C06V5;
import X.C0QIU;
import X.C1451660nlp;
import X.C1451690nls;
import X.C1451700nlt;
import X.C1451710nlu;
import X.C1528505rs;
import X.C2359291HGy;
import X.C442650HHg;
import X.ComponentCallbacks2C1451680nlr;
import X.InterfaceC1451670nlq;
import X.InterfaceC1631406Kf;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.discovery.NetSpeedMonitorWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class NetSpeedMonitorWidget extends LiveRecyclableWidget implements InterfaceC1631406Kf, Observer<KVData> {

    /* renamed from: m, reason: collision with root package name */
    public static final TokenCert f6154m = TokenCert.Companion.with("bpea-bpea-live_netspeedmonitor_get_network_type");
    public NetSpeedImageView a;
    public NetSpeedTextView b;
    public boolean g;
    public boolean j;
    public boolean k;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(372));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(371));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 201));
    public final CompositeDisposable f = new CompositeDisposable();
    public final LiveNetworkBroadcastReceiver h = new LiveNetworkBroadcastReceiver();
    public final C1451690nls i = new LiveNetworkBroadcastReceiver.OnNetworkChangeListener() { // from class: X.0nls
        @Override // com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver.OnNetworkChangeListener
        public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
            boolean z;
            NetSpeedMonitorWidget netSpeedMonitorWidget = this.LIZ;
            if (networkType == NetworkUtils.NetworkType.NONE) {
                z = true;
            } else {
                z = false;
            }
            netSpeedMonitorWidget.g = z;
        }
    };
    public final C1451660nlp l = new InterfaceC1451670nlq() { // from class: X.0nlp
        @Override // X.InterfaceC1451670nlq
        public final void onLowMemory() {
            InterfaceC1702306eo<Boolean> interfaceC1702306eoFn1;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ.dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1702306eoFn1 = roomContextLIZLLL.Fn1()) != null && !interfaceC1702306eoFn1.getValue().booleanValue()) {
                ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).handleLowMemory();
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d438f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a233";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.f.clear();
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C06GI.class, HideShortTouchAreaEvent.class});
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        LiveNetworkBroadcastReceiver liveNetworkBroadcastReceiver = this.h;
        liveNetworkBroadcastReceiver.removeChangeListener(this.i);
        liveNetworkBroadcastReceiver.unBind();
        C442650HHg.LIZ().unregisterComponentCallbacks(ComponentCallbacks2C1451680nlr.a);
        ComponentCallbacks2C1451680nlr.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (NetSpeedImageView) findViewById(R.id.k1q);
        this.b = (NetSpeedTextView) findViewById(R.id._0k9_res_0x7f0aad29);
        this.f.add(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS936S0100000_52(this, 18), 435)));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C06V5 c06v5;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            boolean zBooleanValue = true;
            int i = 8;
            if (iHashCode != -738124344) {
                if (iHashCode == 1060055221 && key.equals("data_keyboard_status")) {
                    Boolean bool = (Boolean) kVData.getData(Boolean.TRUE);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    this.j = zBooleanValue;
                    View view = this.contentView;
                    if (view != null) {
                        if (!zBooleanValue && !this.k) {
                            i = 0;
                        }
                        view.setVisibility(i);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("cmd_official_inspector") || (c06v5 = (C06V5) kVData.getData()) == null) {
                return;
            }
            int i2 = c06v5.LIZ;
            if (i2 != 0) {
                if (i2 != 2) {
                    return;
                }
                this.k = false;
                View view2 = this.contentView;
                if (view2 == null) {
                    return;
                }
                if (!this.j) {
                    i = 0;
                }
                view2.setVisibility(i);
                return;
            }
            this.k = true;
            View view3 = this.contentView;
            if (view3 == null) {
                return;
            }
            view3.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r9) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.NetSpeedMonitorWidget.onLoad(java.lang.Object[]):void");
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        float f;
        C0QIU c0qiu;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C06GI) {
            int i = ((C06GI) event).LIZ;
            if (this.g) {
                i = 3;
            } else if (i == 0) {
                return;
            }
            ((C1451700nlt) this.c.getValue()).LIZ = i;
            ((C0QIU) this.e.getValue()).LIZ = ((C1451700nlt) this.c.getValue()).toString();
            NetSpeedTextView netSpeedTextView = this.b;
            if (netSpeedTextView != null) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            netSpeedTextView.setText(R.string.__res_0x7f115359);
                        }
                    } else {
                        netSpeedTextView.setText(R.string.__res_0x7f115357);
                    }
                } else {
                    netSpeedTextView.setText(R.string.__res_0x7f115358);
                }
            }
            NetSpeedImageView netSpeedImageView = this.a;
            if (netSpeedImageView != null) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            netSpeedImageView.setImageResource(R.drawable.__res_0x7f086baf);
                        }
                    } else {
                        netSpeedImageView.setImageResource(R.drawable.__res_0x7f086bad);
                    }
                } else {
                    netSpeedImageView.setImageResource(R.drawable.__res_0x7f086bae);
                }
            }
            C1451710nlu c1451710nlu = (C1451710nlu) this.d.getValue();
            ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 202);
            c1451710nlu.getClass();
            if (i != 3) {
                c1451710nlu.LIZIZ = 0L;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c1451710nlu.LIZIZ == 0) {
                    c1451710nlu.LIZIZ = jCurrentTimeMillis;
                }
                if (jCurrentTimeMillis - c1451710nlu.LIZIZ >= 9000 && jCurrentTimeMillis - c1451710nlu.LIZ >= TimeUnit.MINUTES.toMillis(1L)) {
                    c1451710nlu.LIZ = jCurrentTimeMillis;
                    c1451710nlu.LIZIZ = 0L;
                    ToastUtil.centerToast(R.string.__res_0x7f115356, 1);
                    aLambdaS846S0100000_15.invoke();
                }
            }
            if (UIUtils.isViewVisible(this.containerView) && (str = (c0qiu = (C0QIU) this.e.getValue()).LIZ) != null) {
                C2359291HGy.LIZLLL().sendLog("livesdk_netspeed_show", MapsKt__MapsKt.mapOf(TuplesKt.to("net_speed", str), TuplesKt.to("is_connection", c0qiu.LIZ())), Room.class);
                return;
            }
            return;
        }
        if (!(event instanceof HideShortTouchAreaEvent)) {
            return;
        }
        boolean shouldHideShortTouchAreaEvent = ((HideShortTouchAreaEvent) event).getShouldHideShortTouchAreaEvent();
        View view = this.contentView;
        if (shouldHideShortTouchAreaEvent) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        view.setAlpha(f);
    }
}

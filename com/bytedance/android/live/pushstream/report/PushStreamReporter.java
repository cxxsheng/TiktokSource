package com.bytedance.android.live.pushstream.report;

import X.C1430760nE7;
import X.C1448210ngG;
import X.C1450380njl;
import X.C19872512iO;
import X.C21080117Um;
import X.C260040A0x;
import X.C289910BHu;
import X.C936910aNa;
import X.C941030aUE;
import X.C944660aa5;
import X.InterfaceC1448240ngJ;
import X.InterfaceC1450130njM;
import Y.AConsumerS102S0100000_15;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PushStreamReporter implements InterfaceC1450130njM, Handler.Callback {
    public final IRoom a;
    public final InterfaceC1448240ngJ b;
    public final boolean c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final TransmitHandler i;
    public boolean j;
    public final long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6059m;
    public int n;
    public final Map<String, Object> o;
    public Disposable p;

    @Override // X.InterfaceC1450130njM
    public final Map<String, Object> getExtra() {
        return this.o;
    }

    @Override // X.InterfaceC1450130njM
    public final void LJ() {
        TransmitHandler transmitHandler = this.i;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, this.h);
        }
    }

    @Override // X.InterfaceC1450130njM
    public final void LIZ() {
        Disposable disposable = this.p;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        TransmitHandler transmitHandler = this.i;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, this.h);
        }
    }

    @Override // X.InterfaceC1450130njM
    public final void onStart() {
        if (this.j) {
            return;
        }
        this.f6059m = true;
        int i = this.e;
        this.l = this.n;
        this.n = i;
        LJII(0, "", true);
        this.j = true;
    }

    @Override // X.InterfaceC1450130njM
    public final void onPause(String str) {
        if (!this.j) {
            return;
        }
        LJIIIIZZ(this.f, 0, str);
    }

    @Override // X.InterfaceC1450130njM
    public final void onResume(String str) {
        if (!this.j) {
            return;
        }
        LJIIIIZZ(this.e, 0, str);
    }

    @Override // X.InterfaceC1450130njM
    public final void onStop(int i) {
        if (!this.j) {
            return;
        }
        LIZIZ(i);
    }

    @Override // X.InterfaceC1450130njM
    public final void LIZIZ(int i) {
        TransmitHandler transmitHandler = this.i;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, this.h);
        }
        this.j = false;
        LJIIIIZZ(this.g, i, "");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (this.h == msg.what) {
                LJII(0, "", false);
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // X.InterfaceC1450130njM
    public final void LIZJ(final Function1<? super Boolean, Unit> success) {
        Intrinsics.checkNotNullParameter(success, "success");
        this.p = ((StatusApi) LiveClient.get().getService(StatusApi.class)).sendStatus(this.a.getId(), this.f, this.a.getStreamId(), 0, "", (Long) ((LinkedHashMap) this.o).get("current_sticker_id")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS503S0200000_30((Function1) success, (Function1<? super Boolean, Unit>) this, (PushStreamReporter) 117), 137), new AConsumerS102S0100000_15((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.pushstream.report.PushStreamReporter$forcePause$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                success.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 137));
    }

    public PushStreamReporter(IRoom room, InterfaceC1448240ngJ interfaceC1448240ngJ) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.a = room;
        this.b = interfaceC1448240ngJ;
        this.c = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isLocalTest();
        this.d = 1;
        this.e = 2;
        this.f = 3;
        this.g = 4;
        this.h = 102;
        this.l = 1;
        this.n = 1;
        this.o = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(this);
        QmiHandler.setName2(transmitHandler, "PushStreamReporter_<init>_mHandler");
        this.i = transmitHandler;
        this.k = 5000L;
    }

    @Override // X.InterfaceC1450130njM
    public final void LJFF(int i, final C1450380njl canFinishCallBack) {
        Intrinsics.checkNotNullParameter(canFinishCallBack, "canFinishCallBack");
        this.p = ((StatusApi) LiveClient.get().getService(StatusApi.class)).sendStatus(this.a.getId(), this.g, this.a.getStreamId(), i, "anchor_ping", (Long) ((LinkedHashMap) this.o).get("current_sticker_id")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<C941030aUE<Void>, Unit>() { // from class: com.bytedance.android.live.pushstream.report.PushStreamReporter$doubleCheckFinish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<Void> c941030aUE) {
                canFinishCallBack.invoke(Boolean.TRUE);
                return Unit.INSTANCE;
            }
        }, 137), new AConsumerS102S0100000_15((Function1) new ALambdaS886S0100000_2(canFinishCallBack, (Function1<? super Bitmap, Unit>) 53), 137));
    }

    public final void LJIIIIZZ(int i, int i2, String str) {
        boolean z = false;
        if (this.n != i) {
            BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
            broadcastFullLink.sdkCallback(LiveTracingMonitor.EventModule.OPEN_LIVE, broadcastFullLink.asArgs(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sdk_callback_name", "normal_push_stream_state_change")), i));
            z = true;
        }
        this.l = this.n;
        this.n = i;
        LJII(i2, str, z);
    }

    public static void LJI(int i, Throwable th, boolean z) throws JSONException {
        if (z) {
            ALogger.e("StatusReport", "monitorRoomFinishStatus status: " + i + ", throwable: " + th);
            JSONObject jSONObject = new JSONObject();
            if (th != null) {
                try {
                    jSONObject.put("throwable", th.getMessage());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.rep1.pus48", "morofin1sta", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            C936910aNa.LJIIIIZZ("ttlive_anchor_close_room_all", i, jSONObject);
        }
    }

    public final void LJII(int i, String str, boolean z) {
        TransmitHandler transmitHandler;
        TransmitHandler transmitHandler2 = this.i;
        if (transmitHandler2 != null) {
            QmiHandler.removeMessages2(transmitHandler2, this.h);
        }
        LIZLLL(this.n, i, 0, 0, str, this.o, z);
        if (this.c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send status:");
            sb.append(this.n);
            sb.append(" reason:");
            sb.append(i);
            StringBuilderCache.release(sb);
        }
        if (this.g != this.n && (transmitHandler = this.i) != null) {
            transmitHandler.sendEmptyMessageDelayed(this.h, this.k);
        }
    }

    @Override // X.InterfaceC1450130njM
    public final void LIZLLL(final int i, final int i2, final int i3, final int i4, final String str, final Map map, final boolean z) {
        Object obj;
        String str2;
        Room room;
        Long lValueOf;
        Room room2;
        Room room3;
        if (i == this.g) {
            BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
            broadcastFullLink.callServer(LiveTracingMonitor.EventModule.OPEN_LIVE, broadcastFullLink.asArgs(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("server_api_name", "/room/close/")), i));
            if (112 == i2) {
                return;
            }
        }
        Long lValueOf2 = null;
        if (map != null) {
            obj = map.get("current_sticker_id");
        } else {
            obj = null;
        }
        Long l = (Long) obj;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.l == this.d && this.n == this.e && this.f6059m) {
            IRoom iRoom = this.a;
            if ((iRoom instanceof Room) && (room = (Room) iRoom) != null && room.getLastPingTime() > 0) {
                IRoom iRoom2 = this.a;
                if ((iRoom2 instanceof Room) && (room3 = (Room) iRoom2) != null) {
                    lValueOf = Long.valueOf(room3.getLastPingTime());
                } else {
                    lValueOf = null;
                }
                IRoom iRoom3 = this.a;
                if ((iRoom3 instanceof Room) && (room2 = (Room) iRoom3) != null) {
                    lValueOf2 = Long.valueOf(room2.getCreateTime());
                }
                if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                    IRoom iRoom4 = this.a;
                    Intrinsics.checkNotNull(iRoom4, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
                    linkedHashMap.put("last_ping_time", Long.valueOf(((Room) iRoom4).getLastPingTime()));
                    this.f6059m = false;
                }
            }
        }
        final C1448210ngG value = new SSettingKey<C1448210ngG>() { // from class: X.0ngI
            {
                new C1448210ngG();
                new C1448210ngG();
            }
        }.getValue();
        StatusApi statusApi = (StatusApi) LiveClient.get().getService(StatusApi.class);
        long id = this.a.getId();
        long streamId = this.a.getStreamId();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Observable<C1430760nE7<Void, C260040A0x>> observableObserveOn = statusApi.sendStatusWithExtra(id, i, streamId, i2, str2, l, linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        if ((value.LIZIZ() || value.LJ()) && (i == this.g || i == this.f)) {
            observableObserveOn = observableObserveOn.retryWhen(new C21080117Um(value.LIZLLL(), value.LIZJ(), new C19872512iO() { // from class: X.0ngH
                @Override // X.C19872512iO
                public final boolean LIZ(int i5, Throwable th) {
                    if ((i == this.g && value.LIZIZ()) || (i == this.f && value.LJ())) {
                        if (value.LIZ().contains(Integer.valueOf(NewBroadcastMonitor.LJFF(th)))) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
            }));
        }
        this.p = observableObserveOn.subscribe(new AConsumerS102S0100000_15((Function1) new Function1<C1430760nE7<Void, C260040A0x>, Unit>() { // from class: com.bytedance.android.live.pushstream.report.PushStreamReporter$reportStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1430760nE7<Void, C260040A0x> c1430760nE7) throws JSONException {
                boolean z2;
                String str3;
                if (i == this.g) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                PushStreamReporter.LJI(0, null, z2);
                InterfaceC1448240ngJ interfaceC1448240ngJ = this.b;
                if (interfaceC1448240ngJ != null) {
                    interfaceC1448240ngJ.pJ(i, z2, 0, null);
                }
                if (z) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    PushStreamReporter pushStreamReporter = this;
                    int i5 = i;
                    int i6 = i2;
                    String str4 = str;
                    pushStreamReporter.getClass();
                    C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ON_HANDLE_UPDATE_ROOM_STATUS, null, null, null);
                    c944660aa5LIZJ.LJIILIIL(0);
                    c944660aa5LIZJ.LIZJ(String.valueOf(i5));
                    c944660aa5LIZJ.LIZLLL(str4);
                    c944660aa5LIZJ.LJII(jCurrentTimeMillis2);
                    c944660aa5LIZJ.LJIIIIZZ(Integer.valueOf(i6), MiPushCommandMessage.KEY_REASON);
                    c944660aa5LIZJ.LJIIIIZZ(str4, "source");
                    if (i5 == pushStreamReporter.d) {
                        str3 = "prepare";
                    } else if (i5 == pushStreamReporter.g) {
                        str3 = "finish";
                    } else if (i5 == pushStreamReporter.f) {
                        str3 = "pause";
                    } else if (i5 == pushStreamReporter.e) {
                        str3 = "play";
                    } else {
                        str3 = "";
                    }
                    c944660aa5LIZJ.LJIIIIZZ(str3, "status_msg");
                    c944660aa5LIZJ.LIZ().LIZ();
                }
                if (z2) {
                    PluginProperty<Pair<String, String>> pluginProperty = LivePluginProperties.LJI;
                    Pair pair = new Pair("0", "0");
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, pair);
                }
                return Unit.INSTANCE;
            }
        }, 137), new AConsumerS102S0100000_15((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.pushstream.report.PushStreamReporter$reportStatus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Throwable r14) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 360
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.report.PushStreamReporter$reportStatus$3.invoke(java.lang.Object):java.lang.Object");
            }
        }, 137));
    }
}

package com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data;

import X.C0H23;
import X.C0H24;
import X.C1451030nko;
import X.C1451150nl0;
import X.C1451170nl2;
import X.C1627510sLS;
import X.C183P;
import X.C2474609g5;
import X.InterfaceC1162204Zt;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.ReconnectMonitor;
import com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data.ScreenState;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.live.MonitorMessageType;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class ReconnectMonitor {
    public static String LJIIIZ = "";
    public static long LJIIJ = -1;
    public static long LJIIJJI = -1;
    public static long LJIIL = -1;
    public static long LJIILIIL = -1;
    public static ScreenState LJIILJJIL = ScreenState.ON;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Disposable LJFF;
    public Disposable LJI;
    public C0H23 LJII;
    public int LIZ = -1;
    public int LIZLLL = 100;
    public int LJ = 518400000;
    public long LJIIIIZZ = -1;

    public final void LIZ() {
        this.LJFF = Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).repeat().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 86), 54));
    }

    public final void LJ() {
        LJIIJJI = -1L;
        LJIIIZ = "";
        LJIIJ = -1L;
        LJIIL = -1L;
        this.LIZ = -1;
        LJIILIIL = -1L;
        this.LIZIZ = false;
        this.LIZJ = false;
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJI;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C0H23 c0h23 = this.LJII;
        if (c0h23 != null) {
            c0h23.LIZ();
        }
        this.LJII = null;
        LJIILJJIL = ScreenState.ON;
    }

    public final void LIZJ() {
        InterfaceC1162204Zt<C1451170nl2> interfaceC1162204ZtSo1;
        InterfaceC1162204Zt<C1451170nl2> interfaceC1162204ZtSo12;
        boolean z = true;
        this.LIZ++;
        if (LJIIL == -1) {
            LJIIL = System.currentTimeMillis();
        }
        if (this.LIZ >= this.LIZLLL) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LJIIL;
            if (jCurrentTimeMillis > 600000) {
                LJIILIIL = jCurrentTimeMillis;
                C1451150nl0.LIZ(300);
                LJIIL = -1L;
                this.LIZ = -1;
                if (LJIILJJIL == ScreenState.OFF || this.LJIIIIZZ == -1 || System.currentTimeMillis() - this.LJIIIIZZ < 600000) {
                    return;
                }
            }
        } else if (LJIILJJIL == ScreenState.OFF) {
            return;
        } else {
            return;
        }
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            long j = LJIIJ;
            if ((j == -1 || j * 1000 >= System.currentTimeMillis()) && System.currentTimeMillis() - LJIIJJI <= this.LJ) {
                z = false;
            }
            C1627510sLS c1627510sLS = null;
            if (z) {
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
                if (c1627510sLSLJFF instanceof RoomContext) {
                    c1627510sLS = c1627510sLSLJFF;
                }
                RoomContext roomContext = (RoomContext) c1627510sLS;
                C1451170nl2 c1451170nl2 = new C1451170nl2(MonitorMessageType.CLOSE_LIVE);
                c1451170nl2.LIZJ = new C1451030nko(100);
                if (roomContext != null && (interfaceC1162204ZtSo12 = roomContext.so1()) != null) {
                    interfaceC1162204ZtSo12.setValue(c1451170nl2);
                    return;
                }
                return;
            }
            C2474609g5 c2474609g5 = new C2474609g5();
            c2474609g5.a = 1L;
            c2474609g5.b = 30L;
            C1451170nl2 c1451170nl22 = new C1451170nl2(MonitorMessageType.SHOW_VERIFY);
            c1451170nl22.LIZIZ = c2474609g5;
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(RoomContext.class);
            if (c1627510sLSLJFF2 instanceof RoomContext) {
                c1627510sLS = c1627510sLSLJFF2;
            }
            RoomContext roomContext2 = (RoomContext) c1627510sLS;
            if (roomContext2 == null || (interfaceC1162204ZtSo1 = roomContext2.so1()) == null) {
                return;
            }
            interfaceC1162204ZtSo1.setValue(c1451170nl22);
        }
    }

    public final void LIZIZ(long j, Function0<Unit> function0) {
        this.LJFF = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 25), 54));
    }

    public final void LIZLLL(Context context, Room room) {
        String rtmpPushUrl;
        long j;
        InterfaceC1162204Zt<C1451170nl2> interfaceC1162204ZtSo1;
        Observable<C1451170nl2> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        LJIIJJI = System.currentTimeMillis();
        StreamUrl streamUrl = room.getStreamUrl();
        if (streamUrl == null || (rtmpPushUrl = streamUrl.getRtmpPushUrl()) == null) {
            rtmpPushUrl = "";
        }
        LJIIIZ = rtmpPushUrl;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.sen50.rec138", "qpar", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (rtmpPushUrl.length() > 0) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) rtmpPushUrl, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2 && Intrinsics.areEqual(listSplit$default.get(0), "t")) {
                    j = Long.parseLong((String) listSplit$default.get(1));
                    break;
                }
            }
            j = -1;
        } else {
            j = -1;
        }
        LJIIJ = j;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        Disposable disposableSubscribe = null;
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        RoomContext roomContext = (RoomContext) c1627510sLSLJFF;
        if (roomContext != null && (interfaceC1162204ZtSo1 = roomContext.so1()) != null && (observableOnValueChanged = interfaceC1162204ZtSo1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 87), 54));
        }
        this.LJI = disposableSubscribe;
        if (this.LJII == null) {
            C0H23 c0h23 = new C0H23(context);
            this.LJII = c0h23;
            c0h23.LIZIZ(new C0H24() { // from class: X.0nl1
                @Override // X.C0H24
                public final void LIZ() {
                    String str = ReconnectMonitor.LJIIIZ;
                    ReconnectMonitor.LJIILJJIL = ScreenState.USER_PRESENT;
                    this.a.LJIIIIZZ = -1L;
                }

                @Override // X.C0H24
                public final void onScreenOff() {
                    String str = ReconnectMonitor.LJIIIZ;
                    ReconnectMonitor.LJIILJJIL = ScreenState.OFF;
                    this.a.LJIIIIZZ = System.currentTimeMillis();
                }

                @Override // X.C0H24
                public final void onScreenOn() {
                    String str = ReconnectMonitor.LJIIIZ;
                    ReconnectMonitor.LJIILJJIL = ScreenState.ON;
                    this.a.LJIIIIZZ = -1L;
                }
            });
        }
        Integer value = new SSettingKey<Integer>() { // from class: X.04Ua
        }.getValue();
        if (value != null) {
            if (value.intValue() == 1) {
                this.LIZLLL = 10;
                LJIIJ = 1667274205L;
            } else if (value.intValue() == 2) {
                this.LIZLLL = 10;
                LJIIJ = -1L;
                this.LJ = 30000;
            } else if (value.intValue() == 3) {
                this.LIZLLL = 10;
            } else if (value.intValue() == 4) {
                LJIIJ = 1667274205L;
            }
            if (value.intValue() == 5) {
                LIZIZ(5L, new ALambdaS861S0100000_30(this, 95));
                return;
            } else if (value.intValue() == 0) {
                return;
            }
        }
        LIZ();
    }
}

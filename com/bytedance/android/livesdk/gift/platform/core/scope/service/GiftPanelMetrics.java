package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C0Q60;
import X.C1647630sru;
import X.C1647650srw;
import X.C658270Pl8;
import X.C971350bH8;
import X.InterfaceC1640900sh3;
import X.InterfaceC935650aLY;
import Y.AConsumerS110S0100000_23;
import android.os.SystemClock;
import android.view.Window;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftPanelMetrics implements C07VH {
    public static final C971350bH8 g = new C971350bH8();
    public static final ReadOnlyProperty<Object, Boolean> h;
    public static final ReadOnlyProperty<Object, Long> i;
    public static final ReadOnlyProperty<Object, Boolean> j;
    public Disposable c;
    public C1647650srw d;
    public boolean e;
    public final InterfaceC1640900sh3 a = (InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class);
    public long b = -1;
    public final C1647630sru f = new InterfaceC935650aLY() { // from class: X.0sru
        @Override // X.InterfaceC935650aLY
        public final void LIZ(int i2, long j2, long j3) {
        }

        @Override // X.InterfaceC935650aLY
        public final void LIZIZ(double d, JSONObject jSONObject) throws NumberFormatException {
            long j2;
            long j3;
            float f;
            float f2;
            long jUptimeMillis = SystemClock.uptimeMillis() - this.LIZ.b;
            C1647650srw c1647650srw = new C1647650srw(0);
            c1647650srw.LIZ = (float) d;
            long j4 = 0;
            float f3 = 0.0f;
            if (jSONObject != null) {
                float frameIntervalMillis = ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).getFrameIntervalMillis();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                j3 = 0;
                long j5 = 0;
                f = 0.0f;
                f2 = 0.0f;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    int i2 = Integer.parseInt(next);
                    int iOptInt = jSONObject.optInt(next);
                    if (3 <= i2) {
                        if (i2 < 7) {
                            j5 += iOptInt;
                            f3 += i2 * iOptInt * frameIntervalMillis;
                        } else if (7 <= i2) {
                            if (i2 < 14) {
                                j4 += iOptInt;
                                f += i2 * iOptInt * frameIntervalMillis;
                            } else {
                                j3 += iOptInt;
                                f2 += i2 * iOptInt * frameIntervalMillis;
                            }
                        }
                    }
                }
                j2 = j4;
                j4 = j5;
            } else {
                j2 = 0;
                j3 = 0;
                f = 0.0f;
                f2 = 0.0f;
            }
            c1647650srw.LJI = j4;
            c1647650srw.LJII = f3;
            c1647650srw.LJIIIZ = j2;
            c1647650srw.LJIIJ = f;
            c1647650srw.LJIIL = j3;
            c1647650srw.LJIILIIL = f2;
            c1647650srw.LIZLLL = j4 + j2 + j3;
            float f4 = f3 + f + f2;
            c1647650srw.LJ = f4;
            c1647650srw.LIZJ = f4 / jUptimeMillis;
            float f5 = jUptimeMillis;
            c1647650srw.LJFF = f3 / f5;
            c1647650srw.LJIIIIZZ = f / f5;
            c1647650srw.LJIIJJI = f2 / f5;
            c1647650srw.LIZIZ = jUptimeMillis;
            this.LIZ.d = c1647650srw;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open_gift_panel duration=");
            sb.append(jUptimeMillis);
            sb.append(" fps=");
            sb.append(d);
            sb.append(" dropFrame=");
            sb.append(jSONObject);
            sb.append(" data=");
            sb.append(c1647650srw);
            C21223317um.LIZLLL("ttlive_gift_panel_metrics", StringBuilderCache.release(sb));
        }
    };

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        if (!this.e) {
            this.a.stopMonitorFps("open_gift_panel", this.f);
            this.a.releaseFpsMonitor("open_gift_panel");
        }
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    static {
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("enable_open_gift_panel_fps_monitor", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        KProperty<?>[] kPropertyArr = C971350bH8.LIZ;
        h = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("open_gift_panel_fps_monitor_duration", 2500L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)), false);
        i = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("enable_gift_panel_monitor_window_fps", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        j = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }

    public final void LIZ(Window window) {
        C971350bH8 c971350bH8 = g;
        c971350bH8.getClass();
        ReadOnlyProperty<Object, Boolean> readOnlyProperty = h;
        KProperty<?>[] kPropertyArr = C971350bH8.LIZ;
        if (!readOnlyProperty.getValue(c971350bH8, kPropertyArr[0]).booleanValue()) {
            return;
        }
        c971350bH8.getClass();
        if (j.getValue(c971350bH8, kPropertyArr[2]).booleanValue()) {
            this.a.startMonitorFps("open_gift_panel", null);
        } else {
            this.a.startMonitorFps("open_gift_panel", window);
        }
        this.e = false;
        this.b = SystemClock.uptimeMillis();
        c971350bH8.getClass();
        this.c = Observable.timer(i.getValue(c971350bH8, kPropertyArr[1]).longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS916S0100000_32(this, 424), 4));
    }
}

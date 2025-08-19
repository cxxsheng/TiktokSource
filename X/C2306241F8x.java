package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.settings.SettingsConfig;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306241F8x {
    public static final C19896512mG LJIILIIL = new C19896512mG();
    public static final ConcurrentHashMap<String, WeakReference<C2306241F8x>> LJIILJJIL = new ConcurrentHashMap<>();
    public AbstractC2306191F8s LIZ;
    public C1F97 LIZIZ;
    public SettingsConfig LIZJ;
    public volatile boolean LJI;
    public volatile long LJII;
    public volatile boolean LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public final String LJIIL = "SparkContainerSpace";
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final ConcurrentLinkedQueue<C1F96> LJFF = new ConcurrentLinkedQueue<>();
    public final C2306211F8u LJIIJ = new InterfaceC1563520qgF() { // from class: X.1F8u
        @Override // X.InterfaceC1563520qgF
        public final void LIZIZ(String str) {
            SettingsConfig settingsConfig = this.LIZ.LIZJ;
            if (settingsConfig != null) {
                C2306131F8m config = settingsConfig.parseConfig(str);
                if (config != null) {
                    AbstractC2306191F8s abstractC2306191F8s = this.LIZ.LIZ;
                    if (abstractC2306191F8s == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsData");
                    }
                    abstractC2306191F8s.LIZLLL(config);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("could not parse content: ");
                sb.append(str);
                LIZ(StringBuilderCache.release(sb));
            }
        }

        @Override // X.InterfaceC1563520qgF
        public final void LIZ(String str) {
            Iterator<C1F96> it = this.LIZ.LJFF.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.set1.Settings$fetchListener$1", "onFetchFailed", "java/lang/Throwable", ProfileManager.VERSION);
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    C595820NIj.LIZ(LogLevel.E, "onFetchFailed callback failed " + th, "HybridSettings");
                }
            }
            this.LIZ.LIZLLL.set(false);
            this.LIZ.LIZJ(false);
        }
    };
    public final C2306221F8v LJIIJJI = new InterfaceC2306171F8q() { // from class: X.1F8v
        @Override // X.InterfaceC2306171F8q
        public final void LIZ(C2306131F8m c2306131F8m) {
            Iterator<C1F96> it = this.LIZ.LJFF.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZIZ(c2306131F8m.LIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.set1.Settings$dataListener$1", "onConfigUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    C595820NIj.LIZ(LogLevel.E, "onConfigUpdate callback failed " + th, "HybridSettings");
                }
            }
            this.LIZ.LIZLLL.set(false);
            this.LIZ.LIZJ(true);
        }

        @Override // X.InterfaceC2306171F8q
        public final void LIZIZ(C2306131F8m c2306131F8m) {
            JSONObject jSONObject;
            Iterator<C1F96> it = this.LIZ.LJFF.iterator();
            while (it.hasNext()) {
                C1F96 next = it.next();
                String str = null;
                if (c2306131F8m == null) {
                    jSONObject = null;
                } else {
                    try {
                        jSONObject = c2306131F8m.LIZ;
                        str = c2306131F8m.LIZIZ;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ly.hy.set1.Settings$dataListener$1", "oin", "java/lang/Throwable", ProfileManager.VERSION);
                        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                        C595820NIj.LIZ(LogLevel.E, "onInit callback failed " + th, "HybridSettings");
                    }
                }
                next.LIZJ(str, jSONObject);
            }
        }
    };

    public final void LIZ(long j) {
        Long absoluteInterval;
        long jLongValue;
        long jLongValue2;
        long jMin;
        C19896512mG c19896512mG = LJIILIIL;
        if (j != 0) {
            c19896512mG.LIZIZ(j, new Runnable() { // from class: X.1F91
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2306261F8z.LIZ(this.a.LJIIL);
                }
            });
            return;
        }
        SettingsConfig settingsConfig = this.LIZJ;
        if (settingsConfig == null) {
            c19896512mG.LIZIZ(60000L, new Runnable() { // from class: X.1F92
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2306261F8z.LIZ(this.a.LJIIL);
                }
            });
            return;
        }
        Long relativeInterval = settingsConfig.getRelativeInterval();
        SettingsConfig settingsConfig2 = this.LIZJ;
        if (settingsConfig2 != null) {
            absoluteInterval = settingsConfig2.getAbsoluteInterval();
        } else {
            absoluteInterval = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (absoluteInterval != null) {
            if (!this.LJ.compareAndSet(false, true)) {
                return;
            }
            AbstractC2306191F8s abstractC2306191F8s = this.LIZ;
            if (abstractC2306191F8s == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsData");
            }
            Long l = (Long) abstractC2306191F8s.LIZIZ(Long.TYPE, 0L);
            if (l != null) {
                jLongValue2 = l.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (relativeInterval == null) {
                jMin = (jCurrentTimeMillis - absoluteInterval.longValue()) - jLongValue2;
            } else {
                jMin = Math.min((jCurrentTimeMillis - jLongValue2) - absoluteInterval.longValue(), (jCurrentTimeMillis - this.LJII) - relativeInterval.longValue());
            }
            if (jMin >= 0) {
                LIZIZ(this, true, 2);
                return;
            } else {
                if (this.LJ.compareAndSet(true, false)) {
                    c19896512mG.LIZIZ(-jMin, new Runnable() { // from class: X.1F90
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2306261F8z.LIZ(this.a.LJIIL);
                        }
                    });
                    return;
                }
                return;
            }
        }
        long j2 = jCurrentTimeMillis - this.LJII;
        if (relativeInterval != null) {
            jLongValue = relativeInterval.longValue();
        } else {
            jLongValue = 3600000;
        }
        if (j2 >= jLongValue && this.LJ.compareAndSet(false, true)) {
            LIZIZ(this, true, 2);
        }
    }

    public final void LIZJ(boolean z) {
        SettingsConfig settingsConfig;
        Long relativeInterval;
        SettingsConfig settingsConfig2;
        long jLongValue;
        Long absoluteInterval;
        Long relativeInterval2;
        if (this.LIZJ != null && this.LJ.compareAndSet(true, false)) {
            this.LJII = System.currentTimeMillis();
            if (z) {
                AbstractC2306191F8s abstractC2306191F8s = this.LIZ;
                if (abstractC2306191F8s == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsData");
                }
                abstractC2306191F8s.LJ(Long.valueOf(this.LJII));
            }
            SettingsConfig settingsConfig3 = this.LIZJ;
            Long relativeInterval3 = null;
            if (settingsConfig3 != null) {
                relativeInterval3 = settingsConfig3.getRelativeInterval();
            }
            long jLongValue2 = 3600000;
            if (relativeInterval3 != null && (settingsConfig2 = this.LIZJ) != null && settingsConfig2.getAbsoluteInterval() != null) {
                SettingsConfig settingsConfig4 = this.LIZJ;
                if (settingsConfig4 != null && (relativeInterval2 = settingsConfig4.getRelativeInterval()) != null) {
                    jLongValue2 = relativeInterval2.longValue();
                }
                SettingsConfig settingsConfig5 = this.LIZJ;
                if (settingsConfig5 != null && (absoluteInterval = settingsConfig5.getAbsoluteInterval()) != null) {
                    jLongValue = absoluteInterval.longValue();
                } else {
                    jLongValue = 0;
                }
                jLongValue2 = Math.max(jLongValue2, jLongValue);
            } else {
                SettingsConfig settingsConfig6 = this.LIZJ;
                if ((settingsConfig6 != null && (relativeInterval = settingsConfig6.getAbsoluteInterval()) != null) || ((settingsConfig = this.LIZJ) != null && (relativeInterval = settingsConfig.getRelativeInterval()) != null)) {
                    jLongValue2 = relativeInterval.longValue();
                }
            }
            LJIILIIL.LIZIZ(jLongValue2, new Runnable() { // from class: X.1F93
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2306261F8z.LIZ(this.a.LJIIL);
                }
            });
        }
    }

    public static void LIZIZ(C2306241F8x c2306241F8x, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        C19896512mG c19896512mG = LJIILIIL;
        if (!c2306241F8x.LIZLLL.get()) {
            c19896512mG.LIZ(new RunnableC2306251F8y(c2306241F8x, z));
        }
    }
}

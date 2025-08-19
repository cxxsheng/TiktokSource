package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.ThreadPool;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.12RH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RH {
    public static final ConcurrentHashMap<String, C12RH> LJIIJ = new ConcurrentHashMap<>();
    public final String LIZ;
    public float LIZIZ;
    public float LIZJ;
    public JSONObject LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public C19797812Rh LJI;
    public Function1<? super C12RH, Unit> LJII;
    public final TransmitHandler LJIIIIZZ;
    public Function3<? super Float, ? super Float, ? super JSONObject, Unit> LJIIIZ;

    public final void LIZIZ() {
        C19797812Rh c19797812Rh = this.LJI;
        if (c19797812Rh != null) {
            WorldTechMonitor.LIZ.perfStatistics(this.LIZ, c19797812Rh);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportNow: ");
            sb.append(this.LIZ);
            sb.append(", perfData: ");
            sb.append(c19797812Rh);
            LogUtil.LIZ("WorldPerfMonitor", StringBuilderCache.release(sb));
            c19797812Rh.LIZ = 0.0f;
            c19797812Rh.LIZIZ = 0.0f;
            c19797812Rh.LIZJ = 0.0f;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reset: ");
            sb2.append(this.LIZ);
            sb2.append(", perfData: ");
            sb2.append(c19797812Rh);
            LogUtil.LIZ("WorldPerfMonitor", StringBuilderCache.release(sb2));
        }
    }

    public final void LIZJ(Function3<? super Float, ? super Float, ? super JSONObject, Unit> function3) {
        this.LJIIIZ = function3;
        this.LJIIIIZZ.post(new Runnable() { // from class: X.12RV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float f;
                C12RH c12rh = this.a;
                Function3<? super Float, ? super Float, ? super JSONObject, Unit> function32 = c12rh.LJIIIZ;
                if (function32 != null) {
                    Float fValueOf = Float.valueOf(c12rh.LIZJ);
                    C19797812Rh c19797812Rh = c12rh.LJI;
                    if (c19797812Rh != null) {
                        f = c19797812Rh.LIZJ;
                    } else {
                        f = c12rh.LIZJ;
                    }
                    function32.invoke(fValueOf, Float.valueOf(f), c12rh.LIZLLL);
                }
            }
        });
    }

    public C12RH(String prefType) {
        Intrinsics.checkNotNullParameter(prefType, "prefType");
        this.LIZ = prefType;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WorldPerfMonitor_<init>_mainHanHandler");
        this.LJIIIIZZ = transmitHandler;
    }

    public final void LIZLLL(final long j) {
        this.LJFF = true;
        final Function1<? super C12RH, Unit> function1 = this.LJII;
        if (function1 != null) {
            ThreadPool.submit(new Runnable() { // from class: X.12Rp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function1.invoke(this);
                }
            });
            this.LJIIIIZZ.postDelayed(new Runnable() { // from class: X.12QS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C12RH c12rh = this.a;
                    if (!c12rh.LJFF) {
                        QmiHandler.removeCallbacksAndMessages2(c12rh.LJIIIIZZ, null);
                    } else {
                        c12rh.LIZLLL(j);
                    }
                }
            }, j);
        }
    }

    public final void LIZ(float f) {
        this.LIZIZ = f;
        this.LIZJ = f;
        this.LJ = true;
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: ");
        sb.append(this.LIZ);
        sb.append(", basicValue: ");
        sb.append(f);
        LogUtil.LIZ("WorldPerfMonitor", StringBuilderCache.release(sb));
    }

    public final void LJ(final float f, final JSONObject jSONObject) {
        if (!this.LJFF) {
            QmiHandler.removeCallbacksAndMessages2(this.LJIIIIZZ, null);
        } else {
            this.LJIIIIZZ.post(new Runnable() { // from class: X.12RN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C12RH c12rh = this.a;
                    c12rh.LIZLLL = jSONObject;
                    Function3<? super Float, ? super Float, ? super JSONObject, Unit> function3 = c12rh.LJIIIZ;
                    if (function3 != null) {
                        float f2 = f;
                        Float fValueOf = Float.valueOf(f2);
                        C19797812Rh c19797812Rh = c12rh.LJI;
                        if (c19797812Rh != null) {
                            f2 = c19797812Rh.LIZJ;
                        }
                        function3.invoke(fValueOf, Float.valueOf(f2), c12rh.LIZLLL);
                    }
                    float f3 = f;
                    C12RH c12rh2 = this.a;
                    float f4 = c12rh2.LIZIZ;
                    if (f3 > f4 && c12rh2.LJ) {
                        c12rh2.LIZJ = f3;
                        C19797812Rh c19797812Rh2 = c12rh2.LJI;
                        if (c19797812Rh2 == null) {
                            c12rh2.LJI = new C19797812Rh(f3 - f4, f3 - f4, f3 - f4);
                            return;
                        }
                        float f5 = f3 - f4;
                        c19797812Rh2.LIZ = RangesKt___RangesKt.coerceAtLeast(c19797812Rh2.LIZ, f5);
                        c19797812Rh2.LIZIZ = RangesKt___RangesKt.coerceAtMost(c19797812Rh2.LIZIZ, f5);
                        c19797812Rh2.LIZJ = (c19797812Rh2.LIZJ + f5) / 2;
                    }
                }
            });
        }
    }
}

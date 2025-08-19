package X;

import android.os.Looper;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870280yf1 {
    public Integer LIZ;

    public static void LIZ(C996100bv3 c996100bv3, TempoEngine tempoEngine) {
        C965940b8P c965940b8P;
        Long l;
        if (tempoEngine != null && c996100bv3 != null && (c965940b8P = c996100bv3.LIZ) != null && (l = c965940b8P.LIZJ) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                C1870220yev.LIZLLL().LJIIJ();
                C1874420ylh.LIZ.LIZ(jLongValue);
            }
        }
    }

    public final void LIZIZ(C996100bv3 c996100bv3, boolean z) {
        C965940b8P c965940b8P;
        int iIntValue;
        int threadPriority;
        if (c996100bv3 == null || (c965940b8P = c996100bv3.LIZ) == null || Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            return;
        }
        C1870220yev.LIZLLL().LJIIJ();
        if (c965940b8P.LIZ) {
            if (z) {
                JatoXL.bindBigCore(Process.myTid());
                Integer num = c965940b8P.LIZIZ;
                if (num != null && (iIntValue = num.intValue()) < (threadPriority = Process.getThreadPriority(0))) {
                    this.LIZ = Integer.valueOf(threadPriority);
                    JatoXL.setPriority(iIntValue);
                    return;
                }
                return;
            }
            JatoXL.resetCoreBind(Process.myTid());
            Integer num2 = this.LIZ;
            if (num2 != null) {
                JatoXL.setPriority(num2.intValue());
            }
            this.LIZ = null;
        }
    }
}

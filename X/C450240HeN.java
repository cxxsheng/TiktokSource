package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C450240HeN implements InterfaceC449970Hdw {
    public final /* synthetic */ RunnableC450230HeM LIZ;

    public C450240HeN(RunnableC450230HeM runnableC450230HeM) {
        this.LIZ = runnableC450230HeM;
    }

    @Override // X.InterfaceC449970Hdw
    public final void LIZ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[reportScreenStatusSignal]finished report signal,result :");
        sb.append(z);
        sb.append(" msg:");
        sb.append(str);
        sb.append(" allowKillSmp:");
        sb.append(this.LIZ.d);
        C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb));
        if (this.LIZ.d) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            RunnableC450230HeM runnableC450230HeM = this.LIZ;
            long j = jCurrentTimeMillis - runnableC450230HeM.e;
            long j2 = runnableC450230HeM.f.LIZLLL - j;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[reportScreenStatusSignal]signal report time cost:");
            sb2.append(j);
            sb2.append(" killNeedDelay:");
            sb2.append(j2);
            C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb2));
            if (j2 < 0) {
                j2 = 0;
            }
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HeO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC450230HeM runnableC450230HeM2 = this.a.LIZ;
                    C450180HeH c450180HeH = runnableC450230HeM2.g;
                    C450220HeL c450220HeL = runnableC450230HeM2.f;
                    c450180HeH.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[killSelfIfNeed]killSelfAfterSignalReport:");
                    sb3.append(c450220HeL.LJ);
                    C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb3));
                    if (c450220HeL.LJ) {
                        ToolUtils.LJJIJ();
                    }
                }
            }, j2);
        }
    }
}

package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;

/* renamed from: X.0jMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class HandlerC1282360jMl extends TransmitHandler implements InterfaceC20037813Lp {
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final C1281950jM6 f3117t;
    public boolean u;
    public final /* synthetic */ C1282370jMm v;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C1282370jMm c1282370jMm = this.v;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("charging changed:");
                    sb.append(this.v.LJFF);
                    String strRelease = StringBuilderCache.release(sb);
                    if (c1282370jMm.LIZ > 0) {
                        CrashlyticsWrapper.log(6, "PowerALog", strRelease);
                        return;
                    }
                    return;
                }
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int batteryLevel = C1281950jM6.LJIIZILJ(this.v.LIZIZ).getBatteryLevel();
            C1282370jMm c1282370jMm2 = this.v;
            c1282370jMm2.LJFF = C20151413mH.LIZIZ(c1282370jMm2.LIZIZ);
            C1282370jMm c1282370jMm3 = this.v;
            if (c1282370jMm3.LJFF) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("not log when charging,now level:");
                sb2.append(batteryLevel);
                c1282370jMm3.LIZIZ(StringBuilderCache.release(sb2));
                if (this.u) {
                    this.f3117t.LJIILL();
                    this.u = false;
                }
            } else {
                if (this.u) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    C1282370jMm c1282370jMm4 = this.v;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("now level:");
                    sb3.append(batteryLevel);
                    sb3.append(", deltaLevel:");
                    sb3.append(batteryLevel - this.v.LJI);
                    sb3.append(" duration:");
                    sb3.append(jElapsedRealtime2 - this.v.LJII);
                    c1282370jMm4.LIZIZ(StringBuilderCache.release(sb3));
                    C1282370jMm c1282370jMm5 = this.v;
                    c1282370jMm5.LJI = batteryLevel;
                    c1282370jMm5.LJII = jElapsedRealtime2;
                    this.f3117t.LJIIJJI();
                    double dLJIIL = this.f3117t.LJIIL();
                    List<C1282000jMB> listLJ = this.f3117t.LJ(6);
                    StringBuilder sb4 = new StringBuilder();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("cpu usage:");
                    sb5.append(Math.round((dLJIIL * 100.0d) * 1000.0d) / 1000.0d);
                    sb5.append("%");
                    sb4.append(StringBuilderCache.release(sb5));
                    if (listLJ != null) {
                        for (int i2 = 0; i2 < listLJ.size(); i2++) {
                            C1282000jMB c1282000jMB = listLJ.get(i2);
                            if (c1282000jMB != null) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(", top");
                                sb6.append(i2);
                                sb6.append("thread:");
                                sb4.append(StringBuilderCache.release(sb6));
                                sb4.append(" name:");
                                sb4.append(c1282000jMB.LIZ);
                                sb4.append(" cpu_usage:");
                                sb4.append(Math.round((c1282000jMB.LJIILJJIL * 100.0d) * 1000.0d) / 1000.0d);
                                sb4.append("%}");
                            }
                        }
                    }
                    this.v.LIZIZ(sb4.toString());
                } else {
                    this.f3117t.start();
                    this.u = true;
                    this.v.LJII = SystemClock.elapsedRealtime();
                    C1282370jMm c1282370jMm6 = this.v;
                    c1282370jMm6.LJI = batteryLevel;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("not log cpu info when first stat after unplug, now level:");
                    sb7.append(this.v.LJI);
                    c1282370jMm6.LIZIZ(StringBuilderCache.release(sb7));
                }
                this.f3117t.getClass();
                this.v.LIZIZ("health stats null");
            }
            C1282370jMm c1282370jMm7 = this.v;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("log cost time:");
            sb8.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            c1282370jMm7.LIZIZ(StringBuilderCache.release(sb8));
            sendEmptyMessageDelayed(1, this.v.LIZ * 1000);
            return;
        }
        C1282370jMm c1282370jMm8 = this.v;
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("enter activity:");
        sb9.append(this.r);
        sb9.append(", scene:");
        sb9.append(this.s);
        c1282370jMm8.LIZIZ(StringBuilderCache.release(sb9));
    }

    @Override // X.InterfaceC20037813Lp
    public final void LIZJ(String str, String str2) {
        this.r = str;
        this.s = str2;
        sendEmptyMessage(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1282360jMl(C1282370jMm c1282370jMm, Looper looper) {
        super(looper);
        this.v = c1282370jMm;
        C1281970jM8 c1281970jM8 = new C1281970jM8();
        c1281970jM8.LIZJ = true;
        c1281970jM8.LJFF = true;
        this.f3117t = C1282060jMH.LIZIZ(c1282370jMm.LIZIZ, c1281970jM8);
    }
}

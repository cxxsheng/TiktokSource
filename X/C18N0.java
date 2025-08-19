package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;

/* renamed from: X.18N0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18N0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1GND a;
    public final /* synthetic */ C21315418Mz b;

    public C18N0(C1GND c1gnd, C21315418Mz c21315418Mz) {
        this.a = c1gnd;
        this.b = c21315418Mz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C21315418Mz c21315418Mz = this.b;
        if (c21315418Mz.LIZJ > 0) {
            if (c21315418Mz.LIZLLL > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("广告(");
                sb.append(this.b.LIZ);
                sb.append(") ");
                sb.append(this.b.LIZIZ);
                sb.append(" 监测异常, 应发 ");
                sb.append(this.b.LIZJ);
                sb.append(", 实发 ");
                sb.append(this.b.LIZLLL);
                sb.append('.');
                StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("广告(");
                sb2.append(this.b.LIZ);
                sb2.append(") ");
                sb2.append(this.b.LIZIZ);
                sb2.append(" 监测疑似少发, 未发现对应监测埋点.");
                StringBuilderCache.release(sb2);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("广告(");
            sb3.append(this.b.LIZ);
            sb3.append(") ");
            sb3.append(this.b.LIZIZ);
            sb3.append(" 监测疑似多发, 未发现对应广告埋点.");
            StringBuilderCache.release(sb3);
        }
        this.a.getClass();
        Set<AbstractC1033140csn> set = C21720319sk.LIZ;
    }
}

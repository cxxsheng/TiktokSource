package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ExecutorService;

/* renamed from: X.14wS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20469314wS {
    public final Context LIZ;
    public final C20469514wU LIZIZ;
    public final long LIZJ;
    public final InterfaceC444260HNl LIZLLL;
    public final ExecutorService LJ;
    public final String LJFF;
    public final InterfaceC20469014wP LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorV3Config{context=");
        sb.append(this.LIZ);
        sb.append(", appLogConfig=");
        sb.append(this.LIZIZ);
        sb.append(", eventReportInterval=");
        sb.append(this.LIZJ);
        sb.append(", networkClient=");
        sb.append(this.LIZLLL);
        sb.append(", executor=");
        sb.append(this.LJ);
        sb.append(", reportUrl='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20469314wS(C20469414wT c20469414wT) {
        this.LIZJ = 60000L;
        this.LIZ = c20469414wT.LIZ;
        this.LIZIZ = c20469414wT.LIZIZ;
        this.LIZJ = c20469414wT.LIZJ;
        this.LIZLLL = c20469414wT.LIZLLL;
        this.LJFF = c20469414wT.LJ;
        this.LJ = c20469414wT.LJFF;
        this.LJI = c20469414wT.LJI;
    }
}

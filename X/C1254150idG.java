package X;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0idG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254150idG {
    public volatile Map<String, ? extends Object> LIZ;
    public volatile Map<String, ? extends Object> LIZIZ;
    public volatile int LIZJ;
    public final RunnableC1254240idP LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final long LJI;

    public final int hashCode() {
        return this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{certId = ");
        sb.append(this.LJ);
        sb.append(", onceValid = ");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1254150idG) && Intrinsics.areEqual(this.LJ, ((C1254150idG) obj).LJ)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1254150idG(boolean z, String str, int i) {
        long j;
        z = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        this(str, z, j);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0idP, java.lang.Runnable] */
    public C1254150idG(String str, boolean z, long j) {
        this.LJ = str;
        this.LJFF = z;
        this.LJI = j;
        ?? r3 = new Runnable() { // from class: X.0idP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application application = C1254020id3.LIZ;
                C1254150idG c1254150idG = this.a;
                C1254630ie2 c1254630ie2 = C1254020id3.LJI;
                synchronized (c1254630ie2) {
                    c1254630ie2.remove(c1254150idG);
                }
            }
        };
        this.LIZLLL = r3;
        if (j > 0) {
            C305600Brf.LIZ(r3, j);
        }
    }
}

package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339031GaQ {
    public Context LIZ;
    public LifecycleOwner LIZIZ;
    public int LIZJ;
    public int LJFF;
    public boolean LJI;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public String LIZLLL = "alpha-play-thread";
    public int LJ = 10;
    public long LJII = 84;
    public long LJIIIIZZ = 125;

    public final C2339031GaQ LIZ() {
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = this.LIZ;
        c2339031GaQ.LIZIZ = this.LIZIZ;
        c2339031GaQ.LIZJ = this.LIZJ;
        c2339031GaQ.LIZLLL = this.LIZLLL;
        c2339031GaQ.LJ = this.LJ;
        c2339031GaQ.LJFF = this.LJFF;
        c2339031GaQ.LJI = this.LJI;
        c2339031GaQ.LJII = this.LJII;
        c2339031GaQ.LJIIIIZZ = this.LJIIIIZZ;
        c2339031GaQ.LJIIIZ = this.LJIIIZ;
        c2339031GaQ.LJIIJ = this.LJIIJ;
        c2339031GaQ.LJIIJJI = this.LJIIJJI;
        return c2339031GaQ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Configuration{lifecycleOwner=");
        sb.append(this.LIZIZ);
        sb.append(", alphaVideoViewType=");
        sb.append(this.LIZJ);
        sb.append(", threadName=");
        sb.append(this.LIZLLL);
        sb.append(", playThreadPriority=");
        sb.append(this.LJ);
        sb.append(", glThreadPriority=");
        sb.append(this.LJFF);
        sb.append(", requestRenderOpt=");
        sb.append(this.LJI);
        sb.append(", jankThreshold=");
        sb.append(this.LJII);
        sb.append(", bigJankThreshold=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableRenderMonitor=");
        sb.append(this.LJIIIZ);
        sb.append(", enableRendererWorkerThread=");
        sb.append(this.LJIIJ);
        sb.append(", enableElementEvent=");
        sb.append(this.LJIIJJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

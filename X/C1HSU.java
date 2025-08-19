package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.context.VideoContext;

/* renamed from: X.1HSU, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HSU {
    public long LIZIZ;
    public boolean LIZJ;
    public boolean LJ;
    public C1HT2 LJFF;
    public final VideoContext LJI;
    public long LIZ = 600000;
    public boolean LJII = true;
    public boolean LJIIIIZZ = true;
    public int LIZLLL = 1;

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewPaused ");
        sb.append(Integer.toHexString(hashCode()));
        StringBuilderCache.release(sb);
        LIZJ(2);
    }

    public C1HSU(VideoContext videoContext) {
        this.LJI = videoContext;
    }

    public final void LIZ(int i) {
        boolean z;
        int i2 = this.LIZLLL;
        if ((i2 & i) == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearStateBitFlag return. mStateBitFlags:");
            sb.append(this.LIZLLL);
            sb.append(", stateFlag:");
            sb.append(i);
            StringBuilderCache.release(sb);
            return;
        }
        this.LIZLLL = i2 & (~i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("clearStateBitFlag mStateBitFlags ");
        sb2.append(this.LIZLLL);
        sb2.append(" mIsWorking:");
        sb2.append(this.LJ);
        sb2.append(" mIsAutoPaused:");
        sb2.append(this.LIZJ);
        sb2.append(" ");
        sb2.append(Integer.toHexString(hashCode()));
        StringBuilderCache.release(sb2);
        if (this.LJ && this.LIZJ && this.LIZLLL == 0 && i != 0) {
            if (this.LIZIZ > 0 && System.currentTimeMillis() - this.LIZIZ > this.LIZ) {
                z = true;
            } else {
                z = false;
            }
            C1HT2 c1ht2 = this.LJFF;
            if (c1ht2 != null && c1ht2.onTryAutoResume(z)) {
                this.LIZJ = false;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("autoResumed ");
                sb3.append(Integer.toHexString(hashCode()));
                sb3.append(", isAutoResumeTimeout:");
                sb3.append(z);
                StringBuilderCache.release(sb3);
            }
            this.LIZJ = false;
        }
    }

    public final void LIZJ(int i) {
        C1HT2 c1ht2;
        int i2 = this.LIZLLL;
        if ((i2 & i) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStateBitFlag return. mStateBitFlags:");
            sb.append(this.LIZLLL);
            sb.append(", stateFlag:");
            sb.append(i);
            StringBuilderCache.release(sb);
            return;
        }
        this.LIZLLL = i2 | i;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setStateBitFlag mStateBitFlags ");
        sb2.append(this.LIZLLL);
        sb2.append(" mIsWorking:");
        sb2.append(this.LJ);
        sb2.append(" mIsAutoPaused:");
        sb2.append(this.LIZJ);
        sb2.append(" ");
        sb2.append(Integer.toHexString(hashCode()));
        StringBuilderCache.release(sb2);
        if (this.LJ && i != 0 && (c1ht2 = this.LJFF) != null && c1ht2.onTryAutoPause()) {
            this.LIZJ = true;
            this.LIZIZ = System.currentTimeMillis();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("autoPaused ");
            sb3.append(Integer.toHexString(hashCode()));
            StringBuilderCache.release(sb3);
        }
    }
}

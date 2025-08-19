package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0iwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266100iwX extends C1266070iwU {
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final long LJIILIIL;

    @Override // X.C1266070iwU
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fdTrackEnable=");
        sb.append(this.LJII);
        sb.append("\nwaterLine=");
        sb.append(this.LJIIJ);
        sb.append("\ndumpLine=");
        sb.append(this.LJIIJJI);
        sb.append("\nloopMonitorEnable=");
        sb.append(this.LJIIIIZZ);
        sb.append("\nmSleepTime=");
        sb.append(this.LJIILIIL);
        sb.append("\nmBacktraceLimit=");
        sb.append(this.LJIIL);
        sb.append("\ndebug=");
        sb.append(this.LJIIIZ);
        sb.append("\n");
        return StringBuilderCache.release(sb);
    }

    public C1266100iwX(int i, int i2, boolean z, int i3, long j) {
        super(21, 33, 2);
        this.LJIIJ = LivePhotoEditExperiments.DEFAULT;
        this.LJIIJJI = 1000;
        this.LJIIL = 10;
        this.LJIILIIL = 60000L;
        if (C1264610iu8.LIZIZ()) {
            this.LJII = true;
            this.LJIIIIZZ = true;
            this.LJIIJ = CameraPositionSearchWaitTime.DEFAULT;
            this.LJIIJJI = 400;
            this.LJIILIIL = 1000L;
            this.LJIIL = 10;
            this.LJIIIZ = true;
            return;
        }
        this.LJII = true;
        this.LJIIIIZZ = z;
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LJIILIIL = Math.max(1000L, j);
        this.LJIIL = i3;
    }
}

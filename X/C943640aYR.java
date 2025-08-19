package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttm.player.LoadControl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aYR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943640aYR extends LoadControl {
    public final int LIZ = 400;
    public final int LIZIZ = 800;
    public final int LIZJ = LivePhotoEditExperiments.DEFAULT;
    public final int LIZLLL = 5000;
    public final float LJ = 0.9f;
    public int LJFF;

    @Override // com.ss.ttm.player.LoadControl
    public final int onCodecStackSelected(int i) {
        return (i == 1 || i == 2) ? 0 : -1;
    }

    @Override // com.ss.ttm.player.LoadControl
    public final int onFilterStackSelected(int i) {
        return (i == 1 || i == 2) ? 0 : -1;
    }

    @Override // com.ss.ttm.player.LoadControl
    public final int onTrackSelected(int i) {
        return (i == 1 || i == 2) ? 0 : -1;
    }

    @Override // com.ss.ttm.player.LoadControl
    public final boolean shouldStartPlayback(long j, float f, boolean z) {
        if (z) {
            int i = this.LIZJ;
            long jMin = (long) Math.min(i + (this.LJFF * this.LJ * i), this.LIZLLL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needBufferedMs = ");
            sb.append(jMin);
            ALogger.d("ReplayPlayerLoadControl", StringBuilderCache.release(sb));
            if (j < jMin) {
                return false;
            }
            this.LJFF++;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" parameters:  sdp ");
            sb2.append(this.LIZ);
            sb2.append(" sdnp ");
            sb2.append(this.LIZIZ);
            sb2.append(" rdi ");
            sb2.append(this.LIZJ);
            sb2.append(" rdm ");
            sb2.append(this.LIZLLL);
            sb2.append(" rif ");
            sb2.append(this.LJ);
            sb2.append(" rit ");
            sb2.append(0);
            ALogger.d("ReplayPlayerLoadControl", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" buffer end:  rebuf count ");
            sb3.append(this.LJFF);
            sb3.append(", need buf ");
            sb3.append(jMin);
            sb3.append(", now buf ");
            sb3.append(j);
            ALogger.d("ReplayPlayerLoadControl", StringBuilderCache.release(sb3));
            return true;
        }
        Intrinsics.checkNotNull(null);
        throw null;
    }
}

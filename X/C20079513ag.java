package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;

/* renamed from: X.13ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20079513ag {
    public long LIZ = -1;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public long LJI = -1;
    public long LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public final /* synthetic */ SimplifyPlayerImpl LJIIJ;

    public final void LIZ() {
        if (this.LJFF == -1) {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            this.LJFF = jElapsedRealtimeNanos;
            if (jElapsedRealtimeNanos > 0) {
                long j = this.LJ;
                if (j > 0) {
                    this.LJII = jElapsedRealtimeNanos - j;
                    return;
                }
                long j2 = this.LIZLLL;
                if (j2 <= 0) {
                    return;
                }
                this.LJII = jElapsedRealtimeNanos - j2;
            }
        }
    }

    public C20079513ag(SimplifyPlayerImpl simplifyPlayerImpl) {
        this.LJIIJ = simplifyPlayerImpl;
    }
}

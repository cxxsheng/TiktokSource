package X;

import android.util.LruCache;
import com.ss.android.ugc.aweme.search.monitor.JankFrameData;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2380601I0x extends C1287700jVN {
    public final LruCache<C0URQ, Boolean> LJIJI;
    public boolean LJIJJ;
    public final int LJIJJLI;
    public final float LJIL;
    public final int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public float LJJII;
    public int LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public int LJJIJ;
    public long LJJIJIIJI;
    public final LinkedList<JankFrameData> LJJIJIIJIL;

    public final void LJI() {
        synchronized (this) {
            if (this.LJIJJ) {
                return;
            }
            this.LJIJJ = true;
            LJ();
        }
    }

    @Override // X.C1287700jVN
    public final void LIZ(long j) {
        if (j < 0) {
            return;
        }
        synchronized (this) {
            if (!this.LJIJJ) {
                return;
            }
            this.LJJIII++;
            float f = j;
            int iMin = Math.min((int) (f / this.LJIL), this.LJJ);
            this.LJJI += iMin + 1;
            if (iMin != 0) {
                if (iMin < 3) {
                    this.LJJIIJ++;
                } else if (iMin < 9) {
                    this.LJJIIJZLJL++;
                } else if (iMin < 25) {
                    this.LJJIIZ++;
                } else if (iMin < 48) {
                    this.LJJIIZI++;
                } else {
                    this.LJJIJ++;
                }
            }
            if (j > 50) {
                this.LJJII += f;
            }
            if (iMin >= 3) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.LJJIJIIJI = jCurrentTimeMillis;
                this.LJJIFFI += iMin;
                this.LJIJI.put(new C0URQ(j, jCurrentTimeMillis), Boolean.TRUE);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2380601I0x(String scene, LruCache<C0URQ, Boolean> recentJankRecord) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(recentJankRecord, "recentJankRecord");
        this.LJIJI = recentJankRecord;
        int i = C1289940jYz.LIZIZ;
        this.LJIJJLI = i;
        this.LJIL = C1289940jYz.LIZ;
        this.LJJ = i - 1;
        this.LJJIJIIJIL = new LinkedList<>();
    }
}

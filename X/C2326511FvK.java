package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326511FvK {
    public static final C2326521FvL LJFF = new C2326521FvL();
    public static final HashMap<Keva, C2326511FvK> LJI = new HashMap<>();
    public final Keva LIZ;
    public volatile long LIZIZ;
    public final long LIZJ;
    public long LIZLLL;
    public long LJ;

    public final long LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LJ;
        if (j > jCurrentTimeMillis) {
            long j2 = this.LIZIZ;
            Keva keva = this.LIZ;
            synchronized (this) {
                long j3 = (this.LIZIZ + 1) & 1023;
                Intrinsics.checkNotNullParameter(keva, "keva");
                keva.storeLong("commerce_key_snow_flake_change_time_num", j3);
                this.LIZIZ = j3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNewstmp incrementChangeTime lastStmp:");
            sb.append(j);
            sb.append(" curStmp:");
            sb.append(jCurrentTimeMillis);
            sb.append(" changeTime:");
            sb.append(j2);
            sb.append(" lastChangeTime:");
            sb.append(this.LIZIZ);
            C2324781FsX.LIZ("SnowFlake", StringBuilderCache.release(sb));
            this.LJ = jCurrentTimeMillis;
        }
        return System.currentTimeMillis();
    }

    public final synchronized long LIZIZ() {
        long jLIZ;
        LIZ();
        int i = 10;
        do {
            i--;
            jLIZ = LIZ();
            if (jLIZ >= this.LJ) {
                break;
            }
        } while (i > 0);
        if (jLIZ < this.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SnowFlake currStmp:");
            sb.append(jLIZ);
            sb.append(" lastStmp:");
            sb.append(this.LJ);
            sb.append(" Clock moved backwards.  Refusing to generate id");
            EnsureManager.ensureNotReachHere(new RuntimeException(StringBuilderCache.release(sb)));
        }
        if (jLIZ == this.LJ) {
            long j = (this.LIZLLL + 1) & 4095;
            this.LIZLLL = j;
            if (j == 0) {
                jLIZ = LIZ();
                while (jLIZ <= this.LJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getNextMill while mill: ");
                    sb2.append(jLIZ);
                    sb2.append(' ');
                    sb2.append(this.LJ);
                    C2324781FsX.LIZ("SnowFlake", StringBuilderCache.release(sb2));
                    jLIZ = LIZ();
                }
            }
        } else {
            this.LIZLLL = 0L;
        }
        this.LJ = jLIZ;
        return (((jLIZ - this.LIZJ) & 2199023255551L) << 12) | (this.LIZIZ << 53) | this.LIZLLL;
    }

    public C2326511FvK(Keva keva) {
        this.LIZ = keva;
        Intrinsics.checkNotNullParameter(keva, "keva");
        long j = keva.getLong("commerce_key_snow_flake", 0L);
        this.LIZJ = j;
        this.LJ = -1L;
        synchronized (this) {
            long j2 = keva.getLong("commerce_key_snow_flake_change_time_num", 0L);
            if (this.LIZIZ < j2) {
                this.LIZIZ = j2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init startStmp:");
        sb.append(j);
        sb.append(" sequence:");
        sb.append(this.LIZLLL);
        sb.append(" lastStmp:");
        sb.append(this.LJ);
        sb.append(" changeTime:");
        sb.append(this.LIZIZ);
        C2324781FsX.LIZ("SnowFlake", StringBuilderCache.release(sb));
    }
}

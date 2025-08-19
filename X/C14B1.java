package X;

import com.ss.android.ugc.aweme.player.queue.CacheReason;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import com.ss.android.ugc.aweme.player.queue.PreloadType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14B1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14B1 implements InterfaceC2195631Api {
    public final String LIZ;
    public final MediaQuality LIZIZ;
    public final MediaQuality LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final PreloadType LJFF;
    public final CacheReason LJI;
    public final double LJII;
    public final String LJIIIIZZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF, this.LJI, Double.valueOf(this.LJII), this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14B1) {
            return CheckNpe.checkEqual(((C14B1) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadedModel:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.InterfaceC2195631Api
    public final MediaQuality LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2195631Api
    public final long getCacheSize() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2195631Api
    public final String getKey() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2195631Api
    public final CacheReason getReason() {
        return this.LJI;
    }

    public C14B1(String key, MediaQuality selectQuality, MediaQuality cacheQuality, long j, long j2, PreloadType type, CacheReason reason, double d, String filePath) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(selectQuality, "selectQuality");
        Intrinsics.checkNotNullParameter(cacheQuality, "cacheQuality");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = key;
        this.LIZIZ = selectQuality;
        this.LIZJ = cacheQuality;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = type;
        this.LJI = reason;
        this.LJII = d;
        this.LJIIIIZZ = filePath;
    }
}

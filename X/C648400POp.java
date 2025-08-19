package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0POp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648400POp {
    public final String LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C648400POp) {
            return CheckNpe.checkEqual(((C648400POp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KaraokeMusicParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C648400POp(int i, String musicId, String lyricUrl, long j, boolean z) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(lyricUrl, "lyricUrl");
        this.LIZ = musicId;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = lyricUrl;
        this.LJ = i;
    }
}

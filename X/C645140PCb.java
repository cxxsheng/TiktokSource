package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645140PCb {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final C645130PCa LIZLLL;
    public final String LJ;

    public static C645140PCb LIZ(int i, long j, String musicId, C645130PCa extraData, String roomId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return new C645140PCb(i, j, musicId, extraData, roomId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C645140PCb)) {
            return false;
        }
        C645140PCb c645140PCb = (C645140PCb) obj;
        return this.LIZ == c645140PCb.LIZ && this.LIZIZ == c645140PCb.LIZIZ && Intrinsics.areEqual(this.LIZJ, c645140PCb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c645140PCb.LIZLLL) && Intrinsics.areEqual(this.LJ, c645140PCb.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        return ((((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public C645140PCb() {
        this(0, 0L, "", new C645130PCa(0), "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvSingStateData(singState=");
        sb.append(this.LIZ);
        sb.append(", singPlayProgress=");
        sb.append(this.LIZIZ);
        sb.append(", musicId='");
        sb.append(this.LIZJ);
        sb.append("', extraData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C645140PCb(int i, long j, String musicId, C645130PCa extraData, String roomId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = musicId;
        this.LIZLLL = extraData;
        this.LJ = roomId;
    }
}

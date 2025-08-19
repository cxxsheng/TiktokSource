package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C61, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C61 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final IRoom LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0C61)) {
            return false;
        }
        C0C61 c0c61 = (C0C61) obj;
        return this.LIZ == c0c61.LIZ && Intrinsics.areEqual(this.LIZIZ, c0c61.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0c61.LIZJ) && this.LIZLLL == c0c61.LIZLLL && this.LJ == c0c61.LJ && this.LJFF == c0c61.LJFF && Intrinsics.areEqual(this.LJI, c0c61.LJI);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        IRoom iRoom = this.LJI;
        return i3 + (iRoom == null ? 0 : iRoom.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackupSeiInfo[isFromBackup = ");
        sb.append(this.LIZ);
        sb.append(", backupSource = ");
        sb.append(this.LIZIZ);
        sb.append(", streamId = ");
        sb.append(this.LIZJ);
        sb.append(", backupPts = ");
        sb.append(this.LIZLLL);
        sb.append(", timeDiff = ");
        sb.append(this.LJFF);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C0C61(boolean z, String backupSource, long j, long j2, long j3, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(backupSource, "backupSource");
        this.LIZ = z;
        this.LIZIZ = backupSource;
        this.LIZJ = "";
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = j3;
        this.LJI = iRoom;
    }
}

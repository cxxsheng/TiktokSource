package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20991016yP {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public final Room LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Long.valueOf(this.LJI), this.LJII, Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20991016yP) {
            return CheckNpe.checkEqual(((C20991016yP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApplyParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20991016yP(int i, long j, long j2, int i2, String secToUserId, String toUserId, long j3, Room targetRoom, int i3, String clientAttachedInfo) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = secToUserId;
        this.LJFF = toUserId;
        this.LJI = j3;
        this.LJII = targetRoom;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = clientAttachedInfo;
    }
}

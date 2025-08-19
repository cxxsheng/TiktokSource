package X;

import com.bytedance.android.live.api.IImageModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642500sjd {
    public final int LIZ;
    public final IImageModel LIZIZ;
    public int LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final long LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, Long.valueOf(this.LJ), this.LJFF, Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1642500sjd) {
            return CheckNpe.checkEqual(((C1642500sjd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CrossRoomTrayData:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1642500sjd(int i, IImageModel icon, int i2, String toUserId, long j, String toRoomId, long j2) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toRoomId, "toRoomId");
        this.LIZ = i;
        this.LIZIZ = icon;
        this.LIZJ = i2;
        this.LIZLLL = toUserId;
        this.LJ = j;
        this.LJFF = toRoomId;
        this.LJI = j2;
    }
}

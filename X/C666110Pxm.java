package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666110Pxm {
    public final int LIZ;
    public final int LIZIZ;
    public final List<Integer> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C666110Pxm) {
            return CheckNpe.checkEqual(((C666110Pxm) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedViewRoomState:%s,%s,%s", LIZIZ());
    }

    public C666110Pxm(int i, int i2, List<Integer> playModes) {
        Intrinsics.checkNotNullParameter(playModes, "playModes");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = playModes;
    }

    public static C666110Pxm LIZ(C666110Pxm c666110Pxm, int i, int i2, List playModes, int i3) {
        if ((i3 & 1) != 0) {
            i = c666110Pxm.LIZ;
        }
        if ((i3 & 2) != 0) {
            i2 = c666110Pxm.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            playModes = c666110Pxm.LIZJ;
        }
        c666110Pxm.getClass();
        Intrinsics.checkNotNullParameter(playModes, "playModes");
        return new C666110Pxm(i, i2, playModes);
    }
}

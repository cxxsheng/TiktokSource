package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0slf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643760slf {
    public final IGift LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1643760slf) {
            return CheckNpe.checkEqual(((C1643760slf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RemindGiftModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1643760slf(IGift gift, int i, int i2) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        this.LIZ = gift;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = 1000000;
        this.LJ = 1000000;
        this.LJFF = -1L;
    }
}

package X;

import com.bytedance.bdp.app.miniapp.reader.ui.flip_container.FlipContainerType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Boj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220501Boj {
    public static final C2220501Boj LJ = new C2220501Boj(FlipContainerType.HORIZONTAL_SCROLL);
    public final FlipContainerType LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2220501Boj) {
            return CheckNpe.checkEqual(((C2220501Boj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlipContainerConfig:%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C2220501Boj(FlipContainerType flipContainerType) {
        this(flipContainerType, -1, 5, true);
    }

    public C2220501Boj(FlipContainerType type, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
    }

    public static C2220501Boj LIZ(C2220501Boj c2220501Boj, FlipContainerType type, int i, int i2) {
        int i3;
        if ((i2 & 1) != 0) {
            type = c2220501Boj.LIZ;
        }
        if ((i2 & 2) != 0) {
            i = c2220501Boj.LIZIZ;
        }
        boolean z = false;
        if ((i2 & 4) != 0) {
            i3 = c2220501Boj.LIZJ;
        } else {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            z = c2220501Boj.LIZLLL;
        }
        c2220501Boj.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        return new C2220501Boj(type, i, i3, z);
    }
}

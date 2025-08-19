package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JI2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JI2 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final List<String> LJ;
    public final int LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C0JI2() {
        this(false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JI2) {
            return CheckNpe.checkEqual(((C0JI2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LaunchScreenConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0JI2(boolean z, String str, int i, int i2, int i3) {
        ArrayList arrayList;
        int i4 = i2;
        int i5 = i;
        String str2 = str;
        boolean z2 = (i3 & 1) != 0 ? false : z;
        str2 = (i3 & 2) != 0 ? "" : str2;
        i5 = (i3 & 4) != 0 ? -1 : i5;
        i4 = (i3 & 8) != 0 ? 0 : i4;
        if ((i3 & 16) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        this(i5, i4, 0, str2, arrayList, z2);
    }

    public C0JI2(int i, int i2, int i3, String jumpUrl, List picUrl, boolean z) {
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(picUrl, "picUrl");
        this.LIZ = z;
        this.LIZIZ = jumpUrl;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = picUrl;
        this.LJFF = i3;
    }
}

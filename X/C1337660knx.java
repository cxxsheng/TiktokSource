package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0knx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337660knx {
    public final int LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public HashMap<String, String> LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1337660knx) {
            return CheckNpe.checkEqual(((C1337660knx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ControllerContext:%s,%s", LIZ());
    }

    public C1337660knx(int i, String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = i;
        this.LIZIZ = pageName;
    }
}

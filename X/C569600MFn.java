package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569600MFn {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C569600MFn) {
            return CheckNpe.checkEqual(((C569600MFn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShootCardText:%s,%s,%s", LIZ());
    }

    public C569600MFn() {
        this("", "", "");
    }

    public C569600MFn(String title, String desc, String bottomTips) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(bottomTips, "bottomTips");
        this.LIZ = title;
        this.LIZIZ = desc;
        this.LIZJ = bottomTips;
    }
}

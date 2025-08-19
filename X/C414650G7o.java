package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414650G7o {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C414650G7o() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C414650G7o) {
            return CheckNpe.checkEqual(((C414650G7o) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CurUserInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C414650G7o(int i) {
        this("", 0, 0);
    }

    public C414650G7o(String title, int i, int i2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}

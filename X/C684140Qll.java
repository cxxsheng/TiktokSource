package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684140Qll {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C684140Qll) {
            return CheckNpe.checkEqual(((C684140Qll) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CenterHintStruct:%s,%s", LIZ());
    }

    public C684140Qll(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
    }
}

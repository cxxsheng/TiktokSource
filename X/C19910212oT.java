package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19910212oT implements InterfaceC19910312oU {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19910212oT) {
            return CheckNpe.checkEqual(((C19910212oT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PackState$Patch:%s,%s", LIZ());
    }

    public C19910212oT(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = i;
    }
}

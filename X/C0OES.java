package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OES, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OES {
    public final String LIZ;
    public final int LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OES) {
            return CheckNpe.checkEqual(((C0OES) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiSearchTypeSelectStruct:%s,%s,%s", LIZ());
    }

    public C0OES() {
        this("", 0, false);
    }

    public C0OES(String text, int i, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}

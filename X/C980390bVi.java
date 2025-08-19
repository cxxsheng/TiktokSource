package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980390bVi {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C980390bVi) {
            return CheckNpe.checkEqual(((C980390bVi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalParam:%s,%s", LIZ());
    }

    public C980390bVi(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

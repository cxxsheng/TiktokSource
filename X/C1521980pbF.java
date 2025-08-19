package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0pbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521980pbF {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SessionInfo:%s", this.LIZ);
    }

    public C1521980pbF(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1521980pbF)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1521980pbF) obj).LIZ}, new Object[]{this.LIZ});
    }
}

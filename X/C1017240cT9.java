package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0cT9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017240cT9 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadResult:%s", this.LIZ);
    }

    public C1017240cT9(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1017240cT9)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1017240cT9) obj).LIZ}, new Object[]{this.LIZ});
    }
}

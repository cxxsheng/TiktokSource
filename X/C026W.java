package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.026W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C026W<T> {
    public C026Y<T> LIZ = null;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UrlPathTrie$WrapperNode:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C026W)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C026W) obj).LIZ}, new Object[]{this.LIZ});
    }
}

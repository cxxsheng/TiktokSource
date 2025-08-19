package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759030vla {
    public final String LIZ = "CreativeAIScriptManager";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreativeUtilsBridge$Input:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1759030vla)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1759030vla) obj).LIZ}, new Object[]{this.LIZ});
    }
}

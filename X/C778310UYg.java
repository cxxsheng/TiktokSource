package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.0UYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778310UYg {
    public final HashMap<String, String> LIZ;

    public C778310UYg() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveChannelRequestExtra:%s", this.LIZ);
    }

    public C778310UYg(Object obj) {
        this.LIZ = new HashMap<>();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778310UYg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C778310UYg) obj).LIZ}, new Object[]{this.LIZ});
    }
}

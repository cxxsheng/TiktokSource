package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0b0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960910b0I {
    public final List<C962010b24> LIZ;

    public C960910b0I() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyCatPreloadConfig$PreloadImage:%s", this.LIZ);
    }

    public C960910b0I(List<C962010b24> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960910b0I)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C960910b0I) obj).LIZ}, new Object[]{this.LIZ});
    }
}

package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775690UOe {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775690UOe) {
            return CheckNpe.checkEqual(((C775690UOe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupTitle:%s,%s", LIZ());
    }

    public C775690UOe(String title, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = i;
    }
}

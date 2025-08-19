package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827090WPw {
    public final List<String> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C827090WPw) {
            return CheckNpe.checkEqual(((C827090WPw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentPosition:%s,%s", LIZ());
    }

    public C827090WPw(List<String> supportTabs, boolean z) {
        Intrinsics.checkNotNullParameter(supportTabs, "supportTabs");
        this.LIZ = supportTabs;
        this.LIZIZ = z;
    }
}

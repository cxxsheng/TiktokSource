package X;

import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772480w7H {
    public final String LIZ;
    public final MomentTabState LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1772480w7H) {
            return CheckNpe.checkEqual(((C1772480w7H) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabWrapper:%s,%s", LIZ());
    }

    public C1772480w7H(String text, MomentTabState tab) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.LIZ = text;
        this.LIZIZ = tab;
    }
}

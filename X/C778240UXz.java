package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778240UXz implements State {
    public final boolean a;
    public final List<C413690G3w> b;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a), this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C778240UXz) {
            return CheckNpe.checkEqual(((C778240UXz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BirthdayWishesBottomCard2State:%s,%s", LIZ());
    }

    public C778240UXz() {
        this(false, new ArrayList());
    }

    public C778240UXz(boolean z, List<C413690G3w> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = z;
        this.b = data;
    }
}

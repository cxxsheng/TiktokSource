package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UU8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UU8 implements State {
    public final String a;

    public C0UU8() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConsultTitleState:%s", this.a);
    }

    public C0UU8(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UU8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UU8) obj).a}, new Object[]{this.a});
    }
}

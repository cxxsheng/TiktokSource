package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777130UTs implements State {
    public final String a;

    public C777130UTs() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveForgroundState:%s", this.a);
    }

    public C777130UTs(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777130UTs)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C777130UTs) obj).a}, new Object[]{this.a});
    }
}

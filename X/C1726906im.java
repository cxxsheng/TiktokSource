package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1726906im {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnInputSendParam:%s", this.LIZ);
    }

    public C1726906im(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.LIZ = input;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1726906im)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1726906im) obj).LIZ}, new Object[]{this.LIZ});
    }
}

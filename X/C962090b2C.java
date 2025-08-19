package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962090b2C {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2WatchOutFeedEvent:%s", this.LIZ);
    }

    public C962090b2C(String index) {
        Intrinsics.checkNotNullParameter(index, "index");
        this.LIZ = index;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962090b2C)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C962090b2C) obj).LIZ}, new Object[]{this.LIZ});
    }
}

package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916750zry {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DowngradeInfo:%s", this.LIZ);
    }

    public C1916750zry(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916750zry)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1916750zry) obj).LIZ}, new Object[]{this.LIZ});
    }
}

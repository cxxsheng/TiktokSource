package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920110zxO {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UIImageData:%s", this.LIZ);
    }

    public C1920110zxO(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920110zxO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1920110zxO) obj).LIZ}, new Object[]{this.LIZ});
    }
}

package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974310bLu {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Key:%s", this.LIZ);
    }

    public C974310bLu(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C974310bLu)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C974310bLu) obj).LIZ}, new Object[]{this.LIZ});
    }
}

package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233810i6S {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletCinemaFirstAppearEvent:%s", this.LIZ);
    }

    public C1233810i6S(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1233810i6S)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1233810i6S) obj).LIZ}, new Object[]{this.LIZ});
    }
}

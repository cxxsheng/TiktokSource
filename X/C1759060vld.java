package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759060vld {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DisExposureItem:%s", this.LIZ);
    }

    public C1759060vld(String callbackJSFunction) {
        Intrinsics.checkNotNullParameter(callbackJSFunction, "callbackJSFunction");
        this.LIZ = callbackJSFunction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1759060vld)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1759060vld) obj).LIZ}, new Object[]{this.LIZ});
    }
}

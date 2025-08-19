package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759050vlc {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759050vlc) {
            return CheckNpe.checkEqual(((C1759050vlc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExposureItem:%s,%s", LIZ());
    }

    public C1759050vlc(String callbackJSFunction, int i) {
        Intrinsics.checkNotNullParameter(callbackJSFunction, "callbackJSFunction");
        this.LIZ = callbackJSFunction;
        this.LIZIZ = i;
    }
}

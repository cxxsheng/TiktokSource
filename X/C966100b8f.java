package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966100b8f {
    public final boolean LIZ;
    public final Map<String, String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966100b8f) {
            return CheckNpe.checkEqual(((C966100b8f) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StartLiveViewModel$StarGraphArgs:%s,%s", LIZJ());
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C966100b8f(boolean z, Map<String, String> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = z;
        this.LIZIZ = args;
    }
}

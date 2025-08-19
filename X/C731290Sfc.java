package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731290Sfc {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function0<Integer> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C731290Sfc) {
            return CheckNpe.checkEqual(((C731290Sfc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IWindowLifecycleListener$WindowData:%s,%s,%s,%s", LIZ());
    }

    public C731290Sfc(int i, String fileUri, String uuid, Function0<Integer> duration) {
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.LIZ = i;
        this.LIZIZ = fileUri;
        this.LIZJ = uuid;
        this.LIZLLL = duration;
    }
}

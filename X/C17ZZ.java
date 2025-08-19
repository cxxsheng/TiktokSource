package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Single;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ZZ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZZ extends AbstractC21092117Zc {
    public final Single<C17RU> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharerStatus$Creating:%s", this.LIZ);
    }

    public C17ZZ(Single<C17RU> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17ZZ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C17ZZ) obj).LIZ}, new Object[]{this.LIZ});
    }
}

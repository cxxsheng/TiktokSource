package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376450loW extends AbstractC1376490loa {
    public final Throwable LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIEnhanceEffectResult$Error:%s", this.LIZ);
    }

    public C1376450loW(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZ = throwable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376450loW)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1376450loW) obj).LIZ}, new Object[]{this.LIZ});
    }
}

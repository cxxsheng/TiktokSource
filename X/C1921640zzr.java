package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921640zzr {
    public final List<InterfaceC2186311Aag> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileUserEffects:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1921640zzr(List<? extends InterfaceC2186311Aag> effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1921640zzr)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1921640zzr) obj).LIZ}, new Object[]{this.LIZ});
    }
}

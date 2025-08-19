package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08g9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2220208g9 {
    public final Effect LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2220208g9) {
            return CheckNpe.checkEqual(((C2220208g9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewTextTemplateAdapter$UIEffect:%s,%s,%s", LIZ());
    }

    public C2220208g9(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
        this.LIZIZ = 0;
        this.LIZJ = z;
    }
}

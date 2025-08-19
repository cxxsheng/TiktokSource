package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431710Gpa {
    public final Effect LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C431710Gpa) {
            return CheckNpe.checkEqual(((C431710Gpa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectPreloadModel:%s,%s,%s", LIZ());
    }

    public C431710Gpa(Effect effect, int i, long j) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
        this.LIZIZ = i;
        this.LIZJ = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C431710Gpa(Effect effect, int i, int i2) {
        long j;
        i = (i2 & 2) != 0 ? -1 : i;
        if ((i2 & 4) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        this(effect, i, j);
    }
}

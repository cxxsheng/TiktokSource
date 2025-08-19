package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883320YeF {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public /* synthetic */ C883320YeF() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C883320YeF) {
            return CheckNpe.checkEqual(((C883320YeF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAutoPlayController:%s,%s,%s", LIZ());
    }

    public C883320YeF(int i, String trigger, int i2) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = i;
        this.LIZIZ = trigger;
        this.LIZJ = i2;
    }
}

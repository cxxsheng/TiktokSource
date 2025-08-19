package X;

import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787780UoX<T extends IAbility> {
    public final WeakReference<T> LIZ;
    public final WeakReference<T> LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C787780UoX) {
            return CheckNpe.checkEqual(((C787780UoX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbilityChangeEvent:%s,%s,%s", LIZ());
    }

    public C787780UoX(WeakReference<T> ability, WeakReference<T> oldAbility, int i) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(oldAbility, "oldAbility");
        this.LIZ = ability;
        this.LIZIZ = oldAbility;
        this.LIZJ = i;
    }
}

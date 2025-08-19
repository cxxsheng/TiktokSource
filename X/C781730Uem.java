package X;

import android.text.style.CharacterStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781730Uem<T extends CharacterStyle> {
    public final int LIZ;
    public final Class<T> LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781730Uem) {
            return CheckNpe.checkEqual(((C781730Uem) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrioritySpan:%s,%s,%s", LIZ());
    }

    public C781730Uem(int i, int i2, Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = i;
        this.LIZIZ = clazz;
        this.LIZJ = i2;
    }
}

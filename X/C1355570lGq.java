package X;

import android.text.Spanned;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355570lGq {
    public final Spanned LIZ;
    public final Spanned LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1355570lGq) {
            return CheckNpe.checkEqual(((C1355570lGq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SpannedExtendData:%s,%s,%s", LIZ());
    }

    public C1355570lGq(Spanned first, Spanned second, int i) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.LIZ = first;
        this.LIZIZ = second;
        this.LIZJ = i;
    }
}

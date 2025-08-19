package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797200V8x implements C0V3H {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C797200V8x) {
            return CheckNpe.checkEqual(((C797200V8x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountOverseaOtherLoginSectionItemUIState:%s,%s", LIZ());
    }

    public C797200V8x(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = i;
        this.LIZIZ = text;
    }
}

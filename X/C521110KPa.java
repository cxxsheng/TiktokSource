package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521110KPa {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C521110KPa) {
            return CheckNpe.checkEqual(((C521110KPa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoEmojiUselessKeywordEntity:%s,%s", LIZ());
    }

    public C521110KPa() {
        this("", 0L);
    }

    public C521110KPa(String keyword, long j) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
        this.LIZIZ = j;
    }
}

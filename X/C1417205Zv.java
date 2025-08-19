package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1417205Zv {
    public String LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1417205Zv) {
            return CheckNpe.checkEqual(((C1417205Zv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplyTextData:%s,%s", LIZ());
    }

    public C1417205Zv(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = z;
    }
}

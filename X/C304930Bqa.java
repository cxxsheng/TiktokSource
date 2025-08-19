package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304930Bqa {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C304930Bqa) {
            return CheckNpe.checkEqual(((C304930Bqa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPlatformPopupInfo:%s,%s,%s", LIZ());
    }

    public C304930Bqa(String text, long j, int i, int i2) {
        j = (i2 & 2) != 0 ? 5000L : j;
        i = (i2 & 4) != 0 ? 1 : i;
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}

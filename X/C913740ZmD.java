package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913740ZmD {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C913740ZmD) {
            return CheckNpe.checkEqual(((C913740ZmD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NlpRecognizeRequest:%s,%s", LIZ());
    }

    public C913740ZmD(String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = i;
    }
}

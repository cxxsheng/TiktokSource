package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038530d1U implements InterfaceC961310b0w {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1038530d1U) {
            return CheckNpe.checkEqual(((C1038530d1U) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPState:%s,%s", LIZ());
    }

    public C1038530d1U(String ipText, int i) {
        Intrinsics.checkNotNullParameter(ipText, "ipText");
        this.LIZ = ipText;
        this.LIZIZ = i;
    }
}

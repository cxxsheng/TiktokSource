package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797630VAo implements C0V3H {
    public final String LIZ;
    public final int LIZIZ;

    public C797630VAo() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C797630VAo) {
            return CheckNpe.checkEqual(((C797630VAo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountErrorUIState:%s,%s", LIZ());
    }

    public /* synthetic */ C797630VAo(int i) {
        this("", 8);
    }

    public C797630VAo(String errorMsg, int i) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = errorMsg;
        this.LIZIZ = i;
    }
}

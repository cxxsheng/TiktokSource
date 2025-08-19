package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758220vkH {
    public final String LIZ;
    public final long LIZIZ;

    public C1758220vkH() {
        this(0L, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758220vkH) {
            return CheckNpe.checkEqual(((C1758220vkH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActivationDialogModel:%s,%s", LIZ());
    }

    public C1758220vkH(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1758220vkH(long j, int i) {
        String str;
        if ((i & 1) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(str, (i & 2) != 0 ? 0L : j);
    }
}

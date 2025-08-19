package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2004607mT {
    public final WeakReference<Object> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2004607mT) {
            return CheckNpe.checkEqual(((C2004607mT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanPopoverWraper:%s,%s", LIZ());
    }

    public C2004607mT(WeakReference<Object> popover, int i) {
        Intrinsics.checkNotNullParameter(popover, "popover");
        this.LIZ = popover;
        this.LIZIZ = i;
    }
}

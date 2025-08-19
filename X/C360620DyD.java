package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360620DyD {
    public final Function0<Boolean> LIZ;
    public final Function0<Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C360620DyD) {
            return CheckNpe.checkEqual(((C360620DyD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECMallFeedStickyConfig:%s,%s", LIZ());
    }

    public C360620DyD(Function0<Boolean> needSticky, Function0<Unit> doSticky) {
        Intrinsics.checkNotNullParameter(needSticky, "needSticky");
        Intrinsics.checkNotNullParameter(doSticky, "doSticky");
        this.LIZ = needSticky;
        this.LIZIZ = doSticky;
    }
}

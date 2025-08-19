package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730510SeM {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C730510SeM) {
            return CheckNpe.checkEqual(((C730510SeM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterRootAction:%s,%s", LIZ());
    }

    public C730510SeM(Function0<Unit> onConfirmCancel, Function0<Unit> onEnterStart) {
        Intrinsics.checkNotNullParameter(onConfirmCancel, "onConfirmCancel");
        Intrinsics.checkNotNullParameter(onEnterStart, "onEnterStart");
        this.LIZ = onConfirmCancel;
        this.LIZIZ = onEnterStart;
    }
}

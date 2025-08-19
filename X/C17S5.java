package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17S5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17S5 extends C17SA implements C17SD {
    public final C17SF LIZ;
    public final Function0<Unit> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17S5) {
            return CheckNpe.checkEqual(((C17S5) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPacketViewModel$ViewState$Empty:%s,%s", LIZIZ());
    }

    @Override // X.C17SD
    public final C17SF LIZ() {
        return this.LIZ;
    }

    public C17S5(C17SF packet, Function0<Unit> onAnimFinish) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        Intrinsics.checkNotNullParameter(onAnimFinish, "onAnimFinish");
        this.LIZ = packet;
        this.LIZIZ = onAnimFinish;
    }
}

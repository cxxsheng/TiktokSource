package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853020yDB implements InterfaceC1853090yDI, InterfaceC1788980wXt {
    public final InterfaceC1853090yDI LIZ;

    @Override // X.InterfaceC1853090yDI
    public final void onChanged() {
        this.LIZ.onChanged();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ColorRingChangeListenerProxyKt$unwrap$ColorRingChangeListenerInternal:%s", this.LIZ);
    }

    public C1853020yDB(InterfaceC1853090yDI real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1853020yDB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1853020yDB) obj).LIZ}, new Object[]{this.LIZ});
    }
}

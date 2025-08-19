package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19388610mX implements C0VYM, InterfaceC19388810mZ {
    public final InterfaceC19388810mZ LIZ;

    @Override // X.C0VYM
    public final void onInitComplete() {
        this.LIZ.onInitComplete();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountUserChangeListenerProxyKt$unwrap$TokenInitListenerInternal:%s", this.LIZ);
    }

    public C19388610mX(InterfaceC19388810mZ real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19388610mX)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19388610mX) obj).LIZ}, new Object[]{this.LIZ});
    }
}

package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ci0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241811Ci0 implements InterfaceC2241831Ci2, InterfaceC2241821Ci1 {
    public final InterfaceC2241821Ci1 LIZ;

    @Override // X.InterfaceC2241831Ci2
    public final View getContentView() {
        return this.LIZ.getContentView();
    }

    @Override // X.InterfaceC2241831Ci2
    public final void onHide() {
        this.LIZ.onHide();
    }

    @Override // X.InterfaceC2241831Ci2
    public final void onShow() {
        this.LIZ.onShow();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloaterHostProxyKt$unwrap$FloaterViewInternal:%s", this.LIZ);
    }

    public C2241811Ci0(InterfaceC2241821Ci1 real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2241811Ci0)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2241811Ci0) obj).LIZ}, new Object[]{this.LIZ});
    }
}

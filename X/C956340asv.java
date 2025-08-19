package X;

import android.view.View;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use IDSLComponent")
/* renamed from: X.0asv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956340asv implements InterfaceC956240asl {
    public final View LIZ;

    @Override // X.InterfaceC956240asl
    public final void LIZ(C956350asw c956350asw) {
    }

    @Override // X.InterfaceC956240asl
    public final void LIZIZ(AbstractC2323771Fqu lifeType, boolean z) {
        Intrinsics.checkNotNullParameter(lifeType, "lifeType");
    }

    @Override // X.InterfaceC956240asl
    public final void LIZJ(int i, String str, Map map) {
    }

    @Override // X.InterfaceC956240asl
    public final void release() {
    }

    @Override // X.InterfaceC956240asl
    public final View getView() {
        return this.LIZ;
    }

    public C956340asv(View mView) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.LIZ = mView;
    }
}

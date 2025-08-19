package X;

import android.view.View;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892080YsN implements InterfaceC861170Xjc {
    public AbstractC892220Ysb LIZ = new C892190YsY(0, 0, false, 63);

    @Override // X.InterfaceC861170Xjc
    public final void LIZJ(Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC861170Xjc
    public final void LIZLLL(Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC861170Xjc
    public final AbstractC892220Ysb LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC861170Xjc
    public final InterfaceC861180Xjd LIZIZ() {
        return new InterfaceC861180Xjd() { // from class: X.0Ysd
            @Override // X.InterfaceC861180Xjd
            public final void LIZ(View targetView) {
                Intrinsics.checkNotNullParameter(targetView, "targetView");
            }
        };
    }
}

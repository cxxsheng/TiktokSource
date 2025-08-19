package X;

import android.view.View;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C892200YsZ implements InterfaceC861170Xjc {
    public final C892230Ysc LIZ = new InterfaceC861180Xjd() { // from class: X.0Ysc
        @Override // X.InterfaceC861180Xjd
        public final void LIZ(View targetView) {
            Intrinsics.checkNotNullParameter(targetView, "targetView");
        }
    };
    public AbstractC892220Ysb LIZIZ = new C892190YsY(0, 0, false, 63);

    @Override // X.InterfaceC861170Xjc
    public final void LIZJ(Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC861170Xjc
    public final void LIZLLL(Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC861170Xjc
    public AbstractC892220Ysb LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC861170Xjc
    public final InterfaceC861180Xjd LIZIZ() {
        return this.LIZ;
    }

    public void LJ(AbstractC892220Ysb abstractC892220Ysb) {
        Intrinsics.checkNotNullParameter(abstractC892220Ysb, "<set-?>");
        this.LIZIZ = abstractC892220Ysb;
    }
}

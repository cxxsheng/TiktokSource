package X;

import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17B4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B4 {
    public final FrameLayout LIZ;
    public final C21029617Bb LIZIZ = new C21029617Bb();
    public View LIZJ;

    public C17B4(FrameLayout frameLayout) {
        this.LIZ = frameLayout;
    }

    public final void LIZ(C17CK layoutState) {
        C21029717Bc c21029717Bc;
        C21033417Cn c21033417Cn;
        Integer num;
        View view;
        Intrinsics.checkNotNullParameter(layoutState, "layoutState");
        Boolean bool = layoutState.LIZ;
        if (bool != null) {
            bool.booleanValue();
            C17DX c17dx = layoutState.LJFF;
            if (c17dx != null && (c21029717Bc = c17dx.LIZIZ) != null && (c21033417Cn = layoutState.LIZLLL) != null && (num = c21033417Cn.LIZIZ) != null) {
                int iIntValue = num.intValue();
                C21030317Bi c21030317Bi = layoutState.LIZIZ;
                if (c21030317Bi != null) {
                    int i = c21030317Bi.LJ;
                    int i2 = c21030317Bi.LJFF;
                    this.LIZIZ.getClass();
                    C21030117Bg c21030117BgLIZ = C21029617Bb.LIZ(c21029717Bc, iIntValue, i, i2);
                    if (c21030117BgLIZ == null || (view = this.LIZJ) == null) {
                        return;
                    }
                    C17B5.LIZIZ(view, c21030117BgLIZ);
                }
            }
        }
    }
}

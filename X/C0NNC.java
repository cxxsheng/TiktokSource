package X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNC extends C0NNB {
    public C0NN9 a = null;

    @Override // X.C0NN9
    public final void LJJIJ() {
        C0NN9 c0nn9 = this.a;
        if (c0nn9 != null) {
            c0nn9.pausePlay();
        }
    }

    @Override // X.C0NN9
    public final void LJJJLL() {
        C0NN9 c0nn9 = this.a;
        if (c0nn9 != null) {
            c0nn9.LIZLLL();
        }
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() {
        C0NN9 c0nn9 = this.a;
        if (c0nn9 != null) {
            c0nn9.stopPlay();
        }
    }

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        C0NN9 c0nn9 = this.a;
        if (c0nn9 != null) {
            return c0nn9.LJLL();
        }
        return null;
    }

    @Override // X.C0NN9
    public final boolean isPlaying() {
        Boolean boolValueOf;
        C0NN9 c0nn9 = this.a;
        if (c0nn9 != null) {
            boolValueOf = Boolean.valueOf(c0nn9.isPlaying());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        C0NN9 c0nn9 = this.a;
        if (c0nn9 != null) {
            c0nn9.U1(c0nn8);
        }
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        ArrayList arrayList = new ArrayList();
        C0NNE.LIZ(visibleArea, this.a, arrayList);
        return arrayList;
    }
}

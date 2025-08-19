package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mCZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391360mCZ implements InterfaceC1391350mCY {
    public final /* synthetic */ C1391080mC7 LIZ;

    @Override // X.InterfaceC1391350mCY
    public final void LIZJ() {
        this.LIZ.LIZLLL.LIZJ.LIZJ();
    }

    @Override // X.InterfaceC1391350mCY
    public final void LJ() {
        this.LIZ.LIZLLL.LIZJ.LJ();
    }

    @Override // X.InterfaceC1391350mCY
    public final void LIZIZ() {
        C1391680mD5 c1391680mD5;
        this.LIZ.LIZLLL.LIZJ.LIZIZ();
        C1391080mC7 c1391080mC7 = this.LIZ;
        if (Intrinsics.areEqual(c1391080mC7.LJIIJJI, C1391470mCk.LIZ) && (c1391680mD5 = c1391080mC7.LJIIL) != null) {
            c1391080mC7.LJ(c1391680mD5, false);
        }
    }

    @Override // X.InterfaceC1391350mCY
    public final void LIZLLL() {
        C1391080mC7 c1391080mC7 = this.LIZ;
        if (c1391080mC7.LJIIZILJ) {
            return;
        }
        Context context = c1391080mC7.LIZ.getContext();
        final C1391080mC7 c1391080mC72 = this.LIZ;
        Intrinsics.areEqual(c1391080mC72.LJIIJJI, C1391480mCl.LIZ);
        Intrinsics.checkNotNull(context);
        C1391410mCe c1391410mCe = new C1391410mCe(context);
        String string = context.getString(R.string.__res_0x7f1113d6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1391410mCe.LIZIZ = string;
        String msg = context.getString(R.string.__res_0x7f1113d1);
        Intrinsics.checkNotNull(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        c1391410mCe.LIZJ = msg;
        String string2 = context.getString(R.string.__res_0x7f1113d2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c1391410mCe.LIZLLL = string2;
        String string3 = context.getString(R.string.__res_0x7f1113d3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c1391410mCe.LJ = string3;
        c1391410mCe.LJFF = new InterfaceC290630BKo() { // from class: X.0mCc
            @Override // X.InterfaceC290630BKo
            public final void LIZ() {
                if (Intrinsics.areEqual(c1391080mC72.LJIIJJI, C1391490mCm.LIZ)) {
                    this.LIZJ();
                } else {
                    if (!Intrinsics.areEqual(c1391080mC72.LJIIJJI, C1391480mCl.LIZ)) {
                        return;
                    }
                    c1391080mC72.getClass();
                }
            }
        };
        c1391410mCe.LJI = new InterfaceC290620BKn() { // from class: X.0mCi
            @Override // X.InterfaceC290620BKn
            public final void LIZIZ() {
                this.LIZ.LJ();
            }
        };
        c1391080mC72.LIZJ.LJ.LIZ(c1391410mCe);
        this.LIZ.LIZLLL.LIZJ.LIZLLL();
    }

    public C1391360mCZ(C1391080mC7 c1391080mC7) {
        this.LIZ = c1391080mC7;
    }

    @Override // X.InterfaceC1391350mCY
    public final void LIZ(C1391680mD5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LIZLLL.LIZJ.LIZ(data);
        if (this.LIZ.LIZJ.LJI) {
            C1391630mD0.LJIIIZ(data);
        }
        this.LIZ.LJ(data, false);
    }
}

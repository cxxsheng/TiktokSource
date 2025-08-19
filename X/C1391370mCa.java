package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391370mCa implements InterfaceC1391350mCY {
    public final /* synthetic */ C1391090mC8 LIZ;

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
        C1391090mC8 c1391090mC8 = this.LIZ;
        if (Intrinsics.areEqual(c1391090mC8.LJIIIIZZ, C1391500mCn.LIZ) && (c1391680mD5 = c1391090mC8.LJIIIZ) != null) {
            c1391090mC8.LJ(c1391680mD5, false);
        }
    }

    @Override // X.InterfaceC1391350mCY
    public final void LIZLLL() {
        C1391090mC8 c1391090mC8 = this.LIZ;
        if (c1391090mC8.LJIILIIL) {
            return;
        }
        Context context = c1391090mC8.LIZ.getContext();
        final C1391090mC8 c1391090mC82 = this.LIZ;
        Intrinsics.areEqual(c1391090mC82.LJIIIIZZ, C1391510mCo.LIZ);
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
        c1391410mCe.LJFF = new InterfaceC290630BKo() { // from class: X.0mCd
            @Override // X.InterfaceC290630BKo
            public final void LIZ() {
                if (Intrinsics.areEqual(c1391090mC82.LJIIIIZZ, C1391520mCp.LIZ)) {
                    this.LIZJ();
                } else {
                    if (!Intrinsics.areEqual(c1391090mC82.LJIIIIZZ, C1391510mCo.LIZ)) {
                        return;
                    }
                    c1391090mC82.getClass();
                }
            }
        };
        c1391410mCe.LJI = new InterfaceC290620BKn() { // from class: X.0mCj
            @Override // X.InterfaceC290620BKn
            public final void LIZIZ() {
                this.LIZ.LJ();
            }
        };
        c1391090mC82.LIZJ.LJ.LIZ(c1391410mCe);
        this.LIZ.LIZLLL.LIZJ.LIZLLL();
    }

    public C1391370mCa(C1391090mC8 c1391090mC8) {
        this.LIZ = c1391090mC8;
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

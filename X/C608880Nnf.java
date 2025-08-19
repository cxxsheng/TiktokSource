package X;

import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;

/* renamed from: X.0Nnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608880Nnf extends C0NPE {
    public static final /* synthetic */ int k = 0;
    public final C608970Nno j;

    @Override // X.C0NPE
    public final WindowV2ProductItemVO LIZIZ() {
        return this.j;
    }

    @Override // X.C0NPE
    public final void LIZJ() {
        C606080Nj9 c606080Nj9;
        Integer num = this.c;
        if (num != null) {
            int iIntValue = num.intValue();
            C608970Nno c608970Nno = this.j;
            if (c608970Nno != null && (c606080Nj9 = c608970Nno.C) != null) {
                C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
                c606080Nj9.LIZIZ(C608240Nmd.LJJIII, Integer.valueOf(iIntValue));
            }
        }
    }

    public C608880Nnf(C608970Nno c608970Nno) {
        super(307);
        this.j = c608970Nno;
        C606080Nj9 c606080Nj9 = c608970Nno.C;
        if (c606080Nj9 != null) {
            c606080Nj9.LIZIZ(C608240Nmd.LJFF, 307);
        }
    }
}

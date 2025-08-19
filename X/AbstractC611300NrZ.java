package X;

import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;

/* renamed from: X.0NrZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC611300NrZ extends C0NPE {
    public final C613200Nud j;
    public final WindowV2ProductItemVO k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f1895m;

    @Override // X.C0NPE
    public final String LIZ() {
        WindowV2ProductItemVO windowV2ProductItemVO = this.k;
        if (windowV2ProductItemVO != null) {
            return windowV2ProductItemVO.a;
        }
        return null;
    }

    public AbstractC611300NrZ(C613200Nud c613200Nud, C611590Ns2 c611590Ns2, boolean z, boolean z2, int i) {
        C606080Nj9 c606080Nj9;
        super(i);
        this.j = c613200Nud;
        this.k = c611590Ns2;
        this.l = z;
        this.f1895m = z2;
        if (c611590Ns2 != null && (c606080Nj9 = c611590Ns2.C) != null) {
            c606080Nj9.LIZIZ(C608240Nmd.LJFF, Integer.valueOf((-1073741825) & i));
        }
    }
}

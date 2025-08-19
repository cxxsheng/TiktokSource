package X;

import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607700Nll extends C0NPE {
    public static final /* synthetic */ int k = 0;
    public final C611590Ns2 j;

    @Override // X.C0NPE
    public final WindowV2ProductItemVO LIZIZ() {
        return this.j;
    }

    @Override // X.C0NPE
    public final String LIZ() {
        return this.j.a;
    }

    @Override // X.C0NPE
    public final void LIZJ() {
        C606080Nj9 c606080Nj9;
        Integer num = this.c;
        if (num != null) {
            int iIntValue = num.intValue();
            C611590Ns2 c611590Ns2 = this.j;
            if (c611590Ns2 != null && (c606080Nj9 = c611590Ns2.C) != null) {
                C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
                c606080Nj9.LIZIZ(C608240Nmd.LJJIII, Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C607700Nll(C611590Ns2 item) {
        super(101);
        Intrinsics.checkNotNullParameter(item, "item");
        this.j = item;
        item.C.LIZIZ(C608240Nmd.LJFF, 101);
    }
}

package X;

import android.view.View;

/* renamed from: X.19Z1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19Z1 extends AbstractC21601119Yw {
    public C21586219Td i;

    @Override // X.AbstractC21601119Yw, X.C1330400kcF
    /* renamed from: LJIJI */
    public final void onChanged(C09BC c09bc) {
        this.i.onChanged(c09bc);
    }

    @Override // X.AbstractC21601119Yw
    public final AbstractC21601019Yv LJIJJLI(View view) {
        C21586219Td c21586219Td = new C21586219Td(view);
        this.i = c21586219Td;
        return c21586219Td;
    }

    @Override // X.AbstractC21601119Yw, X.C1330400kcF, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }
}

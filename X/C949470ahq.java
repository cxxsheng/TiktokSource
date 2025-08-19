package X;

import com.relax.relaxframework.RelaxInstance;
import com.relax.relaxframework.RxAttributedElementImpl;
import com.relax.relaxframework.RxElementTagName;
import com.relax.relaxframework.ViewPagerSetTabParams;

/* renamed from: X.0ahq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949470ahq extends RxAttributedElementImpl implements InterfaceC948610agS {
    /* JADX WARN: Illegal instructions before constructor call */
    public C949470ahq() {
        RxElementTagName rxElementTagName = RxElementTagName.ViewPager;
        RelaxInstance.Companion.getClass();
        super(rxElementTagName, RelaxInstance.currentInstance.getRendererFunction().LJJJJ());
    }

    @Override // X.InterfaceC948630agU
    public final void LIZIZ(int i) {
        LIZLLL(new ViewPagerSetTabParams(i, true), null, "selectTab");
    }
}

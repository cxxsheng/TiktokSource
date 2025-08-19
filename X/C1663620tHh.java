package X;

import com.bytedance.android.horizon.base.model.HorizonStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663620tHh implements InterfaceC1662780tGL {
    public final List<InterfaceC1662780tGL> a;

    @Override // X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        Iterator<InterfaceC1662780tGL> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onViewHolderUnSelected();
        }
    }

    public C1663620tHh(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.a = new ArrayList();
    }

    public final void LIZ(InterfaceC1662780tGL presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        ((ArrayList) this.a).add(presenter);
    }

    @Override // X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1663700tHp) it.next()).LIZLLL(z);
        }
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        Iterator<InterfaceC1662780tGL> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPageScrollStateChanged(i);
        }
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        Iterator<InterfaceC1662780tGL> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPageSelected(i);
        }
    }

    @Override // X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        Iterator<InterfaceC1662780tGL> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onViewHolderSelected(i);
        }
    }

    @Override // X.InterfaceC1663700tHp
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<InterfaceC1662780tGL> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(data, i);
        }
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        Iterator<InterfaceC1662780tGL> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPageScrolled(i, f, i2);
        }
    }
}

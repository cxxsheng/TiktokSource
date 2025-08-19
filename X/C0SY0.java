package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0SY0, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0SY0 implements C0SY4 {
    public final /* synthetic */ C727230SXu LIZ;

    @Override // X.C0SY4
    public final void onDismiss() {
        Iterator it = ((ArrayList) this.LIZ.l).iterator();
        while (it.hasNext()) {
            ((C0SY4) it.next()).onDismiss();
        }
    }

    @Override // X.C0SY4
    public final void onShow() {
        Iterator it = ((ArrayList) this.LIZ.l).iterator();
        while (it.hasNext()) {
            ((C0SY4) it.next()).onShow();
        }
    }

    public C0SY0(C727230SXu c727230SXu) {
        this.LIZ = c727230SXu;
    }

    @Override // X.C0SY4
    public final void LIZ(FilterBean filterBean) {
        Iterator it = ((ArrayList) this.LIZ.l).iterator();
        while (it.hasNext()) {
            ((C0SY4) it.next()).LIZ(filterBean);
        }
    }

    @Override // X.C0SY4
    public final void LIZIZ(FilterBean filterBean, int i) {
        Iterator it = ((ArrayList) this.LIZ.l).iterator();
        while (it.hasNext()) {
            ((C0SY4) it.next()).LIZIZ(filterBean, i);
        }
    }

    @Override // X.C0SY4
    public final void LIZJ(FilterBean filterBean, String str) {
        Iterator it = ((ArrayList) this.LIZ.l).iterator();
        while (it.hasNext()) {
            ((C0SY4) it.next()).LIZJ(filterBean, str);
        }
    }
}

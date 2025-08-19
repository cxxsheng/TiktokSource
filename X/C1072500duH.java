package X;

import android.view.View;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1072500duH extends AbstractC1072510duI {
    public final ArrayList<AbstractC1072510duI> k;

    @Override // X.AbstractC1072510duI
    public final void LJIILL() {
        Iterator<AbstractC1072510duI> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().LJIILL();
        }
    }

    @Override // X.AbstractC1072510duI
    public void LJIILLIIL() {
        Iterator<AbstractC1072510duI> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().LJIILLIIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072500duH(View rootView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.k = new ArrayList<>();
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIJ(C1658270t94 c1658270t94, VideoPinchUtil videoPinchUtil) {
        super.LJIIJ(c1658270t94, videoPinchUtil);
        Iterator<AbstractC1072510duI> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ(c1658270t94, videoPinchUtil);
        }
    }
}

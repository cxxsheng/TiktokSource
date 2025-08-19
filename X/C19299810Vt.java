package X;

import android.widget.PopupWindow;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19299810Vt implements PopupWindow.OnDismissListener {
    public final /* synthetic */ PopupWindow.OnDismissListener a;
    public final /* synthetic */ C19299410Vp b;

    public C19299810Vt(PopupWindow.OnDismissListener onDismissListener, C19299410Vp c19299410Vp) {
        this.a = onDismissListener;
        this.b = c19299410Vp;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.onDismiss();
        C19299410Vp c19299410Vp = this.b;
        if (c19299410Vp.LJIIIIZZ) {
            CopyOnWriteArrayList<InterfaceC1303110juE> copyOnWriteArrayList = C1303140juH.LIZ;
            Object configChangedListener = c19299410Vp.LJIIIZ.getValue();
            Intrinsics.checkNotNullParameter(configChangedListener, "configChangedListener");
            C1303140juH.LIZ.remove(configChangedListener);
        }
    }
}

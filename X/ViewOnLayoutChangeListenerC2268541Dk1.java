package X;

import android.view.View;
import java.util.function.Consumer;

/* renamed from: X.1Dk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewOnLayoutChangeListenerC2268541Dk1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ C2268501Djx a;

    public ViewOnLayoutChangeListenerC2268541Dk1(C2268501Djx c2268501Djx) {
        this.a = c2268501Djx;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C2215191BgA.LIZJ("HH", "onLayoutChange", null);
        boolean zIsInMultiWindowMode = this.a.LJFF.a.isInMultiWindowMode();
        C2268501Djx c2268501Djx = this.a;
        if (c2268501Djx.LJIIJ == zIsInMultiWindowMode) {
            return;
        }
        c2268501Djx.LJIIJ = zIsInMultiWindowMode;
        c2268501Djx.LIZLLL(new Consumer() { // from class: X.1Dk3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ViewOnLayoutChangeListenerC2268541Dk1 viewOnLayoutChangeListenerC2268541Dk1 = this.LIZ;
                InterfaceC2268431Djq interfaceC2268431Djq = (InterfaceC2268431Djq) obj;
                viewOnLayoutChangeListenerC2268541Dk1.getClass();
                try {
                    interfaceC2268431Djq.a(viewOnLayoutChangeListenerC2268541Dk1.a.LJIIJ);
                } catch (Throwable unused) {
                }
            }
        }, null);
    }
}

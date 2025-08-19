package X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20517915Ag implements InterfaceC2254871D7i {
    public final C0XW1 a;
    public boolean b;

    @Override // X.InterfaceC2254871D7i
    public int LIZIZ() {
        return 0;
    }

    @Override // X.InterfaceC2254871D7i
    public void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public String LJ() {
        return null;
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public void LJIIJ() {
    }

    public void LJIIL() {
    }

    @Override // X.InterfaceC2254871D7i
    public C20524115Cq LIZ() {
        return new C20524115Cq(0, 0, false, false, 31);
    }

    public final String LJI() {
        String str = this.a.LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C20517915Ag(C0XW1 entranceContext) {
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
        this.a = entranceContext;
    }

    @Override // X.InterfaceC2254871D7i
    public boolean LIZJ(MotionEvent motionEvent, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return false;
    }
}

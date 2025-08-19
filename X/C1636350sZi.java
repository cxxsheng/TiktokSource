package X;

import android.widget.FrameLayout;
import java.util.Map;

/* renamed from: X.0sZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636350sZi {
    public FrameLayout LIZ;
    public InterfaceC1605650rmC LIZIZ;
    public final C1636370sZk LIZJ = new InterfaceC1606650rno() { // from class: X.0sZk
        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void LIZIZ(Map map) {
        }

        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void onFirstFrame() {
        }

        @Override // X.InterfaceC1606650rno
        public final void onEnd() {
            InterfaceC1636380sZl interfaceC1636380sZl = this.LIZ.LIZLLL;
            if (interfaceC1636380sZl != null) {
                interfaceC1636380sZl.onEnd();
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void onStart() {
            InterfaceC1636380sZl interfaceC1636380sZl = this.LIZ.LIZLLL;
            if (interfaceC1636380sZl != null) {
                interfaceC1636380sZl.onStart();
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void onStop() {
            InterfaceC1636380sZl interfaceC1636380sZl = this.LIZ.LIZLLL;
            if (interfaceC1636380sZl != null) {
                interfaceC1636380sZl.onStop();
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZ(int i, int i2) {
            InterfaceC1636380sZl interfaceC1636380sZl = this.LIZ.LIZLLL;
            if (interfaceC1636380sZl != null) {
                interfaceC1636380sZl.LIZ();
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZJ(float f, float f2, float f3, float f4) {
            InterfaceC1636380sZl interfaceC1636380sZl = this.LIZ.LIZLLL;
            if (interfaceC1636380sZl != null) {
                interfaceC1636380sZl.LIZIZ();
            }
        }
    };
    public InterfaceC1636380sZl LIZLLL;
}

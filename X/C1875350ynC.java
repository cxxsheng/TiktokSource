package X;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875350ynC {
    public InterfaceC1094830eUI LIZ = new InterfaceC1094830eUI() { // from class: X.0eUj
        @Override // X.InterfaceC1094830eUI
        public final ArrayList<String> LIZIZ() {
            return C1776090wD6.LIZ;
        }
    };
    public final C1875380ynF LIZIZ = new C1875380ynF();
    public final C1875250yn2 LIZJ = new Object() { // from class: X.0yn2
    };
    public InterfaceC1874870ymQ LIZLLL = new InterfaceC1874870ymQ() { // from class: X.0ynD
        @Override // X.InterfaceC1874870ymQ
        public final void d(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // X.InterfaceC1874870ymQ
        public final void e(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // X.InterfaceC1874870ymQ
        public final void i(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // X.InterfaceC1874870ymQ
        public final void w(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    };
    public InterfaceC281440Atn LJ = new InterfaceC281440Atn() { // from class: X.0Awq
        @Override // X.InterfaceC281440Atn
        public final void onEventV3(String eventName, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
        }
    };
    public InterfaceC1875300yn7 LJFF;
    public InterfaceC1874950ymY LJI;

    public final C1875180ymv LIZ() {
        return new C1875180ymv(this.LIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LIZIZ, this.LJI);
    }
}

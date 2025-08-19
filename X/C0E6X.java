package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;

/* renamed from: X.0E6X, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6X implements InterfaceC363490E6u {
    public InterfaceC363420E6n LIZ;
    public final List<InterfaceC363420E6n> LIZIZ = new ArrayList();
    public C363070E5e<InterfaceC363490E6u> LIZJ;
    public final C0E6Z LIZLLL;
    public C0E6Y LJ;
    public final String LJFF;
    public final InterfaceC363090E5g LJI;

    @Override // X.InterfaceC363490E6u
    public final C0E6Y LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC363420E6n
    public final List<InterfaceC363420E6n> getChildren() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC363420E6n
    public final String getKey() {
        return this.LJFF;
    }

    @Override // X.InterfaceC363490E6u
    public final InterfaceC363410E6m getNodeInfo() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC363420E6n
    public final InterfaceC363420E6n getParent() {
        return this.LIZ;
    }

    @Override // X.InterfaceC363490E6u
    public final C0E6W LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        C0E6Y c0e6y = this.LJ;
        if (c0e6y != null) {
            c0e6y.LIZLLL(new ALambdaS480S0200000_7(linkedHashMap3, linkedHashMap2, 12));
        }
        C0E6Y c0e6y2 = this.LJ;
        if (c0e6y2 != null) {
            c0e6y2.LJFF(new ALambdaS480S0200000_7(linkedHashMap, linkedHashMap4, 13));
        }
        return new C0E6W(linkedHashMap, linkedHashMap2, linkedHashMap3, linkedHashMap4);
    }

    @Override // X.InterfaceC363420E6n
    public final void LIZLLL(Function1<? super InterfaceC363420E6n, Unit> function1) {
        C363300E6b.LIZIZ(this, function1);
    }

    @Override // X.InterfaceC363420E6n
    public final void LJ(InterfaceC363420E6n interfaceC363420E6n) {
        this.LIZ = interfaceC363420E6n;
    }

    @Override // X.InterfaceC363420E6n
    public final void LJFF(Function1<? super InterfaceC363420E6n, Unit> function1) {
        C363300E6b.LIZJ(this, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C363070E5e<X.InterfaceC363490E6u> r9) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0E6X.LJI(X.0E5e):void");
    }

    @Override // X.InterfaceC363490E6u
    public final void LIZJ(C0E6Y c0e6y, int i) {
        C0E6Y c0e6y2 = this.LJ;
        if (c0e6y2 == null) {
            return;
        }
        c0e6y2.LJI(c0e6y, i);
    }

    public C0E6X(String str, InterfaceC363090E5g interfaceC363090E5g) {
        this.LJFF = str;
        this.LJI = interfaceC363090E5g;
        this.LIZLLL = new C0E6Z(str, null, null, new ArrayList(), null);
    }
}

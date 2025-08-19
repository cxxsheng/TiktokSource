package androidx.compose.foundation;

import X.C0FKA;
import X.C0FLE;
import X.C370960EZn;
import X.C371010EZs;
import X.C371020EZt;
import X.C371060EZx;
import X.C373510Edu;
import X.InterfaceC370670EYk;
import X.InterfaceC373440Edn;
import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public abstract class AbstractClickableNode extends C0FKA implements InterfaceC373440Edn, C0FLE {
    public InterfaceC370670EYk p;
    public boolean q;
    public Function0<Unit> r;
    public final C371020EZt s = new C371020EZt();

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJJJJZ() {
        return false;
    }

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJLI() {
        return false;
    }

    @Override // X.C0FLE
    public final boolean LJLIIIL(KeyEvent keyEvent) {
        return false;
    }

    @Override // X.InterfaceC373440Edn
    public final void LJIJI() {
        LJJJJI();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJIZ() {
        LJJJJI();
    }

    @Override // X.C0FK7
    public final void LJZ() {
        LLFFF();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJJJI() {
        ((C371060EZx) this).u.LJJJJI();
    }

    public final void LLFFF() {
        C371010EZs c371010EZs = this.s.LIZIZ;
        if (c371010EZs != null) {
            this.p.LIZ(new C370960EZn(c371010EZs));
        }
        Iterator it = ((LinkedHashMap) this.s.LIZ).values().iterator();
        while (it.hasNext()) {
            this.p.LIZ(new C370960EZn((C371010EZs) it.next()));
        }
        C371020EZt c371020EZt = this.s;
        c371020EZt.LIZIZ = null;
        ((LinkedHashMap) c371020EZt.LIZ).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    @Override // X.C0FLE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJL(android.view.KeyEvent r15) {
        /*
            r14 = this;
            boolean r0 = r14.q
            r5 = 160(0xa0, float:2.24E-43)
            r4 = 66
            r3 = 23
            r8 = 32
            r9 = 0
            r7 = 0
            r6 = 1
            if (r0 == 0) goto L28
            int r0 = X.C371050EZw.LIZIZ
            int r1 = X.C371740Eb3.LIZ(r15)
            r0 = 2
            if (r1 != r0) goto L28
            int r0 = r15.getKeyCode()
            long r1 = X.C371040EZv.LIZ(r0)
            long r1 = r1 >> r8
            int r0 = (int) r1
            if (r0 == r3) goto L45
            if (r0 == r4) goto L45
            if (r0 == r5) goto L45
        L28:
            boolean r0 = r14.q
            if (r0 == 0) goto L44
            int r0 = X.C371050EZw.LIZIZ
            int r0 = X.C371740Eb3.LIZ(r15)
            if (r0 != r6) goto L44
            int r0 = r15.getKeyCode()
            long r1 = X.C371040EZv.LIZ(r0)
            long r1 = r1 >> r8
            int r0 = (int) r1
            if (r0 == r3) goto L87
            if (r0 == r4) goto L87
            if (r0 == r5) goto L87
        L44:
            return r7
        L45:
            X.0EZt r0 = r14.s
            java.util.Map<X.0Eaz, X.0EZs> r3 = r0.LIZ
            int r0 = r15.getKeyCode()
            long r1 = X.C371040EZv.LIZ(r0)
            X.0Eaz r0 = new X.0Eaz
            r0.<init>(r1)
            boolean r0 = r3.containsKey(r0)
            if (r0 != 0) goto L44
            X.0EZs r4 = new X.0EZs
            X.0EZt r2 = r14.s
            long r0 = r2.LIZJ
            r4.<init>(r0)
            java.util.Map<X.0Eaz, X.0EZs> r3 = r2.LIZ
            int r0 = r15.getKeyCode()
            long r1 = X.C371040EZv.LIZ(r0)
            X.0Eaz r0 = new X.0Eaz
            r0.<init>(r1)
            r3.put(r0, r4)
            kotlinx.coroutines.CoroutineScope r8 = r14.LJLLJ()
            androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1 r11 = new androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1
            r11.<init>(r14, r4, r9)
            r12 = 3
            r10 = r9
            r13 = r9
            kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
            goto Lb4
        L87:
            X.0EZt r0 = r14.s
            java.util.Map<X.0Eaz, X.0EZs> r3 = r0.LIZ
            int r0 = r15.getKeyCode()
            long r1 = X.C371040EZv.LIZ(r0)
            X.0Eaz r0 = new X.0Eaz
            r0.<init>(r1)
            java.lang.Object r0 = r3.remove(r0)
            X.0EZs r0 = (X.C371010EZs) r0
            if (r0 == 0) goto Laf
            kotlinx.coroutines.CoroutineScope r8 = r14.LJLLJ()
            androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2$1 r11 = new androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2$1
            r11.<init>(r14, r0, r9)
            r12 = 3
            r10 = r9
            r13 = r9
            kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
        Laf:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r14.r
            r0.invoke()
        Lb4:
            r7 = 1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode.LJL(android.view.KeyEvent):boolean");
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJLI(C373510Edu c373510Edu, PointerEventPass pointerEventPass, long j) {
        ((C371060EZx) this).u.LJJLI(c373510Edu, pointerEventPass, j);
    }

    public AbstractClickableNode(InterfaceC370670EYk interfaceC370670EYk, boolean z, Function0 function0) {
        this.p = interfaceC370670EYk;
        this.q = z;
        this.r = function0;
    }
}

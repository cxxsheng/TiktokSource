package androidx.compose.runtime.saveable;

import X.C0FAC;
import X.C0FAJ;
import X.InterfaceC2386311IMw;
import X.InterfaceC391000FEp;
import X.InterfaceC595802Dx;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* loaded from: classes54.dex */
public final class SaveableHolder<T> implements InterfaceC595802Dx, InterfaceC2386311IMw {
    public InterfaceC391000FEp<T, Object> a;
    public C0FAC b;
    public String c;
    public T d;
    public Object[] e;
    public C0FAJ f;
    public final Function0<Object> g = new ALambdaS839S0100000_8(this, 36);

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
        LJ();
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        C0FAJ c0faj = this.f;
        if (c0faj != null) {
            c0faj.unregister();
        }
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
        C0FAJ c0faj = this.f;
        if (c0faj != null) {
            c0faj.unregister();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r4 = this;
            X.0FAC r2 = r4.b
            X.0FAJ r0 = r4.f
            if (r0 != 0) goto L7b
            if (r2 == 0) goto L7a
            kotlin.jvm.functions.Function0<java.lang.Object> r0 = r4.g
            java.lang.Object r3 = r0.invoke()
            if (r3 == 0) goto L70
            boolean r0 = r2.LIZ(r3)
            if (r0 != 0) goto L70
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            boolean r0 = r3 instanceof X.C0FAI
            if (r0 == 0) goto L5f
            X.0FAI r3 = (X.C0FAI) r3
            X.0FOO r1 = r3.LIZ()
            X.C388910F6o.LJI()
            X.0F0U r0 = X.C0F0U.LIZ
            if (r1 == r0) goto L45
            X.0FOO r1 = r3.LIZ()
            X.C388910F6o.LJIILIIL()
            X.0Exz r0 = X.C385960Exz.LIZ
            if (r1 == r0) goto L45
            X.0FOO r1 = r3.LIZ()
            X.C388910F6o.LJIIJ()
            X.0F7U r0 = X.C0F7U.LIZ
            if (r1 == r0) goto L45
            java.lang.String r0 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver"
        L41:
            r2.<init>(r0)
            throw r2
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MutableState containing "
            r1.append(r0)
            java.lang.Object r0 = r3.getValue()
            r1.append(r0)
            java.lang.String r0 = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable()."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L41
        L5f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable()."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L41
        L70:
            java.lang.String r1 = r4.c
            kotlin.jvm.functions.Function0<java.lang.Object> r0 = r4.g
            X.0FAJ r0 = r2.LIZJ(r1, r0)
            r4.f = r0
        L7a:
            return
        L7b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "entry("
            r1.append(r0)
            X.0FAJ r0 = r4.f
            r1.append(r0)
            java.lang.String r0 = ") is not null"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.SaveableHolder.LJ():void");
    }

    @Override // X.InterfaceC595802Dx
    public final boolean LIZ(Object obj) {
        C0FAC c0fac = this.b;
        if (c0fac != null && !c0fac.LIZ(obj)) {
            return false;
        }
        return true;
    }

    public SaveableHolder(InterfaceC391000FEp<T, Object> interfaceC391000FEp, C0FAC c0fac, String str, T t2, Object[] objArr) {
        this.a = interfaceC391000FEp;
        this.b = c0fac;
        this.c = str;
        this.d = t2;
        this.e = objArr;
    }
}

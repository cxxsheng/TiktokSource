package androidx.compose.animation.core;

import X.AbstractC386260EyT;
import X.AbstractC386620Ez3;
import X.C0EV9;
import X.C0F5S;
import X.C1IOV;
import X.C385960Exz;
import X.C386010Ey4;
import X.C386030Ey6;
import X.C386170EyK;
import X.C386310EyY;
import X.C386550Eyw;
import X.C386560Eyx;
import X.C386610Ez2;
import X.C386630Ez4;
import X.C386640Ez5;
import X.C388910F6o;
import X.InterfaceC386000Ey3;
import X.InterfaceC386160EyJ;
import X.InterfaceC386270EyU;
import X.InterfaceC386460Eyn;
import X.InterfaceC386700EzB;
import androidx.compose.animation.EnterExitState;
import androidx.compose.runtime.ActualAndroid_androidKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class Transition<S> {
    public final AbstractC386620Ez3<S> LIZ;
    public final String LIZIZ;
    public final ParcelableSnapshotMutableState LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;
    public final ParcelableSnapshotMutableLongState LJ;
    public final ParcelableSnapshotMutableLongState LJFF;
    public final ParcelableSnapshotMutableState LJI;
    public final SnapshotStateList<Transition<S>.d<?, ?>> LJII;
    public final SnapshotStateList<Transition<?>> LJIIIIZZ;
    public final ParcelableSnapshotMutableState LJIIIZ;
    public long LJIIJ;
    public final DerivedSnapshotState LJIIJJI;

    public Transition() {
        throw null;
    }

    public final class d<T, V extends AbstractC386260EyT> implements C0EV9<T> {
        public final InterfaceC386270EyU<T, V> a;
        public final ParcelableSnapshotMutableState b;
        public final ParcelableSnapshotMutableState c;
        public final ParcelableSnapshotMutableState d;
        public final ParcelableSnapshotMutableState e;
        public final ParcelableSnapshotMutableLongState f;
        public final ParcelableSnapshotMutableState g;
        public final ParcelableSnapshotMutableState h;
        public V i;
        public final C386310EyY j;

        @Override // X.C0EV9
        public final T getValue() {
            return this.h.getValue();
        }

        public final C386170EyK<T, V> LJI() {
            return (C386170EyK) this.d.getValue();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current value: ");
            sb.append(getValue());
            sb.append(", target: ");
            sb.append(this.b.getValue());
            sb.append(", spec: ");
            sb.append(this.c.getValue());
            return StringBuilderCache.release(sb);
        }

        public final void LJIILLIIL(T t2, InterfaceC386160EyJ<T> interfaceC386160EyJ) {
            if (!Intrinsics.areEqual(this.b.getValue(), t2) || ((Boolean) this.g.getValue()).booleanValue()) {
                this.b.setValue(t2);
                this.c.setValue(interfaceC386160EyJ);
                LJIILJJIL(this, null, !((Boolean) this.e.getValue()).booleanValue(), 1);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.e;
                Boolean bool = Boolean.FALSE;
                parcelableSnapshotMutableState.setValue(bool);
                this.f.LJIIIZ(Transition.this.LJ.LIZJ());
                this.g.setValue(bool);
            }
        }

        public final void LJIILL(T t2, T t3, InterfaceC386160EyJ<T> interfaceC386160EyJ) {
            this.b.setValue(t3);
            this.c.setValue(interfaceC386160EyJ);
            if (Intrinsics.areEqual(LJI().LIZJ, t2) && Intrinsics.areEqual(LJI().LIZLLL, t3)) {
                return;
            }
            LJIILJJIL(this, t2, false, 2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(Object obj, AbstractC386260EyT abstractC386260EyT, InterfaceC386270EyU interfaceC386270EyU) {
            this.a = interfaceC386270EyU;
            C388910F6o.LJIILIIL();
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ = C388910F6o.LJ(obj, C385960Exz.LIZ);
            this.b = parcelableSnapshotMutableStateLJ;
            T tInvoke = null;
            C386310EyY c386310EyYLIZIZ = C386030Ey6.LIZIZ(0.0f, 0.0f, null, 7);
            C388910F6o.LJIILIIL();
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ2 = C388910F6o.LJ(c386310EyYLIZIZ, C385960Exz.LIZ);
            this.c = parcelableSnapshotMutableStateLJ2;
            C386170EyK c386170EyK = new C386170EyK((InterfaceC386000Ey3) parcelableSnapshotMutableStateLJ2.getValue(), interfaceC386270EyU, obj, parcelableSnapshotMutableStateLJ.getValue(), abstractC386260EyT);
            C388910F6o.LJIILIIL();
            this.d = C388910F6o.LJ(c386170EyK, C385960Exz.LIZ);
            Boolean bool = Boolean.TRUE;
            C388910F6o.LJIILIIL();
            this.e = C388910F6o.LJ(bool, C385960Exz.LIZ);
            Lazy lazy = ActualAndroid_androidKt.LIZ;
            this.f = new ParcelableSnapshotMutableLongState(0L);
            Boolean bool2 = Boolean.FALSE;
            C388910F6o.LJIILIIL();
            this.g = C388910F6o.LJ(bool2, C385960Exz.LIZ);
            C388910F6o.LJIILIIL();
            this.h = C388910F6o.LJ(obj, C385960Exz.LIZ);
            this.i = abstractC386260EyT;
            Float f = C386550Eyw.LIZIZ.get(interfaceC386270EyU);
            if (f != null) {
                float fFloatValue = f.floatValue();
                V vInvoke = interfaceC386270EyU.LIZ().invoke(obj);
                int iLIZIZ = vInvoke.LIZIZ();
                for (int i = 0; i < iLIZIZ; i++) {
                    vInvoke.LJ(fFloatValue, i);
                }
                tInvoke = this.a.LIZIZ().invoke(vInvoke);
            }
            this.j = C386030Ey6.LIZIZ(0.0f, 0.0f, tInvoke, 3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void LJIILJJIL(d dVar, Object obj, boolean z, int i) {
            InterfaceC386000Ey3 interfaceC386000Ey3;
            Object value = obj;
            if ((i & 1) != 0) {
                value = dVar.getValue();
            }
            if ((i & 2) != 0 || !z || (dVar.c.getValue() instanceof C386310EyY)) {
                interfaceC386000Ey3 = (InterfaceC386000Ey3) dVar.c.getValue();
            } else {
                interfaceC386000Ey3 = dVar.j;
            }
            dVar.d.setValue(new C386170EyK(interfaceC386000Ey3, dVar.a, value, dVar.b.getValue(), dVar.i));
            Transition<S> transition = Transition.this;
            transition.LJI.setValue(Boolean.TRUE);
            if (transition.LJ()) {
                SnapshotStateList<Transition<S>.d<?, ?>> snapshotStateList = transition.LJII;
                int size = snapshotStateList.size();
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    Transition<S>.d<?, ?> dVar2 = snapshotStateList.get(i2);
                    jMax = Math.max(jMax, dVar2.LJI().LJII);
                    long j = transition.LJIIJ;
                    dVar2.h.setValue(dVar2.LJI().LJ(j));
                    dVar2.i = (V) dVar2.LJI().LIZIZ(j);
                }
                transition.LJI.setValue(Boolean.FALSE);
            }
        }
    }

    public final S LIZIZ() {
        return this.LIZ.LIZ();
    }

    public final S LIZLLL() {
        return (S) this.LIZJ.getValue();
    }

    public final InterfaceC386700EzB<S> LIZJ() {
        return (InterfaceC386700EzB) this.LIZLLL.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJ() {
        return ((Boolean) this.LJIIIZ.getValue()).booleanValue();
    }

    public final void LJI() {
        this.LJFF.LJIIIZ(Long.MIN_VALUE);
        AbstractC386620Ez3<S> abstractC386620Ez3 = this.LIZ;
        if (abstractC386620Ez3 instanceof C386610Ez2) {
            ((C386610Ez2) abstractC386620Ez3).LIZIZ.setValue(LIZLLL());
        }
        this.LJ.LJIIIZ(0L);
        this.LIZ.LIZ.setValue(Boolean.FALSE);
    }

    public final String toString() {
        SnapshotStateList<Transition<S>.d<?, ?>> snapshotStateList = this.LJII;
        int size = snapshotStateList.size();
        String strRelease = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            Transition<S>.d<?, ?> dVar = snapshotStateList.get(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(dVar);
            sb.append(", ");
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    public final class a<T, V extends AbstractC386260EyT> {
        public final InterfaceC386270EyU<T, V> LIZ;
        public final ParcelableSnapshotMutableState LIZIZ;

        public final C386640Ez5 LIZ(Function1 function1, Function1 function12) {
            C386640Ez5 c386640Ez5 = (C386640Ez5) this.LIZIZ.getValue();
            if (c386640Ez5 == null) {
                Transition<S> transition = Transition.this;
                Object objInvoke = function12.invoke(transition.LIZIZ());
                InterfaceC386270EyU<T, V> interfaceC386270EyU = this.LIZ;
                AbstractC386260EyT abstractC386260EyT = (AbstractC386260EyT) interfaceC386270EyU.LIZ().invoke(function12.invoke(Transition.this.LIZIZ()));
                abstractC386260EyT.LIZLLL();
                Transition<S>.d<?, ?> dVar = transition.new d<>(objInvoke, abstractC386260EyT, this.LIZ);
                c386640Ez5 = new C386640Ez5(this, dVar, function1, function12);
                Transition<S> transition2 = Transition.this;
                this.LIZIZ.setValue(c386640Ez5);
                transition2.LJII.add(dVar);
            }
            Transition<S> transition3 = Transition.this;
            c386640Ez5.c = function12;
            c386640Ez5.b = function1;
            c386640Ez5.LJI(transition3.LIZJ());
            return c386640Ez5;
        }

        public a(C386560Eyx c386560Eyx, String str) {
            this.LIZ = c386560Eyx;
            C388910F6o.LJIILIIL();
            this.LIZIZ = C388910F6o.LJ(null, C385960Exz.LIZ);
        }
    }

    public Transition(C386610Ez2<S> c386610Ez2, String str) {
        Intrinsics.checkNotNull(c386610Ez2, "null cannot be cast to non-null type androidx.compose.animation.core.TransitionState<S of androidx.compose.animation.core.Transition>");
        this.LIZ = c386610Ez2;
        this.LIZIZ = str;
        S sLIZIZ = LIZIZ();
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(sLIZIZ, C385960Exz.LIZ);
        C386630Ez4 c386630Ez4 = new C386630Ez4(LIZIZ(), LIZIZ());
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(c386630Ez4, C385960Exz.LIZ);
        Lazy lazy = ActualAndroid_androidKt.LIZ;
        this.LJ = new ParcelableSnapshotMutableLongState(0L);
        this.LJFF = new ParcelableSnapshotMutableLongState(Long.MIN_VALUE);
        Boolean bool = Boolean.TRUE;
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(bool, C385960Exz.LIZ);
        this.LJII = new SnapshotStateList<>();
        this.LJIIIIZZ = new SnapshotStateList<>();
        Boolean bool2 = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LJIIIZ = C388910F6o.LJ(bool2, C385960Exz.LIZ);
        this.LJIIJJI = C388910F6o.LIZJ(new ALambdaS839S0100000_8(this, (Transition<EnterExitState>) 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [V extends X.0EyT, X.0EyT] */
    public final void LJFF(float f, long j) {
        long j2;
        if (this.LJFF.LIZJ() == Long.MIN_VALUE) {
            this.LJFF.LJIIIZ(j);
            this.LIZ.LIZ.setValue(Boolean.TRUE);
        }
        this.LJI.setValue(Boolean.FALSE);
        this.LJ.LJIIIZ(j - this.LJFF.LIZJ());
        SnapshotStateList<Transition<S>.d<?, ?>> snapshotStateList = this.LJII;
        int size = snapshotStateList.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            Transition<S>.d<?, ?> dVar = snapshotStateList.get(i);
            if (!((Boolean) dVar.e.getValue()).booleanValue()) {
                long jLIZJ = this.LJ.LIZJ();
                if (f > 0.0f) {
                    float fLIZJ = (jLIZJ - dVar.f.LIZJ()) / f;
                    if (!Float.isNaN(fLIZJ)) {
                        j2 = (long) fLIZJ;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Duration scale adjusted time is NaN. Duration scale: ");
                        sb.append(f);
                        sb.append(",playTimeNanos: ");
                        sb.append(jLIZJ);
                        sb.append(", offsetTimeNanos: ");
                        sb.append(dVar.f.LIZJ());
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalStateException(strRelease);
                    }
                } else {
                    j2 = dVar.LJI().LJII;
                }
                dVar.h.setValue(dVar.LJI().LJ(j2));
                dVar.i = dVar.LJI().LIZIZ(j2);
                InterfaceC386460Eyn interfaceC386460EynLJI = dVar.LJI();
                interfaceC386460EynLJI.getClass();
                if (C386010Ey4.LIZ(interfaceC386460EynLJI, j2)) {
                    dVar.e.setValue(Boolean.TRUE);
                    dVar.f.LJIIIZ(0L);
                }
            }
            if (!((Boolean) dVar.e.getValue()).booleanValue()) {
                z = false;
            }
        }
        SnapshotStateList<Transition<?>> snapshotStateList2 = this.LJIIIIZZ;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Transition<?> transition = snapshotStateList2.get(i2);
            if (!Intrinsics.areEqual(transition.LIZLLL(), transition.LIZIZ())) {
                transition.LJFF(f, this.LJ.LIZJ());
            }
            if (!Intrinsics.areEqual(transition.LIZLLL(), transition.LIZIZ())) {
                z = false;
            }
        }
        if (z) {
            LJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(S r9, X.C0F5S r10, int r11) {
        /*
            r8 = this;
            r0 = -1493585151(0xffffffffa6f9b301, float:-1.7326365E-15)
            androidx.compose.runtime.ComposerImpl r3 = r10.LJIJJLI(r0)
            r0 = r11 & 14
            if (r0 != 0) goto La2
            boolean r0 = r3.LJIIJJI(r9)
            if (r0 == 0) goto L9f
            r2 = 4
        L12:
            r2 = r2 | r11
        L13:
            r0 = r11 & 112(0x70, float:1.57E-43)
            if (r0 != 0) goto L20
            boolean r0 = r3.LJIIJJI(r8)
            if (r0 == 0) goto L9c
            r0 = 32
        L1f:
            r2 = r2 | r0
        L20:
            r1 = r2 & 91
            r0 = 18
            if (r1 != r0) goto L3e
            boolean r0 = r3.LJIIZILJ()
            if (r0 == 0) goto L3e
            r3.LJIJ()
        L2f:
            X.1IOV r2 = r3.LJJJJJL()
            if (r2 == 0) goto L3d
            kotlin.jvm.internal.ALambdaS140S0201000_8 r1 = new kotlin.jvm.internal.ALambdaS140S0201000_8
            r0 = 0
            r1.<init>(r8, r9, r11, r0)
            r2.LIZLLL = r1
        L3d:
            return
        L3e:
            boolean r0 = r8.LJ()
            if (r0 != 0) goto L2f
            r1 = r2 & 14
            r0 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r8.LJIIIIZZ(r9, r3, r0)
            java.lang.Object r0 = r8.LIZIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            r2 = 0
            if (r0 == 0) goto L71
            androidx.compose.runtime.ParcelableSnapshotMutableLongState r0 = r8.LJFF
            long r6 = r0.LIZJ()
            r4 = -9223372036854775808
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 != 0) goto L71
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r8.LJI
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2f
        L71:
            r0 = 1951115890(0x744baa72, float:6.454427E31)
            r3.LJIILJJIL(r0)
            boolean r0 = r3.LJIIJJI(r8)
            java.lang.Object r1 = r3.LJII()
            if (r0 != 0) goto L8a
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L93
        L8a:
            androidx.compose.animation.core.Transition$animateTo$1$1 r1 = new androidx.compose.animation.core.Transition$animateTo$1$1
            r0 = 0
            r1.<init>(r8, r0)
            r3.LJIILIIL(r1)
        L93:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3.LJJJJ(r2)
            X.C385290Ewu.LIZLLL(r8, r1, r3)
            goto L2f
        L9c:
            r0 = 16
            goto L1f
        L9f:
            r2 = 2
            goto L12
        La2:
            r2 = r11
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.Transition.LIZ(java.lang.Object, X.0F5S, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [V extends X.0EyT, X.0EyT] */
    public final void LJII(long j, Object obj, Object obj2) {
        this.LJFF.LJIIIZ(Long.MIN_VALUE);
        this.LIZ.LIZ.setValue(Boolean.FALSE);
        if (!LJ() || !Intrinsics.areEqual(LIZIZ(), obj) || !Intrinsics.areEqual(LIZLLL(), obj2)) {
            if (!Intrinsics.areEqual(LIZIZ(), obj)) {
                AbstractC386620Ez3<S> abstractC386620Ez3 = this.LIZ;
                if (abstractC386620Ez3 instanceof C386610Ez2) {
                    ((C386610Ez2) abstractC386620Ez3).LIZIZ.setValue(obj);
                }
            }
            this.LIZJ.setValue(obj2);
            this.LJIIIZ.setValue(Boolean.TRUE);
            this.LIZLLL.setValue(new C386630Ez4(obj, obj2));
        }
        SnapshotStateList<Transition<?>> snapshotStateList = this.LJIIIIZZ;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            Transition<?> transition = snapshotStateList.get(i);
            Intrinsics.checkNotNull(transition, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (transition.LJ()) {
                transition.LJII(j, transition.LIZIZ(), transition.LIZLLL());
            }
        }
        SnapshotStateList<Transition<S>.d<?, ?>> snapshotStateList2 = this.LJII;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Transition<S>.d<?, ?> dVar = snapshotStateList2.get(i2);
            dVar.h.setValue(dVar.LJI().LJ(j));
            dVar.i = dVar.LJI().LIZIZ(j);
        }
        this.LJIIJ = j;
    }

    public final void LJIIIIZZ(S s, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        int i4;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-583974681);
        if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(s)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(this)) {
                i3 = 32;
            } else {
                i3 = 16;
            }
            i2 |= i3;
        }
        if ((i2 & 91) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else if (!LJ() && !Intrinsics.areEqual(LIZLLL(), s)) {
            this.LIZLLL.setValue(new C386630Ez4(LIZLLL(), s));
            if (!Intrinsics.areEqual(LIZIZ(), LIZLLL())) {
                AbstractC386620Ez3<S> abstractC386620Ez3 = this.LIZ;
                if (abstractC386620Ez3 instanceof C386610Ez2) {
                    ((C386610Ez2) abstractC386620Ez3).LIZIZ.setValue(LIZLLL());
                } else {
                    "Can only update the current state with MutableTransitionState".toString();
                    throw new IllegalStateException("Can only update the current state with MutableTransitionState");
                }
            }
            this.LIZJ.setValue(s);
            if (this.LJFF.LIZJ() == Long.MIN_VALUE) {
                this.LJI.setValue(Boolean.TRUE);
            }
            SnapshotStateList<Transition<S>.d<?, ?>> snapshotStateList = this.LJII;
            int size = snapshotStateList.size();
            for (int i5 = 0; i5 < size; i5++) {
                snapshotStateList.get(i5).g.setValue(Boolean.TRUE);
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(this, (Transition<int>) s, i, 1);
        }
    }
}

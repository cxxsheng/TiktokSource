package X;

import android.view.animation.Interpolator;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2367111Hec<K, A> {
    public final InterfaceC2367201Hel<K> LIZJ;
    public final List<? extends C2367121Hed<K>> LIZLLL;
    public LottieValueCallback<A> LJFF;
    public C2367121Hed<K> LJI;
    public final List<C1HXM> LIZ = new ArrayList();
    public boolean LIZIZ = false;
    public float LJ = 0.0f;
    public A LJII = null;
    public float LJIIIIZZ = -1.0f;
    public float LJIIIZ = -1.0f;

    public abstract A LJII(C2367121Hed<K> c2367121Hed, float f);

    public final float LIZLLL() {
        Interpolator interpolator = LIZIZ().LIZLLL;
        if (interpolator == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(LJ());
    }

    public void LJIIIIZZ() {
        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
            ((C1HXM) ((ArrayList) this.LIZ).get(i)).onValueChanged();
        }
    }

    public float LIZJ() {
        InterfaceC2367201Hel<K> interfaceC2367201Hel;
        if (C2368421Hgj.LIZJ.LIZ && (interfaceC2367201Hel = this.LIZJ) != null) {
            if (this.LJIIIZ == -1.0f) {
                this.LJIIIZ = interfaceC2367201Hel.LIZ();
            }
            return this.LJIIIZ;
        }
        if (this.LIZLLL.isEmpty()) {
            return 1.0f;
        }
        return this.LIZLLL.get(r1.size() - 1).LIZIZ();
    }

    public final float LJ() {
        if (this.LIZIZ) {
            return 0.0f;
        }
        C2367121Hed<K> c2367121HedLIZIZ = LIZIZ();
        if (c2367121HedLIZIZ.LIZLLL == null) {
            return 0.0f;
        }
        return (this.LJ - c2367121HedLIZIZ.LIZJ()) / (c2367121HedLIZIZ.LIZIZ() - c2367121HedLIZIZ.LIZJ());
    }

    public final float LJFF() {
        InterfaceC2367201Hel<K> interfaceC2367201Hel;
        if (C2368421Hgj.LIZJ.LIZ && (interfaceC2367201Hel = this.LIZJ) != null) {
            if (this.LJIIIIZZ == -1.0f) {
                this.LJIIIIZZ = interfaceC2367201Hel.LJ();
            }
            return this.LJIIIIZZ;
        }
        if (this.LIZLLL.isEmpty()) {
            return 0.0f;
        }
        return this.LIZLLL.get(0).LIZJ();
    }

    public A LJI() {
        if (C2368421Hgj.LIZJ.LIZ && this.LIZJ != null) {
            float fLIZLLL = LIZLLL();
            if (this.LJFF == null && this.LIZJ.LIZJ(fLIZLLL)) {
                return this.LJII;
            }
            A aLJII = LJII(LIZIZ(), fLIZLLL);
            this.LJII = aLJII;
            return aLJII;
        }
        return LJII(LIZIZ(), LIZLLL());
    }

    public final C2367121Hed<K> LIZIZ() {
        InterfaceC2367201Hel<K> interfaceC2367201Hel;
        if (C2368421Hgj.LIZJ.LIZ && (interfaceC2367201Hel = this.LIZJ) != null) {
            return interfaceC2367201Hel.LIZIZ();
        }
        C2367121Hed<K> c2367121Hed = this.LJI;
        if (c2367121Hed != null && c2367121Hed.LIZ(this.LJ)) {
            return this.LJI;
        }
        C2367121Hed<K> c2367121Hed2 = this.LIZLLL.get(r1.size() - 1);
        if (this.LJ < c2367121Hed2.LIZJ()) {
            for (int size = this.LIZLLL.size() - 1; size >= 0; size--) {
                c2367121Hed2 = this.LIZLLL.get(size);
                if (c2367121Hed2.LIZ(this.LJ)) {
                    break;
                }
            }
        }
        this.LJI = c2367121Hed2;
        return c2367121Hed2;
    }

    public final void LIZ(C1HXM c1hxm) {
        ((ArrayList) this.LIZ).add(c1hxm);
    }

    public final void LJIIJ(LottieValueCallback<A> lottieValueCallback) {
        LottieValueCallback<A> lottieValueCallback2 = this.LJFF;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.setAnimation(null);
        }
        this.LJFF = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.setAnimation(this);
        }
    }

    public AbstractC2367111Hec(final List<? extends C2367121Hed<K>> list) {
        InterfaceC2367201Hel<K> interfaceC2367201Hel;
        this.LIZLLL = list;
        if (C2368421Hgj.LIZJ.LIZ) {
            if (list.isEmpty()) {
                interfaceC2367201Hel = (InterfaceC2367201Hel<K>) new InterfaceC2367201Hel<T>() { // from class: X.1Hem
                    @Override // X.InterfaceC2367201Hel
                    public final float LIZ() {
                        return 1.0f;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final boolean LIZLLL(float f) {
                        return false;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final float LJ() {
                        return 0.0f;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final boolean isEmpty() {
                        return true;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final C2367121Hed<T> LIZIZ() {
                        throw new IllegalStateException("not implemented");
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final boolean LIZJ(float f) {
                        throw new IllegalStateException("not implemented");
                    }
                };
            } else if (list.size() == 1) {
                interfaceC2367201Hel = (InterfaceC2367201Hel<K>) new InterfaceC2367201Hel<T>(list) { // from class: X.1Hek
                    public final C2367121Hed<T> LIZ;
                    public float LIZIZ = -1.0f;

                    @Override // X.InterfaceC2367201Hel
                    public final boolean isEmpty() {
                        return false;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final C2367121Hed<T> LIZIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final float LIZ() {
                        return this.LIZ.LIZIZ();
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final float LJ() {
                        return this.LIZ.LIZJ();
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final boolean LIZJ(float f) {
                        if (this.LIZIZ == f) {
                            return true;
                        }
                        this.LIZIZ = f;
                        return false;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final boolean LIZLLL(float f) {
                        boolean z;
                        if (this.LIZ.LIZLLL == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return !z;
                    }

                    {
                        this.LIZ = list.get(0);
                    }
                };
            } else {
                interfaceC2367201Hel = (InterfaceC2367201Hel<K>) new InterfaceC2367201Hel<T>(list) { // from class: X.1Hej
                    public final List<? extends C2367121Hed<T>> LIZ;
                    public C2367121Hed<T> LIZJ;
                    public float LIZLLL = -1.0f;
                    public C2367121Hed<T> LIZIZ = LJFF(0.0f);

                    @Override // X.InterfaceC2367201Hel
                    public final boolean isEmpty() {
                        return false;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final C2367121Hed<T> LIZIZ() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final float LJ() {
                        return this.LIZ.get(0).LIZJ();
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final float LIZ() {
                        return this.LIZ.get(r1.size() - 1).LIZIZ();
                    }

                    {
                        this.LIZ = list;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final boolean LIZJ(float f) {
                        C2367121Hed<T> c2367121Hed = this.LIZJ;
                        C2367121Hed<T> c2367121Hed2 = this.LIZIZ;
                        if (c2367121Hed == c2367121Hed2 && this.LIZLLL == f) {
                            return true;
                        }
                        this.LIZJ = c2367121Hed2;
                        this.LIZLLL = f;
                        return false;
                    }

                    @Override // X.InterfaceC2367201Hel
                    public final boolean LIZLLL(float f) {
                        boolean z;
                        if (this.LIZIZ.LIZ(f)) {
                            if (this.LIZIZ.LIZLLL == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return !z;
                        }
                        this.LIZIZ = LJFF(f);
                        return true;
                    }

                    public final C2367121Hed<T> LJFF(float f) {
                        List<? extends C2367121Hed<T>> list2 = this.LIZ;
                        C2367121Hed<T> c2367121Hed = list2.get(list2.size() - 1);
                        if (f >= c2367121Hed.LIZJ()) {
                            return c2367121Hed;
                        }
                        for (int size = this.LIZ.size() - 2; size >= 1; size--) {
                            C2367121Hed<T> c2367121Hed2 = this.LIZ.get(size);
                            if (this.LIZIZ != c2367121Hed2 && c2367121Hed2.LIZ(f)) {
                                return c2367121Hed2;
                            }
                        }
                        return this.LIZ.get(0);
                    }
                };
            }
            this.LIZJ = interfaceC2367201Hel;
        }
    }

    public void LJIIIZ(float f) {
        InterfaceC2367201Hel<K> interfaceC2367201Hel;
        InterfaceC2367201Hel<K> interfaceC2367201Hel2;
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ && (interfaceC2367201Hel2 = this.LIZJ) != null && interfaceC2367201Hel2.isEmpty()) {
            return;
        }
        if (f < LJFF()) {
            f = LJFF();
        } else if (f > LIZJ()) {
            f = LIZJ();
        }
        if (f == this.LJ) {
            return;
        }
        this.LJ = f;
        if (c2368311HgY.LIZ && (interfaceC2367201Hel = this.LIZJ) != null && !interfaceC2367201Hel.LIZLLL(f)) {
            return;
        }
        LJIIIIZZ();
    }
}

package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0EfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374440EfP extends AbstractC370900EZh implements InterfaceC2386311IMw {
    public final boolean b;
    public final float c;
    public final C0EV9<C0FBA> d;
    public final C0EV9<C370930EZk> e;
    public final ViewGroup f;
    public C379520Enb g;
    public final ParcelableSnapshotMutableState h;
    public final ParcelableSnapshotMutableState i;
    public long j;
    public int k;
    public final Function0<Unit> l;

    public C374440EfP() {
        throw null;
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        LJII();
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
        LJII();
    }

    public final void LJII() {
        C379520Enb c379520Enb = this.g;
        if (c379520Enb != null) {
            this.h.setValue(null);
            C393150FMw c393150FMw = (C393150FMw) ((LinkedHashMap) c379520Enb.d.LIZ).get(this);
            if (c393150FMw != null) {
                c393150FMw.LIZIZ();
                C374450EfQ c374450EfQ = c379520Enb.d;
                Object obj = ((LinkedHashMap) c374450EfQ.LIZ).get(this);
                if (obj != null) {
                    c374450EfQ.LIZIZ.remove(obj);
                }
                c374450EfQ.LIZ.remove(this);
                ((ArrayList) c379520Enb.c).add(c393150FMw);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC370900EZh
    public final void LJI(C371010EZs c371010EZs) {
        C393150FMw c393150FMw = (C393150FMw) this.h.getValue();
        if (c393150FMw != null) {
            c393150FMw.LIZLLL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC386920EzX
    public final void LIZ(InterfaceC370990EZq interfaceC370990EZq) {
        int iLJJIJIIJIL;
        this.j = interfaceC370990EZq.LIZIZ();
        if (Float.isNaN(this.c)) {
            iLJJIJIIJIL = MathKt__MathJVMKt.roundToInt(C0EYS.LIZ(interfaceC370990EZq, this.b, interfaceC370990EZq.LIZIZ()));
        } else {
            iLJJIJIIJIL = interfaceC370990EZq.LJJIJIIJIL(this.c);
        }
        this.k = iLJJIJIIJIL;
        long j = this.d.getValue().LIZ;
        float f = this.e.getValue().LIZLLL;
        interfaceC370990EZq.LJJJJIZL();
        LJFF(interfaceC370990EZq, this.c, j);
        InterfaceC372460EcD canvas = interfaceC370990EZq.LJJIJ().getCanvas();
        ((Boolean) this.i.getValue()).booleanValue();
        C393150FMw c393150FMw = (C393150FMw) this.h.getValue();
        if (c393150FMw != null) {
            c393150FMw.LJ(this.k, f, interfaceC370990EZq.LIZIZ(), j);
            c393150FMw.draw(C0FB8.LIZ(canvas));
        }
    }

    @Override // X.AbstractC370900EZh
    public final void LJ(C371010EZs c371010EZs, CoroutineScope coroutineScope) {
        C379520Enb c379520Enb = this.g;
        if (c379520Enb != null) {
            Intrinsics.checkNotNull(c379520Enb);
        } else {
            int childCount = this.f.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = this.f.getChildAt(i);
                if (childAt instanceof C379520Enb) {
                    this.g = (C379520Enb) childAt;
                    break;
                }
                i++;
            }
            if (this.g == null) {
                C379520Enb c379520Enb2 = new C379520Enb(this.f.getContext());
                this.f.addView(c379520Enb2);
                this.g = c379520Enb2;
            }
            c379520Enb = this.g;
            Intrinsics.checkNotNull(c379520Enb);
        }
        C393150FMw c393150FMw = (C393150FMw) ((LinkedHashMap) c379520Enb.d.LIZ).get(this);
        if (c393150FMw == null) {
            c393150FMw = (C393150FMw) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(c379520Enb.c);
            if (c393150FMw == null) {
                if (c379520Enb.e > CollectionsKt__CollectionsKt.getLastIndex(c379520Enb.b)) {
                    c393150FMw = new C393150FMw(c379520Enb.getContext());
                    c379520Enb.addView(c393150FMw);
                    ((ArrayList) c379520Enb.b).add(c393150FMw);
                } else {
                    c393150FMw = (C393150FMw) ((ArrayList) c379520Enb.b).get(c379520Enb.e);
                    C374440EfP c374440EfP = (C374440EfP) ((LinkedHashMap) c379520Enb.d.LIZIZ).get(c393150FMw);
                    if (c374440EfP != null) {
                        c374440EfP.h.setValue(null);
                        C374450EfQ c374450EfQ = c379520Enb.d;
                        Object obj = ((LinkedHashMap) c374450EfQ.LIZ).get(c374440EfP);
                        if (obj != null) {
                            c374450EfQ.LIZIZ.remove(obj);
                        }
                        c374450EfQ.LIZ.remove(c374440EfP);
                        c393150FMw.LIZIZ();
                    }
                }
                int i2 = c379520Enb.e;
                if (i2 < c379520Enb.a - 1) {
                    c379520Enb.e = i2 + 1;
                } else {
                    c379520Enb.e = 0;
                }
            }
            C374450EfQ c374450EfQ2 = c379520Enb.d;
            c374450EfQ2.LIZ.put(this, c393150FMw);
            c374450EfQ2.LIZIZ.put(c393150FMw, this);
        }
        c393150FMw.LIZ(c371010EZs, this.b, this.j, this.k, this.d.getValue().LIZ, this.e.getValue().LIZLLL, this.l);
        this.h.setValue(c393150FMw);
    }

    public C374440EfP(boolean z, float f, AnonymousClass0974 anonymousClass0974, AnonymousClass0974 anonymousClass09742, ViewGroup viewGroup) {
        super(z, anonymousClass09742);
        this.b = z;
        this.c = f;
        this.d = anonymousClass0974;
        this.e = anonymousClass09742;
        this.f = viewGroup;
        C388910F6o.LJIILIIL();
        this.h = C388910F6o.LJ(null, C385960Exz.LIZ);
        Boolean bool = Boolean.TRUE;
        C388910F6o.LJIILIIL();
        this.i = C388910F6o.LJ(bool, C385960Exz.LIZ);
        this.j = C387000Ezf.LIZIZ;
        this.k = -1;
        this.l = new ALambdaS839S0100000_8(this, 34);
    }
}

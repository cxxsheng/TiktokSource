package X;

import com.relax.relaxframework.ComputedState;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C949890aiW<T> implements InterfaceC949810aiO, InterfaceC949930aia, InterfaceC949950aic, InterfaceC949960aid {
    public final C949900aiX LIZ;
    public final C949910aiY LIZIZ;
    public ComputedState LIZJ;
    public final Function0<? extends T> LIZLLL;
    public T LJ;
    public int LJFF;
    public ArrayList<Integer> LJI;

    @Override // X.InterfaceC949950aic
    public final C949900aiX LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC949930aia
    public final C949910aiY LJFF() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC949950aic
    public final int LIZLLL() {
        ComputedState computedState = this.LIZJ;
        if (computedState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_state");
            computedState = null;
        }
        if (computedState != ComputedState.Clean || !LJIIIIZZ()) {
            LJII();
        }
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(this.LIZ.LIZ);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        if (iLJ > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088 A[EDGE_INSN: B:64:0x0088->B:37:0x0088 BREAK  A[LOOP:0: B:29:0x005b->B:35:0x0083], EDGE_INSN: B:65:0x0088->B:37:0x0088 BREAK  A[LOOP:0: B:29:0x005b->B:35:0x0083]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final T LJII() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C949890aiW.LJII():java.lang.Object");
    }

    public C949890aiW(Function0 cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LIZ = new C949900aiX();
        this.LIZIZ = new C949910aiY();
        this.LJI = C948920agx.LJIIJJI(new Integer[0]);
        this.LIZLLL = cb;
        this.LIZJ = ComputedState.Dirty;
    }

    @Override // X.InterfaceC949950aic
    public final void LIZ(int i) {
        this.LIZ.LIZJ(i);
        if (!LJIIIIZZ()) {
            C949910aiY c949910aiY = this.LIZIZ;
            ArrayList<InterfaceC949950aic> arrayList = c949910aiY.LIZ;
            ArrayList<Integer> arrayList2 = c949910aiY.LIZIZ;
            int i2 = 0;
            while (true) {
                IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
                int iLJ = C948920agx.LJ(arrayList);
                Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
                if (i2 < iLJ) {
                    InterfaceC949950aic interfaceC949950aic = arrayList.get(i2);
                    Integer num = arrayList2.get(i2);
                    Intrinsics.checkNotNullExpressionValue(num, "cursorInSources[Int32.toInt(i)]");
                    interfaceC949950aic.LIZ(num.intValue());
                    arrayList2.set(i2, -1);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC949960aid
    public final void LJI(InterfaceC949950aic source, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZIZ.LIZ(source, this, LJIIIIZZ());
        C948920agx.LJIIJ(Integer.valueOf(i), this.LJI);
    }

    @Override // X.InterfaceC949950aic
    public final int LJ(InterfaceC949930aia sink, int i) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int iLIZ = this.LIZ.LIZ(sink, i);
        if (iLIZ == 0) {
            C949910aiY c949910aiY = this.LIZIZ;
            ArrayList<InterfaceC949950aic> arrayList = c949910aiY.LIZ;
            ArrayList<Integer> arrayList2 = c949910aiY.LIZIZ;
            int i2 = 0;
            while (true) {
                IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
                int iLJ = C948920agx.LJ(arrayList);
                Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
                if (i2 >= iLJ) {
                    break;
                }
                arrayList2.set(i2, Integer.valueOf(arrayList.get(i2).LJ(this, i2)));
                i2++;
            }
        }
        return iLIZ;
    }

    @Override // X.InterfaceC949930aia
    public final void LIZJ(InterfaceC949950aic parent, boolean z, ArrayList<InterfaceC949650ai8> pendingWatchers) {
        boolean z2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(pendingWatchers, "pendingWatchers");
        ComputedState computedState = this.LIZJ;
        if (computedState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_state");
            computedState = null;
        }
        if (computedState == ComputedState.Clean) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            this.LIZJ = ComputedState.Dirty;
        } else {
            this.LIZJ = ComputedState.Checked;
        }
        if (z2) {
            this.LIZ.LIZIZ(this, false, pendingWatchers);
        }
    }
}

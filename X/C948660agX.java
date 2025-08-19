package X;

import com.relax.relaxframework.Animation_KeyframeState;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.RelaxInstance;
import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948660agX {
    public final int LIZ;
    public Animation_KeyframeState LIZIZ;
    public final String LIZJ;
    public final ArrayList<C949320ahb> LIZLLL;

    public final String LIZ() {
        ArrayList<Integer> arrayListLJIIJJI = C948920agx.LJIIJJI(new Integer[0]);
        ArrayList<ArrayList<Integer>> arrayListLJIIJJI2 = C948920agx.LJIIJJI(new ArrayList[0]);
        ArrayList<ArrayList<Double>> arrayListLJIIJJI3 = C948920agx.LJIIJJI(new ArrayList[0]);
        ArrayList<ArrayList<Integer>> arrayListLJIIJJI4 = C948920agx.LJIIJJI(new ArrayList[0]);
        ArrayList<Integer> arrayListLJIIJJI5 = C948920agx.LJIIJJI(new Integer[0]);
        ArrayList<ArrayList<Integer>> arrayListLJIIJJI6 = C948920agx.LJIIJJI(new ArrayList[0]);
        ArrayList<ArrayList<ArrayList<Double>>> arrayListLJIIJJI7 = C948920agx.LJIIJJI(new ArrayList[0]);
        ArrayList<Integer> arrayListLJIIJJI8 = C948920agx.LJIIJJI(new Integer[0]);
        ArrayList<ArrayList<Integer>> arrayListLJIIJJI9 = C948920agx.LJIIJJI(new ArrayList[0]);
        ArrayList<ArrayList<ArrayList<Double>>> arrayListLJIIJJI10 = C948920agx.LJIIJJI(new ArrayList[0]);
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(this.LIZLLL);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        for (int i = 0; i < iLJ; i++) {
            int i2 = this.LIZLLL.get(i).LIZ;
            C948650agW c948650agW = this.LIZLLL.get(i).LIZIZ;
            c948650agW.getClass();
            ArrayList<Object[]> arrayList = c948650agW.LIZ;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("numInterpolations");
                arrayList = null;
            }
            ArrayList<InterfaceC948200afn> arrayList2 = c948650agW.LIZIZ;
            if (arrayList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transformValues");
                arrayList2 = null;
            }
            ArrayList<InterfaceC949670aiA> arrayList3 = c948650agW.LIZJ;
            if (arrayList3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterValues");
                arrayList3 = null;
            }
            C948720agd c948720agd = new C948720agd(arrayList, arrayList2, arrayList3);
            ArrayList arrayListLJIIJJI11 = C948920agx.LJIIJJI(new Integer[0]);
            ArrayList arrayListLJIIJJI12 = C948920agx.LJIIJJI(new Double[0]);
            ArrayList arrayListLJIIJJI13 = C948920agx.LJIIJJI(new Integer[0]);
            C948920agx.LJIIJ(Integer.valueOf(i2), arrayListLJIIJJI);
            IntCompanionObject intCompanionObject2 = IntCompanionObject.INSTANCE;
            int iLJ2 = C948920agx.LJ(c948720agd.LIZ);
            Intrinsics.checkNotNullParameter(intCompanionObject2, "<this>");
            for (int i3 = 0; i3 < iLJ2; i3++) {
                Object[] objArr = c948720agd.LIZ.get(i3);
                Intrinsics.checkNotNullExpressionValue(objArr, "Animation_data.numeric[Int32.toInt(Animation_j)]");
                Object[] objArr2 = objArr;
                Object obj = objArr2[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                C948920agx.LJIIJ(obj, arrayListLJIIJJI11);
                Object obj2 = objArr2[1];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Double");
                C948920agx.LJIIJ(obj2, arrayListLJIIJJI12);
                Object obj3 = objArr2[2];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.relax.relaxframework.ModifierValuePattern");
                C948920agx.LJIIJ(Integer.valueOf(((ModifierValuePattern) obj3).getValue()), arrayListLJIIJJI13);
            }
            C948920agx.LJIIJ(arrayListLJIIJJI11, arrayListLJIIJJI2);
            C948920agx.LJIIJ(arrayListLJIIJJI12, arrayListLJIIJJI3);
            C948920agx.LJIIJ(arrayListLJIIJJI13, arrayListLJIIJJI4);
            IntCompanionObject intCompanionObject3 = IntCompanionObject.INSTANCE;
            int iLJ3 = C948920agx.LJ(c948720agd.LIZIZ);
            Intrinsics.checkNotNullParameter(intCompanionObject3, "<this>");
            if (iLJ3 > 0) {
                C948920agx.LJIIJ(Integer.valueOf(i2), arrayListLJIIJJI5);
                ArrayList arrayListLJIIJJI14 = C948920agx.LJIIJJI(new Integer[0]);
                ArrayList arrayListLJIIJJI15 = C948920agx.LJIIJJI(new ArrayList[0]);
                int iLJ4 = C948920agx.LJ(c948720agd.LIZIZ);
                for (int i4 = 0; i4 < iLJ4; i4++) {
                    InterfaceC948200afn interfaceC948200afn = c948720agd.LIZIZ.get(i4);
                    Intrinsics.checkNotNullExpressionValue(interfaceC948200afn, "Animation_data.transform[Int32.toInt(Animation_j)]");
                    C948030afW c948030afWLIZ = interfaceC948200afn.LIZ();
                    C948920agx.LJIIJ(Integer.valueOf(c948030afWLIZ.LIZ), arrayListLJIIJJI14);
                    C948920agx.LJIIJ(c948030afWLIZ.LIZIZ, arrayListLJIIJJI15);
                }
                C948920agx.LJIIJ(arrayListLJIIJJI14, arrayListLJIIJJI6);
                C948920agx.LJIIJ(arrayListLJIIJJI15, arrayListLJIIJJI7);
            }
            IntCompanionObject intCompanionObject4 = IntCompanionObject.INSTANCE;
            int iLJ5 = C948920agx.LJ(c948720agd.LIZJ);
            Intrinsics.checkNotNullParameter(intCompanionObject4, "<this>");
            if (iLJ5 > 0) {
                C948920agx.LJIIJ(Integer.valueOf(i2), arrayListLJIIJJI8);
                ArrayList arrayListLJIIJJI16 = C948920agx.LJIIJJI(new Integer[0]);
                ArrayList arrayListLJIIJJI17 = C948920agx.LJIIJJI(new ArrayList[0]);
                if (C948920agx.LJ(c948720agd.LIZJ) <= 0) {
                    C948920agx.LJIIJ(arrayListLJIIJJI16, arrayListLJIIJJI9);
                    C948920agx.LJIIJ(arrayListLJIIJJI17, arrayListLJIIJJI10);
                } else {
                    InterfaceC949670aiA interfaceC949670aiA = c948720agd.LIZJ.get(0);
                    Intrinsics.checkNotNullExpressionValue(interfaceC949670aiA, "Animation_data.filter[Int32.toInt(Animation_j)]");
                    interfaceC949670aiA.LIZ();
                    throw null;
                }
            }
        }
        int i5 = this.LIZ;
        String str = this.LIZJ;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJ(i5, str, arrayListLJIIJJI, arrayListLJIIJJI2, arrayListLJIIJJI3, arrayListLJIIJJI4);
        IntCompanionObject intCompanionObject5 = IntCompanionObject.INSTANCE;
        int iLJ6 = C948920agx.LJ(arrayListLJIIJJI5);
        Intrinsics.checkNotNullParameter(intCompanionObject5, "<this>");
        if (iLJ6 > 0) {
            RelaxInstance.currentInstance.getRendererFunction().LJ(this.LIZ, arrayListLJIIJJI5, arrayListLJIIJJI6, arrayListLJIIJJI7);
        }
        if (C948920agx.LJ(arrayListLJIIJJI8) > 0) {
            RelaxInstance.currentInstance.getRendererFunction().LIZLLL(this.LIZ, arrayListLJIIJJI8, arrayListLJIIJJI9, arrayListLJIIJJI10);
        }
        this.LIZIZ = Animation_KeyframeState.Applied;
        return this.LIZJ;
    }

    public C948660agX(String Animation_name) {
        Intrinsics.checkNotNullParameter(Animation_name, "Animation_name");
        ModifierEngine.LIZ.getClass();
        int i = ModifierEngine.LIZIZ + 1;
        ModifierEngine.LIZIZ = i;
        this.LIZ = i;
        this.LIZIZ = Animation_KeyframeState.Init;
        this.LIZJ = "";
        this.LIZLLL = C948920agx.LJIIJJI(new C949320ahb[0]);
        this.LIZJ = Animation_name;
    }

    public final void LIZIZ(int i, C948650agW Animation_modifier) {
        Intrinsics.checkNotNullParameter(Animation_modifier, "Animation_modifier");
        if (this.LIZIZ == Animation_KeyframeState.Applied) {
            return;
        }
        C948920agx.LJIIJ(new C949320ahb(i, Animation_modifier), this.LIZLLL);
    }
}

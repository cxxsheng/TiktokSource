package X;

import Y.AObjectS299S0100000_8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0EUA, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUA implements InterfaceC369460ETt {
    public final Function1<C0EV2, Boolean> LIZ;
    public final C0EUU LIZIZ;
    public final C369590EUg LIZJ;
    public final C369590EUg LIZLLL;
    public final C0FJN LJ;
    public final float[] LJFF;
    public final C0FJY LJI;
    public final List<C0EUG> LJII;
    public final List<InterfaceC369390ETm> LJIIIIZZ;
    public final List<C0EUF> LJIIIZ;

    @Override // X.InterfaceC369460ETt
    public final boolean isEmpty() {
        if (this.LJIIIIZZ.isEmpty() && this.LJIIIZ.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC369390ETm
    public final C0F8Q LIZJ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJI.reset();
        Function1<C0EV2, Boolean> function1 = this.LIZ;
        if (function1 != null && function1.invoke(state).booleanValue()) {
            return this.LJI;
        }
        C0EUU c0euu = this.LIZIZ;
        if (c0euu != null) {
            C0EUV.LIZIZ(this.LJFF, c0euu.LJJIJ(state));
        }
        ArrayList arrayList = (ArrayList) this.LJIIIIZZ;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                C0EYJ.LIZ(this.LJI, ((InterfaceC369390ETm) arrayList.get(size)).LIZJ(state), this.LJFF);
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return this.LJI;
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        ArrayList arrayList = new ArrayList(contentsBefore.size() + this.LJII.size());
        arrayList.addAll(contentsBefore);
        int size = this.LJII.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            C0EUG c0eug = this.LJII.get(size);
            c0eug.setContents(arrayList, this.LJII.subList(0, size));
            arrayList.add(c0eug);
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }

    public C0EUA(List contents, AObjectS299S0100000_8 aObjectS299S0100000_8, C0EUU c0euu) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.LIZ = aObjectS299S0100000_8;
        this.LIZIZ = c0euu;
        this.LIZJ = new C369590EUg();
        this.LIZLLL = new C369590EUg();
        this.LJ = C0FEF.LIZ();
        this.LJFF = C0EUY.LIZ();
        this.LJI = C0F8Z.LIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : contents) {
            C0EUG c0eug = (C0EUG) obj;
            if (!(c0eug instanceof InterfaceC369460ETt) || !((InterfaceC369460ETt) c0eug).isEmpty()) {
                arrayList.add(obj);
            }
        }
        List<C0EUG> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.LJII = mutableList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : mutableList) {
            if (obj2 instanceof InterfaceC369390ETm) {
                arrayList2.add(obj2);
            }
        }
        this.LJIIIIZZ = arrayList2;
        List<C0EUG> list = this.LJII;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof C0EUF) {
                arrayList3.add(obj3);
            }
        }
        this.LJIIIZ = arrayList3;
        List<C0EUG> list2 = this.LJII;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list2) {
            if (obj4 instanceof C0EUH) {
                arrayList4.add(obj4);
            }
        }
        List listReversed = CollectionsKt___CollectionsKt.reversed(arrayList4);
        int size = listReversed.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ((C0EUH) listReversed.get(size)).LIZLLL(this.LJII);
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0EUF
    public final void LJIJJLI(InterfaceC388360F4l drawScope, float[] parentMatrix, float f, C0EV2 state) {
        float fCoerceIn = f;
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Function1<C0EV2, Boolean> function1 = this.LIZ;
        boolean z = true;
        if (function1 != null && function1.invoke(state).booleanValue()) {
            return;
        }
        C0EUV.LIZIZ(this.LJFF, parentMatrix);
        C0EUU c0euu = this.LIZIZ;
        float f2 = 1.0f;
        if (c0euu != null) {
            C0EUV.LIZJ(this.LJFF, c0euu.LJJIJ(state));
            fCoerceIn = RangesKt___RangesKt.coerceIn(fCoerceIn * C0EU7.LJI(this.LIZIZ.LJJ(), state), 0.0f, 1.0f);
        }
        if (!((Boolean) state.LJIIIIZZ.getValue()).booleanValue() || ((ArrayList) this.LJIIIZ).size() <= 1 || fCoerceIn >= 0.99f) {
            z = false;
        }
        InterfaceC372460EcD canvas = drawScope.LJJIJ().getCanvas();
        if (z) {
            this.LIZLLL.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
            LJIILLIIL(drawScope, this.LJFF, true, state, this.LIZLLL);
            this.LJ.setAlpha(fCoerceIn);
            C0EUS.LIZIZ(canvas, this.LIZLLL, this.LJ);
        } else {
            f2 = fCoerceIn;
        }
        ArrayList arrayList = (ArrayList) this.LJIIIZ;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                ((C0EUF) arrayList.get(size)).LJIJJLI(drawScope, this.LJFF, f2, state);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        C0EUV.LIZIZ(this.LJFF, parentMatrix);
        C0EUU c0euu = this.LIZIZ;
        if (c0euu != null) {
            C0EUV.LIZJ(this.LJFF, c0euu.LJJIJ(state));
        }
        this.LIZJ.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = (ArrayList) this.LJIIIZ;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ((C0EUF) arrayList.get(size)).LJIILLIIL(drawScope, this.LJFF, z, state, this.LIZJ);
            C0EUR.LIZLLL(outBounds, this.LIZJ);
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }
}

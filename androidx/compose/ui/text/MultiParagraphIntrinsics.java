package androidx.compose.ui.text;

import X.C0FI8;
import X.C0FI9;
import X.C0FIA;
import X.C0FIB;
import X.C0FIF;
import X.C0FIU;
import X.C391740FHl;
import X.C391840FHv;
import X.C391850FHw;
import X.C391860FHx;
import X.InterfaceC371120Ea3;
import X.InterfaceC376370EiW;
import X.InterfaceC391670FHe;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class MultiParagraphIntrinsics implements InterfaceC391670FHe {
    public final C391850FHw LIZ;
    public final List<C391860FHx<C0FIF>> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final List<C391740FHl> LJ;

    @Override // X.InterfaceC391670FHe
    public final float LIZIZ() {
        return ((Number) this.LIZJ.getValue()).floatValue();
    }

    @Override // X.InterfaceC391670FHe
    public final float LIZJ() {
        return ((Number) this.LIZLLL.getValue()).floatValue();
    }

    @Override // X.InterfaceC391670FHe
    public final boolean LIZ() {
        ArrayList arrayList = (ArrayList) this.LJ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C391740FHl) arrayList.get(i)).LIZ.LIZ()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.List, java.util.List<X.0FHx<X.0FI9>>] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v14 */
    public MultiParagraphIntrinsics(C391850FHw c391850FHw, C0FI8 c0fi8, List<C391860FHx<C0FIF>> list, InterfaceC371120Ea3 interfaceC371120Ea3, InterfaceC376370EiW interfaceC376370EiW) {
        C0FIA c0fia;
        int i;
        String strSubstring;
        List list2;
        List list3;
        ?? arrayList;
        C0FIA c0fia2;
        this.LIZ = c391850FHw;
        this.LIZIZ = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 58));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 57));
        C0FIA c0fiaLIZ = c0fi8.LIZIZ;
        int i2 = C391840FHv.LIZ;
        int length = c391850FHw.a.length();
        List<C391860FHx<C0FIA>> listEmptyList = c391850FHw.c;
        listEmptyList = listEmptyList == null ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        ArrayList arrayList2 = new ArrayList();
        int size = listEmptyList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            C391860FHx<C0FIA> c391860FHx = listEmptyList.get(i4);
            C0FIA c0fia3 = c391860FHx.LIZ;
            int i5 = c391860FHx.LIZIZ;
            int i6 = c391860FHx.LIZJ;
            if (i5 != i3) {
                arrayList2.add(new C391860FHx(i3, i5, c0fiaLIZ));
            }
            c0fiaLIZ.getClass();
            if (c0fia3 == null) {
                c0fia2 = c0fiaLIZ;
            } else {
                c0fia2 = c0fiaLIZ;
                c0fiaLIZ = C0FIB.LIZ(c0fiaLIZ, c0fia3.LIZ, c0fia3.LIZIZ, c0fia3.LIZJ, c0fia3.LIZLLL, c0fia3.LJ, c0fia3.LJFF, c0fia3.LJI, c0fia3.LJII, c0fia3.LJIIIIZZ);
            }
            arrayList2.add(new C391860FHx(i5, i6, c0fiaLIZ));
            i4++;
            i3 = i6;
            c0fiaLIZ = c0fia2;
        }
        if (i3 != length) {
            c0fia = c0fiaLIZ;
            arrayList2.add(new C391860FHx(i3, length, c0fiaLIZ));
        } else {
            c0fia = c0fiaLIZ;
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new C391860FHx(0, 0, c0fiaLIZ));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i7 = 0;
        while (i7 < size2) {
            C391860FHx c391860FHx2 = (C391860FHx) arrayList2.get(i7);
            int i8 = c391860FHx2.LIZIZ;
            int i9 = c391860FHx2.LIZJ;
            if (i8 != i9) {
                strSubstring = c391850FHw.a.substring(i8, i9);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            if (i8 != i9 && (arrayList = c391850FHw.b) != 0) {
                if (i8 != 0 || i9 < c391850FHw.a.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    while (i < size3) {
                        Object obj = arrayList.get(i);
                        C391860FHx c391860FHx3 = (C391860FHx) obj;
                        if (C391840FHv.LIZIZ(i8, i9, c391860FHx3.LIZIZ, c391860FHx3.LIZJ)) {
                            arrayList4.add(obj);
                        }
                        i++;
                    }
                    arrayList = new ArrayList(arrayList4.size());
                    int size4 = arrayList4.size();
                    for (int i10 = 0; i10 < size4; i10++) {
                        C391860FHx c391860FHx4 = (C391860FHx) arrayList4.get(i10);
                        arrayList.add(new C391860FHx(RangesKt___RangesKt.coerceIn(c391860FHx4.LIZIZ, i8, i9) - i8, RangesKt___RangesKt.coerceIn(c391860FHx4.LIZJ, i8, i9) - i8, c391860FHx4.LIZ));
                    }
                }
                list2 = null;
                list3 = arrayList;
            } else {
                list2 = null;
                list3 = null;
            }
            new C391850FHw(strSubstring, list3, list2, list2);
            C0FIA c0fia4 = (C0FIA) c391860FHx2.LIZ;
            c0fia4 = c0fia4.LIZIZ == Integer.MIN_VALUE ? new C0FIA(c0fia4.LIZ, c0fia.LIZIZ, c0fia4.LIZJ, c0fia4.LIZLLL, c0fia4.LJ, c0fia4.LJFF, c0fia4.LJI, c0fia4.LJII, c0fia4.LJIIIIZZ) : c0fia4;
            C0FI9 c0fi9 = c0fi8.LIZ;
            C0FIA c0fia5 = c0fi8.LIZIZ;
            c0fia5.getClass();
            C0FI8 c0fi82 = new C0FI8(c0fi9, C0FIB.LIZ(c0fia5, c0fia4.LIZ, c0fia4.LIZIZ, c0fia4.LIZJ, c0fia4.LIZLLL, c0fia4.LJ, c0fia4.LJFF, c0fia4.LJI, c0fia4.LJII, c0fia4.LJIIIIZZ));
            List listEmptyList2 = list3 == null ? CollectionsKt__CollectionsKt.emptyList() : list3;
            List<C391860FHx<C0FIF>> list4 = this.LIZIZ;
            int i11 = c391860FHx2.LIZIZ;
            int i12 = c391860FHx2.LIZJ;
            ArrayList arrayList5 = new ArrayList(list4.size());
            int size5 = list4.size();
            for (int i13 = 0; i13 < size5; i13++) {
                C391860FHx<C0FIF> c391860FHx5 = list4.get(i13);
                C391860FHx<C0FIF> c391860FHx6 = c391860FHx5;
                if (C391840FHv.LIZIZ(i11, i12, c391860FHx6.LIZIZ, c391860FHx6.LIZJ)) {
                    arrayList5.add(c391860FHx5);
                }
            }
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int size6 = arrayList5.size();
            for (int i14 = 0; i14 < size6; i14++) {
                C391860FHx c391860FHx7 = (C391860FHx) arrayList5.get(i14);
                int i15 = c391860FHx7.LIZIZ;
                if (i11 <= i15 && c391860FHx7.LIZJ <= i12) {
                    arrayList6.add(new C391860FHx(i15 - i11, c391860FHx7.LIZJ - i11, c391860FHx7.LIZ));
                } else {
                    "placeholder can not overlap with paragraph.".toString();
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
                }
            }
            arrayList3.add(new C391740FHl(new C0FIU(c0fi82, interfaceC376370EiW, interfaceC371120Ea3, strSubstring, listEmptyList2, arrayList6), c391860FHx2.LIZIZ, c391860FHx2.LIZJ));
            i7++;
            i = 0;
        }
        this.LJ = arrayList3;
    }
}

package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.vlayout.LayoutHelper;
import com.bytedance.android.ec.vlayout.Range;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0My8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589890My8 {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final Context LIZ;
    public ECHybridListSectionVO LIZIZ;
    public ECHybridListStyleVO LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public final List<C589920MyB> LJII;
    public List<LayoutHelper> LJIIIIZZ;

    static {
        new Object() { // from class: X.0MyJ
        };
    }

    public final int LJFF() {
        List<ECHybridListItemVO> realItems = this.LIZIZ.getRealItems();
        if (realItems != null) {
            return realItems.size();
        }
        return -1;
    }

    public final int LJ() {
        Object objCreateFailure;
        if (this.LJIIIIZZ.isEmpty()) {
            return -1;
        }
        Object obj = null;
        try {
            Object obj2 = ((LayoutHelper) CollectionsKt___CollectionsKt.first((List) this.LJIIIIZZ)).getRange().LIZ;
            if (((Integer) obj2).intValue() < 0) {
                obj2 = null;
            }
            objCreateFailure = (Integer) obj2;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.abi.ecs19", "ranlow1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f A[PHI: r4
      0x007f: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:36:0x007c, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0OBa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.ec.vlayout.LayoutHelper> LIZJ() {
        /*
            r8 = this;
            java.util.List<com.bytedance.android.ec.vlayout.LayoutHelper> r0 = r8.LJIIIIZZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf
            java.util.List<com.bytedance.android.ec.vlayout.LayoutHelper> r0 = r8.LJIIIIZZ
            return r0
        Lf:
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO r5 = r8.LIZIZ
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO r7 = r5.getSectionStyle()
            r6 = 0
            if (r7 == 0) goto L7a
            java.lang.Double r3 = r7.f
            if (r3 == 0) goto L7a
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r2 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            android.content.Context r1 = r8.LIZ
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO r0 = r8.LIZJ
            if (r0 == 0) goto L78
            boolean r0 = r0.g
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L2a:
            int r4 = r2.LIZ(r3, r1, r0)
        L2e:
            java.lang.Double r3 = r7.e
            if (r3 == 0) goto L7f
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r2 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            android.content.Context r1 = r8.LIZ
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO r0 = r8.LIZJ
            if (r0 == 0) goto L40
            boolean r0 = r0.g
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
        L40:
            int r3 = r2.LIZ(r3, r1, r6)
        L44:
            boolean r0 = r5.isSlot()
            if (r0 == 0) goto L82
            int r1 = r5.getLayoutColumn()
            r0 = 2
            r2 = 0
            if (r1 == r0) goto L68
            r0 = 3
            if (r1 == r0) goto L68
            r0 = 4
            if (r1 == r0) goto L68
            r0 = 5
            if (r1 == r0) goto L68
            X.0OBa r1 = new X.0OBa
            r1.<init>(r4, r2)
        L60:
            java.util.List<com.bytedance.android.ec.vlayout.LayoutHelper> r0 = r8.LJIIIIZZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            return r0
        L68:
            X.0OBb r1 = new X.0OBb
            int r0 = r5.getLayoutColumn()
            r1.<init>(r0, r2)
            r1.LJIIJJI = r2
            r1.LJIILL = r3
            r1.LJIILLIIL = r4
            goto L60
        L78:
            r0 = r6
            goto L2a
        L7a:
            int r4 = r8.LJ
            if (r7 == 0) goto L7f
            goto L2e
        L7f:
            int r3 = r8.LIZLLL
            goto L44
        L82:
            java.util.List<X.0MyB> r0 = r8.LJII
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
        L8a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r2 = r3.next()
            X.0MyB r2 = (X.C589920MyB) r2
            boolean r0 = r2.LIZIZ()
            if (r0 == 0) goto L8a
            java.util.List<com.bytedance.android.ec.vlayout.LayoutHelper> r1 = r8.LJIIIIZZ
            X.0OBZ r0 = r8.LIZIZ(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            goto L8a
        La8:
            java.util.List<com.bytedance.android.ec.vlayout.LayoutHelper> r0 = r8.LJIIIIZZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C589890My8.LIZJ():java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII() {
        if (((ArrayList) this.LJII).size() != ((ArrayList) this.LJIIIIZZ).size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = this.LJII.size();
        for (int i = 0; i < size; i++) {
            C589920MyB c589920MyB = (C589920MyB) ((ArrayList) this.LJII).get(i);
            LayoutHelper layoutHelper = (LayoutHelper) ((ArrayList) this.LJIIIIZZ).get(i);
            if (!c589920MyB.LIZIZ() && layoutHelper.LJI() <= 0) {
                arrayList.add(c589920MyB);
                arrayList2.add(layoutHelper);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ArrayList) this.LJII).remove(it.next());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((ArrayList) this.LJIIIIZZ).remove(it2.next());
        }
        if (((ArrayList) this.LJII).size() > 1 && ((ArrayList) this.LJII).size() == ((ArrayList) this.LJIIIIZZ).size()) {
            if (this.LIZIZ.getType() == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("could not merge layout blocks in sticky section, blockCount = ");
                sb.append(((ArrayList) this.LJII).size());
                sb.append(", helperCount = ");
                sb.append(((ArrayList) this.LJIIIIZZ).size());
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            int i2 = ((C589920MyB) CollectionsKt___CollectionsKt.first((List) this.LJII)).LJ;
            int size2 = ((ArrayList) this.LJII).size();
            int i3 = 0;
            for (int i4 = 1; i4 < size2; i4++) {
                int i5 = ((C589920MyB) ((ArrayList) this.LJII).get(i4)).LJ;
                if (i5 != i2) {
                    arrayList3.add(new Range(Integer.valueOf(i3), Integer.valueOf(i4 - 1)));
                    i3 = i4;
                    i2 = i5;
                }
            }
            if (CollectionsKt___CollectionsKt.lastOrNull((List) arrayList3) == null || ((ArrayList) this.LJII).size() - 1 > i3) {
                arrayList3.add(new Range(Integer.valueOf(i3), Integer.valueOf(((ArrayList) this.LJII).size() - 1)));
            }
            for (int size3 = arrayList3.size() - 1; -1 < size3; size3--) {
                Range range = (Range) arrayList3.get(size3);
                if (((Number) range.LIZIZ).intValue() > ((Number) range.LIZ).intValue()) {
                    int size4 = this.LJII.size();
                    T t2 = range.LIZ;
                    Intrinsics.checkNotNullExpressionValue(t2, "getLower(...)");
                    int iIntValue = ((Number) t2).intValue();
                    if (iIntValue >= 0 && iIntValue < size4) {
                        int size5 = this.LJII.size();
                        T t3 = range.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(t3, "getUpper(...)");
                        int iIntValue2 = ((Number) t3).intValue();
                        if (iIntValue2 >= 0 && iIntValue2 < size5) {
                            List<C589920MyB> list = this.LJII;
                            T t4 = range.LIZ;
                            Intrinsics.checkNotNullExpressionValue(t4, "getLower(...)");
                            C589920MyB c589920MyB2 = (C589920MyB) ((ArrayList) list).get(((Number) t4).intValue());
                            List<C589920MyB> list2 = this.LJII;
                            T t5 = range.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(t5, "getUpper(...)");
                            C589920MyB c589920MyB3 = (C589920MyB) ((ArrayList) list2).get(((Number) t5).intValue());
                            List<LayoutHelper> list3 = this.LJIIIIZZ;
                            T t6 = range.LIZ;
                            Intrinsics.checkNotNullExpressionValue(t6, "getLower(...)");
                            LayoutHelper layoutHelper2 = (LayoutHelper) ((ArrayList) list3).get(((Number) t6).intValue());
                            int i6 = c589920MyB3.LIZJ - c589920MyB2.LIZJ;
                            if (c589920MyB2.LIZIZ() && c589920MyB3.LIZIZ() && i6 > 0) {
                                T t7 = layoutHelper2.getRange().LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(t7, "getUpper(...)");
                                int iIntValue3 = ((Number) t7).intValue();
                                T t8 = layoutHelper2.getRange().LIZ;
                                Intrinsics.checkNotNullExpressionValue(t8, "getLower(...)");
                                int iIntValue4 = ((Number) t8).intValue();
                                if (iIntValue4 >= 0 && iIntValue4 <= iIntValue3) {
                                    int iIntValue5 = ((Number) range.LIZ).intValue() + 1;
                                    T t9 = range.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(t9, "getUpper(...)");
                                    int iIntValue6 = ((Number) t9).intValue();
                                    if (iIntValue5 <= iIntValue6) {
                                        while (true) {
                                            C589920MyB next = (C589920MyB) ((ArrayList) this.LJII).get(iIntValue5);
                                            Intrinsics.checkNotNullParameter(next, "next");
                                            if (c589920MyB2.LIZIZ() && next.LIZIZ() && next.LIZIZ - 1 == c589920MyB2.LIZJ) {
                                                c589920MyB2.LIZJ = next.LIZJ;
                                                c589920MyB2.LIZLLL += next.LIZLLL;
                                            }
                                            if (iIntValue5 == iIntValue6) {
                                                break;
                                            } else {
                                                iIntValue5++;
                                            }
                                        }
                                    }
                                    layoutHelper2.LJIILLIIL(c589920MyB2.LIZJ());
                                    if (layoutHelper2 instanceof C619400OBb) {
                                        C619400OBb c619400OBb = (C619400OBb) layoutHelper2;
                                        T t10 = c619400OBb.getRange().LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(t10, "getUpper(...)");
                                        C589900My9.LIZ(c619400OBb, ((Number) t10).intValue());
                                    }
                                    T t11 = layoutHelper2.getRange().LIZ;
                                    Intrinsics.checkNotNullExpressionValue(t11, "getLower(...)");
                                    layoutHelper2.LJIIZILJ(((Number) t11).intValue(), (((Number) layoutHelper2.getRange().LIZ).intValue() + c589920MyB2.LIZJ()) - 1);
                                    T t12 = range.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(t12, "getUpper(...)");
                                    int iIntValue7 = ((Number) t12).intValue();
                                    int iIntValue8 = ((Number) range.LIZ).intValue() + 1;
                                    if (iIntValue8 <= iIntValue7) {
                                        while (true) {
                                            ((ArrayList) this.LJII).remove(iIntValue7);
                                            ((ArrayList) this.LJIIIIZZ).remove(iIntValue7);
                                            if (iIntValue7 != iIntValue8) {
                                                iIntValue7--;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3 */
    public final Pair<List<LayoutHelper>, List<LayoutHelper>> LIZ(List<? extends ECHybridListItemVO> items) {
        int size;
        int size2;
        ECHybridListItemVO eCHybridListItemVO;
        Intrinsics.checkNotNullParameter(items, "items");
        Integer spanSize = null;
        if (items.isEmpty()) {
            return null;
        }
        ECHybridListSectionVO eCHybridListSectionVO = this.LIZIZ;
        ArrayList<ECHybridListItemVO> items2 = eCHybridListSectionVO.getItems();
        if (items2 != null) {
            size = items2.size();
        } else {
            size = -1;
        }
        int size3 = ((ArrayList) this.LJII).size();
        ArrayList arrayList = new ArrayList(this.LJIIIIZZ);
        if (size > 0 && size3 > 0) {
            ArrayList<ECHybridListItemVO> items3 = eCHybridListSectionVO.getItems();
            if (items3 != null) {
                items3.addAll(items);
            }
            ArrayList<ECHybridListItemVO> items4 = eCHybridListSectionVO.getItems();
            if (items4 == null || (size2 = items4.size()) <= 0) {
                return null;
            }
            int layoutColumn = eCHybridListSectionVO.getLayoutColumn();
            if (layoutColumn != 2 && layoutColumn != 3 && layoutColumn != 4 && layoutColumn != 5) {
                int i = size2 - 1;
                if (i >= size) {
                    ((ArrayList) this.LJII).add(new C589920MyB(size, i, size2 - LJFF(), 1, null));
                }
            } else {
                ArrayList<ECHybridListItemVO> items5 = eCHybridListSectionVO.getItems();
                if (items5 != null && (eCHybridListItemVO = items5.get(size)) != null) {
                    spanSize = eCHybridListItemVO.getSpanSize();
                }
                int i2 = 0;
                int i3 = size;
                while (size < size2) {
                    ArrayList<ECHybridListItemVO> items6 = eCHybridListSectionVO.getItems();
                    Intrinsics.checkNotNull(items6);
                    ECHybridListItemVO eCHybridListItemVO2 = items6.get(size);
                    Intrinsics.checkNotNullExpressionValue(eCHybridListItemVO2, "get(...)");
                    ECHybridListItemVO eCHybridListItemVO3 = eCHybridListItemVO2;
                    boolean zLJIILIIL = i2;
                    if (eCHybridListItemVO3.LJIILIIL()) {
                        zLJIILIIL = i2 + 1;
                    }
                    Integer spanSize2 = eCHybridListItemVO3.getSpanSize();
                    if (!Intrinsics.areEqual(spanSize2, spanSize)) {
                        ((ArrayList) this.LJII).add(new C589920MyB(i3, size - 1, zLJIILIIL ? 1 : 0, eCHybridListSectionVO.getLayoutColumn(), spanSize));
                        zLJIILIIL = eCHybridListItemVO3.LJIILIIL();
                        i3 = size;
                        spanSize = spanSize2;
                    }
                    size++;
                    i2 = zLJIILIIL;
                }
                if (CollectionsKt___CollectionsKt.lastOrNull((List) this.LJII) == null) {
                    ((ArrayList) this.LJII).add(new C589920MyB(i3, size2 - 1, i2, eCHybridListSectionVO.getLayoutColumn(), spanSize));
                } else {
                    int i4 = size2 - 1;
                    if (i4 >= i3) {
                        ((ArrayList) this.LJII).add(new C589920MyB(i3, i4, i2, eCHybridListSectionVO.getLayoutColumn(), spanSize));
                    }
                }
            }
            int size4 = ((ArrayList) this.LJII).size();
            while (size3 < size4) {
                ((ArrayList) this.LJIIIIZZ).add(LIZIZ((C589920MyB) ((ArrayList) this.LJII).get(size3)));
                size3++;
            }
            LJII();
            return new Pair<>(arrayList, this.LJIIIIZZ);
        }
        eCHybridListSectionVO.setItems(new ArrayList<>(items));
        LJIIIIZZ(eCHybridListSectionVO, this.LIZJ);
        LIZJ();
        return new Pair<>(arrayList, this.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014d A[PHI: r7
      0x014d: PHI (r7v1 int) = (r7v0 int), (r7v9 int) binds: [B:88:0x0149, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0MyC] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.0NBs, X.0OBZ] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0OBZ LIZIZ(X.C589920MyB r10) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C589890My8.LIZIZ(X.0MyB):X.0OBZ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(int i, int i2) {
        if (((ArrayList) this.LJII).size() != ((ArrayList) this.LJIIIIZZ).size()) {
            return;
        }
        int size = ((ArrayList) this.LJII).size();
        for (int i3 = i2; i3 < size; i3++) {
            C589920MyB c589920MyB = (C589920MyB) ((ArrayList) this.LJII).get(i3);
            if (i2 > 0 && c589920MyB.LIZIZ()) {
                c589920MyB.LIZIZ += i;
                c589920MyB.LIZJ += i;
            }
            LayoutHelper layoutHelper = (LayoutHelper) ((ArrayList) this.LJIIIIZZ).get(i3);
            layoutHelper.LJIIZILJ(((Number) layoutHelper.getRange().LIZ).intValue() + i, ((Number) layoutHelper.getRange().LIZIZ).intValue() + i);
            if (layoutHelper instanceof C619400OBb) {
                C619400OBb c619400OBb = (C619400OBb) layoutHelper;
                Intrinsics.checkNotNullParameter(c619400OBb, "<this>");
                int[] iArr = c619400OBb.LJIJJLI.LIZ;
                if (iArr != null) {
                    Integer num = (Integer) c619400OBb.getRange().LIZ;
                    int iIntValue = num.intValue() + i;
                    if (iIntValue >= 0) {
                        Intrinsics.checkNotNull(num);
                        System.arraycopy(iArr, num.intValue(), iArr, iIntValue, iArr.length - num.intValue());
                    }
                }
            }
        }
    }

    public final Pair LJI(int i, ECHybridListItemVO item) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList<ECHybridListItemVO> items = this.LIZIZ.getItems();
        if (items != null) {
            iIndexOf = items.indexOf(item);
        } else {
            iIndexOf = -1;
        }
        if (iIndexOf < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.LJIIIIZZ);
        ArrayList<ECHybridListItemVO> items2 = this.LIZIZ.getItems();
        if (items2 != null) {
            items2.remove(iIndexOf);
        }
        if (item.LJIILIIL()) {
            return null;
        }
        Iterator it = ((ArrayList) this.LJII).iterator();
        int i2 = -1;
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C589920MyB c589920MyB = (C589920MyB) next;
            int i5 = c589920MyB.LIZIZ;
            if (iIndexOf <= c589920MyB.LIZJ && i5 <= iIndexOf) {
                i2 = i3;
            }
            i3 = i4;
        }
        if ((i2 < 0 || i2 >= ((ArrayList) this.LJIIIIZZ).size()) && ((ArrayList) this.LJII).size() == ((ArrayList) this.LJIIIIZZ).size()) {
            return null;
        }
        C589920MyB c589920MyB2 = (C589920MyB) ((ArrayList) this.LJII).get(i2);
        LayoutHelper layoutHelper = (LayoutHelper) ((ArrayList) this.LJIIIIZZ).get(i2);
        c589920MyB2.LIZ(item);
        C589900My9.LIZIZ(layoutHelper);
        if (layoutHelper instanceof C619400OBb) {
            C589900My9.LIZ((C619400OBb) layoutHelper, i - 1);
        }
        LIZLLL(-1, i2 + 1);
        LJII();
        return new Pair(arrayList, this.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    public final void LJIIIIZZ(ECHybridListSectionVO eCHybridListSectionVO, ECHybridListStyleVO eCHybridListStyleVO) {
        int iLIZ;
        int iLIZ2;
        int iLIZ3;
        int iLIZ4;
        int size;
        Integer spanSize;
        int i;
        ECHybridListItemVO eCHybridListItemVO;
        Double d;
        Double d2;
        Double d3;
        Double d4;
        this.LIZIZ = eCHybridListSectionVO;
        this.LIZJ = eCHybridListStyleVO;
        int i2 = 0;
        if (eCHybridListStyleVO != null && (d4 = eCHybridListStyleVO.e) != null) {
            iLIZ = ECDensityUtil.INSTANCE.LIZ(d4, this.LIZ, Boolean.valueOf(eCHybridListStyleVO.g));
        } else {
            iLIZ = 0;
        }
        this.LIZLLL = iLIZ;
        if (eCHybridListStyleVO != null && (d3 = eCHybridListStyleVO.f) != null) {
            iLIZ2 = ECDensityUtil.INSTANCE.LIZ(d3, this.LIZ, Boolean.valueOf(eCHybridListStyleVO.g));
        } else {
            iLIZ2 = 0;
        }
        this.LJ = iLIZ2;
        if (eCHybridListStyleVO != null && (d2 = eCHybridListStyleVO.a) != null) {
            iLIZ3 = ECDensityUtil.INSTANCE.LIZ(d2, this.LIZ, Boolean.valueOf(eCHybridListStyleVO.g));
        } else {
            iLIZ3 = 0;
        }
        this.LJFF = iLIZ3;
        if (eCHybridListStyleVO != null && (d = eCHybridListStyleVO.b) != null) {
            iLIZ4 = ECDensityUtil.INSTANCE.LIZ(d, this.LIZ, Boolean.valueOf(eCHybridListStyleVO.g));
        } else {
            iLIZ4 = 0;
        }
        this.LJI = iLIZ4;
        ((ArrayList) this.LJII).clear();
        this.LJIIIIZZ = new ArrayList();
        ArrayList<ECHybridListItemVO> items = eCHybridListSectionVO.getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = -1;
        }
        if (!eCHybridListSectionVO.isSlot() && size > 0) {
            int layoutColumn = eCHybridListSectionVO.getLayoutColumn();
            if (layoutColumn != 2 && layoutColumn != 3 && layoutColumn != 4 && layoutColumn != 5) {
                ((ArrayList) this.LJII).add(new C589920MyB(0, size - 1, size - LJFF(), 1, null));
                return;
            }
            ArrayList<ECHybridListItemVO> items2 = eCHybridListSectionVO.getItems();
            if (items2 != null && (eCHybridListItemVO = (ECHybridListItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) items2)) != null) {
                spanSize = eCHybridListItemVO.getSpanSize();
            } else {
                spanSize = null;
            }
            ArrayList<ECHybridListItemVO> items3 = eCHybridListSectionVO.getItems();
            if (items3 != null) {
                Iterator<ECHybridListItemVO> it = items3.iterator();
                i = 0;
                int i3 = 0;
                while (it.hasNext()) {
                    ECHybridListItemVO next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ECHybridListItemVO eCHybridListItemVO2 = next;
                    boolean zLJIILIIL = i2;
                    if (eCHybridListItemVO2.LJIILIIL()) {
                        zLJIILIIL = i2 + 1;
                    }
                    Integer spanSize2 = eCHybridListItemVO2.getSpanSize();
                    if (!Intrinsics.areEqual(spanSize2, spanSize)) {
                        ((ArrayList) this.LJII).add(new C589920MyB(i, i3 - 1, zLJIILIIL ? 1 : 0, eCHybridListSectionVO.getLayoutColumn(), spanSize));
                        zLJIILIIL = eCHybridListItemVO2.LJIILIIL();
                        spanSize = spanSize2;
                        i = i3;
                    }
                    i3 = i4;
                    i2 = zLJIILIIL;
                }
            } else {
                i2 = 0;
                i = 0;
            }
            if (CollectionsKt___CollectionsKt.lastOrNull((List) this.LJII) == null) {
                ((ArrayList) this.LJII).add(new C589920MyB(0, size - 1, i2, eCHybridListSectionVO.getLayoutColumn(), spanSize));
                return;
            }
            int i5 = size - 1;
            if (i5 < i) {
                return;
            }
            ((ArrayList) this.LJII).add(new C589920MyB(i, i5, i2, eCHybridListSectionVO.getLayoutColumn(), spanSize));
            return;
        }
        ((ArrayList) this.LJII).add(new C589920MyB(-1, -1, -1, eCHybridListSectionVO.getLayoutColumn(), null));
    }

    public C589890My8(Context context, ECHybridListSectionVO sectionVO, ECHybridListStyleVO eCHybridListStyleVO) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionVO, "sectionVO");
        this.LIZ = context;
        this.LIZIZ = sectionVO;
        this.LIZJ = eCHybridListStyleVO;
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        LJIIIIZZ(this.LIZIZ, this.LIZJ);
    }
}

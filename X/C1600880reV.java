package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.IHeatChangeController;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0reV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600880reV extends AbstractC1600990reg<C1600910reY> implements InterfaceC1598720rb1 {
    public final InterfaceC1144304Sw<C1600270rdW> LIZ;
    public final InterfaceC1144304Sw<C1600290rdY> LIZIZ;
    public C1600930rea LIZJ;
    public final C1600890reW LIZLLL;
    public final C1600890reW LJ;
    public final List<C1600910reY> LJFF;
    public final List<C1600910reY> LJI;
    public int[] LJII;
    public int[] LJIIIIZZ;
    public final C1600970ree LJIIIZ;

    @Override // X.InterfaceC1598720rb1
    public final IHeatChangeController.DanmakuHeat LIZ() {
        return this.LJ.LJFF;
    }

    @Override // X.InterfaceC1601970rgG
    public final boolean LJFF() {
        if ((!this.LJFF.isEmpty()) || (!this.LJI.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1598720rb1
    public final int LIZLLL() {
        C1600890reW c1600890reW = this.LIZLLL;
        int i = c1600890reW.LIZLLL.LIZ.LJI;
        int i2 = 0;
        for (int i3 = 0; i3 < i && !c1600890reW.LJIIIIZZ(i3); i3++) {
            if (c1600890reW.LIZIZ.get(i3).LIZIZ) {
                i2++;
            }
        }
        return i2;
    }

    @Override // X.InterfaceC1598720rb1
    public final boolean LIZIZ() {
        C1600890reW c1600890reW = this.LJ;
        int i = C1598960rbP.LIZ[c1600890reW.LJFF.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    C1600890reW c1600890reW2 = c1600890reW.LJ;
                    int size = c1600890reW2.LIZIZ.size();
                    boolean z = true;
                    for (int i2 = 0; i2 < size; i2++) {
                        if (c1600890reW2.LIZIZ.get(i2).LIZLLL() && z) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    int size2 = c1600890reW2.LIZIZ.size();
                    boolean z2 = true;
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (c1600890reW2.LIZIZ.get(i3).LJ() && z2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (!z && !z2) {
                        c1600890reW.LJFF = IHeatChangeController.DanmakuHeat.MEDIUM;
                        c1600890reW.LJ.LJI();
                        return true;
                    }
                }
                return true;
            }
            c1600890reW.LJ.LJI();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1598720rb1
    public final boolean LIZJ() {
        C1600890reW c1600890reW = this.LJ;
        int i = C1598960rbP.LIZ[c1600890reW.LJFF.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return false;
                    }
                } else if (!c1600890reW.LJ.LIZLLL()) {
                    c1600890reW.LJFF = IHeatChangeController.DanmakuHeat.HIGH_MAX;
                    return false;
                }
            } else if (!c1600890reW.LJ.LJII()) {
                c1600890reW.LJFF = IHeatChangeController.DanmakuHeat.HIGH;
                if (!c1600890reW.LJ.LIZLLL()) {
                    c1600890reW.LJFF = IHeatChangeController.DanmakuHeat.HIGH_MAX;
                    return false;
                }
            }
            return true;
        }
        if (c1600890reW.LJ.LJII()) {
            c1600890reW.LJFF = IHeatChangeController.DanmakuHeat.MEDIUM;
            return true;
        }
        return false;
    }

    public final void LJII(C1600930rea newConfig) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C1600890reW c1600890reW = this.LIZLLL;
        c1600890reW.getClass();
        int i2 = c1600890reW.LIZLLL.LIZ.LJI;
        int i3 = newConfig.LJI;
        if (i3 > i2) {
            int i4 = i3 - i2;
            int i5 = C1598960rbP.LIZ[c1600890reW.LJFF.ordinal()];
            if (i5 != 1 && i5 != 2) {
                int size = c1600890reW.LIZIZ.size();
                int i6 = i4 + size;
                while (size < i6) {
                    c1600890reW.LIZIZ.add(new C1600810reO(size, true, false, c1600890reW));
                    size++;
                }
            } else {
                int size2 = c1600890reW.LIZIZ.size();
                int i7 = i4 + size2;
                while (size2 < i7) {
                    ArrayList<AbstractC1600940reb> arrayList = c1600890reW.LIZIZ;
                    if (size2 % 2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new C1600810reO(size2, z, false, c1600890reW));
                    size2++;
                }
            }
        } else if (i2 < i3 && (i = i2 - i3) < c1600890reW.LIZIZ.size()) {
            for (i = i2 - i3; i > 0; i--) {
                c1600890reW.LIZIZ.remove(r1.size() - 1);
            }
        }
        C1601170rey c1601170rey = c1600890reW.LIZLLL;
        c1601170rey.getClass();
        c1601170rey.LIZ = newConfig;
        int size3 = c1600890reW.LIZIZ.size();
        int[] iArr = new int[size3];
        for (int i8 = 0; i8 < size3; i8++) {
            iArr[i8] = i8;
        }
        c1600890reW.LJIIIZ(iArr);
        this.LIZJ = newConfig;
    }

    public final void LJI(C1600910reY c1600910reY, int[] iArr) {
        if (c1600910reY.LJIIIIZZ() == DanmakuType.Privilege) {
            if (c1600910reY.LJIIL()) {
                this.LIZLLL.LJFF(this.LJII);
            } else {
                this.LIZLLL.LJFF(iArr);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0191  */
    @Override // X.InterfaceC1601970rgG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C1602240rgh r13, float r14, kotlin.jvm.functions.Function0 r15) {
        /*
            Method dump skipped, instructions count: 1001
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1600880reV.LJ(X.0rgh, float, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0ree] */
    public C1600880reV(final C1601170rey initialConfig, InterfaceC1144304Sw privilegeDanmakuSettingSupplier, InterfaceC1144304Sw officialDanmakuSettingSupplier, boolean z, int i) {
        final C1601330rfE linePriorityStrategy;
        new InterfaceC1601970rgG<T>(initialConfig) { // from class: X.0reg
            {
                Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
            }
        };
        if ((i & 8) != 0) {
            linePriorityStrategy = C1601330rfE.LIZ;
        } else {
            linePriorityStrategy = null;
        }
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        Intrinsics.checkNotNullParameter(privilegeDanmakuSettingSupplier, "privilegeDanmakuSettingSupplier");
        Intrinsics.checkNotNullParameter(officialDanmakuSettingSupplier, "officialDanmakuSettingSupplier");
        Intrinsics.checkNotNullParameter(linePriorityStrategy, "linePriorityStrategy");
        this.LIZ = privilegeDanmakuSettingSupplier;
        this.LIZIZ = officialDanmakuSettingSupplier;
        this.LIZJ = initialConfig.LIZ;
        C1600890reW c1600890reW = new C1600890reW(initialConfig, z);
        this.LIZLLL = c1600890reW;
        this.LJ = c1600890reW.LJ;
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        this.LJII = ((C1600270rdW) privilegeDanmakuSettingSupplier.get()).LJ;
        this.LJIIIIZZ = ((C1600290rdY) officialDanmakuSettingSupplier.get()).LIZLLL;
        this.LJIIIZ = new Comparator<Integer>() { // from class: X.0ree
            @Override // java.util.Comparator
            public final int compare(Integer num, Integer num2) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                float fLIZIZ = this.a.LIZLLL.LIZIZ(iIntValue);
                float fLIZIZ2 = this.a.LIZLLL.LIZIZ(iIntValue2);
                float f = 0;
                float f2 = 6;
                if (fLIZIZ < f - UtilityKotlinExtentionsKt.LJIIIZ(f2)) {
                    fLIZIZ = 0.0f;
                }
                if (fLIZIZ2 < f - UtilityKotlinExtentionsKt.LJIIIZ(f2)) {
                    fLIZIZ2 = 0.0f;
                }
                if (fLIZIZ == fLIZIZ2) {
                    int iLIZ = linePriorityStrategy.LIZ(iIntValue, 0);
                    int iLIZ2 = linePriorityStrategy.LIZ(iIntValue2, 0);
                    if (iLIZ == iLIZ2) {
                        return MathKt__MathJVMKt.getSign(iIntValue - iIntValue2);
                    }
                    return MathKt__MathJVMKt.getSign(iLIZ2 - iLIZ);
                }
                return MathKt__MathJVMKt.getSign((int) (fLIZIZ - fLIZIZ2));
            }
        };
    }
}

package X;

import com.GlobalProxyLancet;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC650700PXl {
    public final C650710PXm a;

    public AbstractC650700PXl(C650710PXm processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.a = processor;
    }

    public final void LIZ(int i, String strInfo, JSONObject info) {
        int iIntValue;
        boolean z;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(strInfo, "strInfo");
        C650710PXm c650710PXm = this.a;
        c650710PXm.getClass();
        if (System.currentTimeMillis() - c650710PXm.LJFF > c650710PXm.LJ) {
            c650710PXm.LIZIZ.clear();
        }
        c650710PXm.LJFF = System.currentTimeMillis();
        Iterator<InterfaceC497810JXk> it = c650710PXm.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC497810JXk next = it.next();
            Pair<String, Integer> pairLIZ = next.LIZ(info);
            if (pairLIZ == null) {
                next.LIZIZ(strInfo);
            } else {
                String first = pairLIZ.getFirst();
                Integer num = c650710PXm.LIZIZ.get(first);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                int iIntValue4 = pairLIZ.getSecond().intValue();
                if (c650710PXm.LJIJ) {
                    if (i != 1) {
                        if (i == 2) {
                            if (iIntValue4 > c650710PXm.LJIILJJIL) {
                                Integer num2 = c650710PXm.LJIIIZ;
                                if (num2 != null) {
                                    iIntValue3 = num2.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                if (iIntValue4 > iIntValue3) {
                                    c650710PXm.LJI++;
                                    if (c650710PXm.LJIIJ == null) {
                                        c650710PXm.LJIIJ = Integer.valueOf(iIntValue4);
                                    }
                                }
                            }
                            c650710PXm.LJIILJJIL = iIntValue4;
                        }
                    } else {
                        if (iIntValue4 > c650710PXm.LJIILL) {
                            Integer num3 = c650710PXm.LJIIIZ;
                            if (num3 != null) {
                                iIntValue2 = num3.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            if (iIntValue4 > iIntValue2) {
                                c650710PXm.LJII++;
                                if (c650710PXm.LJIIJJI == null) {
                                    c650710PXm.LJIIJJI = Integer.valueOf(iIntValue4);
                                }
                            }
                        }
                        c650710PXm.LJIILL = iIntValue4;
                    }
                    int i2 = iIntValue4 - c650710PXm.LJIILLIIL;
                    if (2 <= i2 && i2 < 60) {
                        c650710PXm.LJIIZILJ += i2;
                    }
                    if (c650710PXm.LJIIIZ == null) {
                        c650710PXm.LJIIIZ = Integer.valueOf(iIntValue4);
                    }
                    c650710PXm.LJIIIIZZ = iIntValue4;
                } else {
                    if (System.currentTimeMillis() - c650710PXm.LJIJI > 5000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c650710PXm.LJIJ = z;
                }
                if (iIntValue >= iIntValue4 && iIntValue - iIntValue4 <= c650710PXm.LIZJ) {
                    if (i == 1) {
                        c650710PXm.LJIILIIL++;
                    } else {
                        c650710PXm.LJIIL++;
                    }
                } else {
                    c650710PXm.LJIILLIIL = iIntValue4;
                    c650710PXm.LIZIZ.put(first, Integer.valueOf(iIntValue4));
                    if (i == 2) {
                        next.LIZIZ(strInfo);
                    } else {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(info);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        next.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
            }
        }
    }
}

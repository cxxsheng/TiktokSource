package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.06cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1690206cr {
    public static InterfaceC1691406d3 LIZ;
    public static final ArrayList<InterfaceC1693106dK> LIZIZ = new ArrayList<>();
    public static View LIZJ;
    public static int LIZLLL;
    public static Integer LJ;
    public static ViewGroup LJFF;
    public static ViewGroup.LayoutParams LJI;
    public static View LJII;
    public static Integer LJIIIIZZ;
    public static ViewGroup LJIIIZ;
    public static ViewGroup.LayoutParams LJIIJ;
    public static View LJIIJJI;
    public static Integer LJIIL;
    public static ViewGroup LJIILIIL;
    public static ViewGroup.LayoutParams LJIILJJIL;

    public static void LIZ() {
        ViewGroup viewGroupV;
        int iIntValue;
        ViewGroup viewGroupLLLZLZ;
        int iIntValue2;
        ViewGroup viewGroupLLZZJLIL;
        InterfaceC1691406d3 interfaceC1691406d3 = LIZ;
        if (interfaceC1691406d3 != null && LIZJ != null && LJII != null && LJIIJJI != null) {
            int iIntValue3 = 0;
            if (interfaceC1691406d3.isShowing()) {
                InterfaceC1691406d3 interfaceC1691406d32 = LIZ;
                if (interfaceC1691406d32 != null) {
                    interfaceC1691406d32.s();
                }
                Iterator<InterfaceC1693106dK> it = LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onHide();
                }
                if (LJII != null) {
                    InterfaceC1691406d3 interfaceC1691406d33 = LIZ;
                    if (interfaceC1691406d33 != null && (viewGroupLLZZJLIL = interfaceC1691406d33.LLZZJLIL()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLLZZJLIL);
                    }
                    View view = LJII;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, LJIIJ);
                    }
                    ViewGroup viewGroup = LJIIIZ;
                    if (viewGroup != null) {
                        View view2 = LJII;
                        Integer num = LJIIIIZZ;
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        viewGroup.addView(view2, iIntValue2);
                    }
                }
                if (LJIIJJI != null) {
                    InterfaceC1691406d3 interfaceC1691406d34 = LIZ;
                    if (interfaceC1691406d34 != null && (viewGroupLLLZLZ = interfaceC1691406d34.LLLZLZ()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLLLZLZ);
                    }
                    View view3 = LJIIJJI;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, LJIILJJIL);
                    }
                    ViewGroup viewGroup2 = LJIILIIL;
                    if (viewGroup2 != null) {
                        View view4 = LJIIJJI;
                        Integer num2 = LJIIL;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        viewGroup2.addView(view4, iIntValue);
                    }
                }
                if (LIZJ != null) {
                    InterfaceC1691406d3 interfaceC1691406d35 = LIZ;
                    if (interfaceC1691406d35 != null && (viewGroupV = interfaceC1691406d35.v()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupV);
                    }
                    View view5 = LIZJ;
                    if (view5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, LJI);
                    }
                    ViewGroup viewGroup3 = LJFF;
                    if (viewGroup3 != null) {
                        View view6 = LIZJ;
                        Integer num3 = LJ;
                        if (num3 != null) {
                            iIntValue3 = num3.intValue();
                        }
                        viewGroup3.addView(view6, iIntValue3);
                    }
                }
            }
        }
    }
}

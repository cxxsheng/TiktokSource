package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.06da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1694706da {
    public static InterfaceC1694806db LIZ;
    public static View LIZJ;
    public static Integer LIZLLL;
    public static ViewGroup LJ;
    public static ViewGroup.LayoutParams LJFF;
    public static View LJI;
    public static Integer LJII;
    public static ViewGroup LJIIIIZZ;
    public static ViewGroup.LayoutParams LJIIIZ;
    public static View LJIIJ;
    public static Integer LJIIJJI;
    public static ViewGroup LJIIL;
    public static ViewGroup.LayoutParams LJIILIIL;
    public static final ArrayList<InterfaceC1694906dc> LIZIZ = new ArrayList<>();
    public static String LJIILJJIL = "";

    public static void LIZ() {
        ViewGroup viewGroupLLZZJLIL;
        int iIntValue;
        ViewGroup viewGroupLLLZLZ;
        int iIntValue2;
        ViewGroup viewGroupV;
        ALogger.e("VSLiveDetailService", "hideVSLiveDetail");
        InterfaceC1694806db interfaceC1694806db = LIZ;
        if (interfaceC1694806db != null && LIZJ != null && LJI != null && LJIIJ != null) {
            int iIntValue3 = 0;
            if (interfaceC1694806db.isShowing()) {
                InterfaceC1694806db interfaceC1694806db2 = LIZ;
                if (interfaceC1694806db2 != null) {
                    interfaceC1694806db2.s();
                }
                Iterator<InterfaceC1694906dc> it = LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onHide();
                }
                if (LIZJ != null) {
                    InterfaceC1694806db interfaceC1694806db3 = LIZ;
                    if (interfaceC1694806db3 != null && (viewGroupV = interfaceC1694806db3.v()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupV);
                    }
                    View view = LIZJ;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, LJFF);
                    }
                    ViewGroup viewGroup = LJ;
                    if (viewGroup != null) {
                        View view2 = LIZJ;
                        Integer num = LIZLLL;
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        viewGroup.addView(view2, iIntValue2);
                    }
                }
                if (LJIIJ != null) {
                    InterfaceC1694806db interfaceC1694806db4 = LIZ;
                    if (interfaceC1694806db4 != null && (viewGroupLLLZLZ = interfaceC1694806db4.LLLZLZ()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLLLZLZ);
                    }
                    View view3 = LJIIJ;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, LJIILIIL);
                    }
                    ViewGroup viewGroup2 = LJIIL;
                    if (viewGroup2 != null) {
                        View view4 = LJIIJ;
                        Integer num2 = LJIIJJI;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        viewGroup2.addView(view4, iIntValue);
                    }
                }
                if (LJI != null) {
                    InterfaceC1694806db interfaceC1694806db5 = LIZ;
                    if (interfaceC1694806db5 != null && (viewGroupLLZZJLIL = interfaceC1694806db5.LLZZJLIL()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLLZZJLIL);
                    }
                    View view5 = LJI;
                    if (view5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, LJIIIZ);
                    }
                    ViewGroup viewGroup3 = LJIIIIZZ;
                    if (viewGroup3 != null) {
                        View view6 = LJI;
                        Integer num3 = LJII;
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

package com.bytedance.android.ec.yata.view.render.screenmanager.popup;

import X.C0E3D;
import X.C0E6Y;
import X.C1A9A;
import X.C354170Dno;
import X.C363360E6h;
import X.InterfaceC2348551Gpm;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS877S0100000_46;

/* loaded from: classes53.dex */
public final class PopupScreenManager$createPopupCard$card$1 implements InterfaceC2348551Gpm {
    public final /* synthetic */ PopupScreenManager LIZ;
    public final /* synthetic */ IPopupConfig LIZIZ;

    @Override // X.InterfaceC2348551Gpm
    public final void LJI() {
        C0E6Y c0e6yLJIIZILJ;
        YaTaLog.INSTANCE.d("PopupScreenManager", new ALambdaS877S0100000_46(this, 13));
        String strLIZJ = this.LIZIZ.LIZJ();
        if (strLIZJ != null && (c0e6yLJIIZILJ = this.LIZ.LJ.LJIIZILJ(strLIZJ)) != null) {
            this.LIZ.LIZIZ().LJIIJJI(c0e6yLJIIZILJ, this.LIZIZ);
        }
    }

    @Override // X.InterfaceC2348551Gpm
    public final void LIZLLL(C1A9A c1a9a) {
        YaTaLog.INSTANCE.d("PopupScreenManager", new ALambdaS840S0100000_9(c1a9a, 7));
    }

    @Override // X.InterfaceC2348551Gpm
    public final void LIZJ(C1A9A c1a9a) {
        YaTaLog.INSTANCE.d("PopupScreenManager", new ALambdaS840S0100000_9(c1a9a, 4));
        ((ArrayList) this.LIZ.LIZIZ).add(c1a9a);
    }

    @Override // X.InterfaceC2348551Gpm
    public final void LIZ(C1A9A c1a9a) {
        YaTaLog.INSTANCE.d("PopupScreenManager", new ALambdaS840S0100000_9(c1a9a, 2));
        this.LIZ.getClass();
        Pair pairLIZLLL = PopupScreenManager.LIZLLL(c1a9a);
        if (pairLIZLLL != null) {
            this.LIZ.LIZIZ().LIZIZ((C0E6Y) pairLIZLLL.getFirst(), c1a9a.getConfig(), (Map) pairLIZLLL.getSecond());
        }
    }

    @Override // X.InterfaceC2348551Gpm
    public final void LIZIZ(C1A9A c1a9a) {
        YaTaLog.INSTANCE.d("PopupScreenManager", new ALambdaS840S0100000_9(c1a9a, 8));
        this.LIZ.getClass();
        Pair pairLIZLLL = PopupScreenManager.LIZLLL(c1a9a);
        if (pairLIZLLL != null) {
            this.LIZ.LIZIZ().LJFF((C0E6Y) pairLIZLLL.getFirst(), c1a9a.getConfig(), (Map) pairLIZLLL.getSecond());
        }
    }

    @Override // X.InterfaceC2348551Gpm
    public final void LJ(C1A9A c1a9a) {
        YaTaLog.INSTANCE.d("PopupScreenManager", new ALambdaS840S0100000_9(c1a9a, 3));
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.LJI.LIZ, R.id.ub7) == null) {
            PopupScreenManager popupScreenManager = this.LIZ;
            popupScreenManager.LJI.LIZ.addView(popupScreenManager.LIZ);
        }
        this.LIZ.LIZ.addView(c1a9a.optView());
        this.LIZ.getClass();
        Pair pairLIZLLL = PopupScreenManager.LIZLLL(c1a9a);
        if (pairLIZLLL != null) {
            Map map = (Map) pairLIZLLL.getSecond();
            String strLIZLLL = c1a9a.getConfig().LIZLLL();
            C363360E6h c363360E6h = this.LIZ.LJII;
            if (strLIZLLL != null) {
                Map<String, C354170Dno> map2 = c363360E6h.LIZLLL;
                boolean z = map.get("header") instanceof LinearLayout;
                Object obj = null;
                boolean z2 = map.get("footer") instanceof LinearLayout;
                Object obj2 = map.get("body");
                if (obj2 instanceof RecyclerView) {
                    obj = obj2;
                }
                map2.put(strLIZLLL, new C354170Dno((RecyclerView) obj));
                return;
            }
            c363360E6h.getClass();
        }
    }

    @Override // X.InterfaceC2348551Gpm
    public final void LJII(C1A9A c1a9a) {
        this.LIZ.getClass();
        Pair pairLIZLLL = PopupScreenManager.LIZLLL(c1a9a);
        if (pairLIZLLL != null) {
            this.LIZ.LIZIZ().LJIIIIZZ((C0E6Y) pairLIZLLL.getFirst(), c1a9a.getConfig(), (Map) pairLIZLLL.getSecond());
        }
        YaTaLog.INSTANCE.d("PopupScreenManager", new ALambdaS840S0100000_9(c1a9a, 6));
        ((ArrayList) this.LIZ.LIZIZ).remove(c1a9a);
        String strLIZLLL = c1a9a.getConfig().LIZLLL();
        if (strLIZLLL != null) {
            this.LIZ.LIZJ.add(strLIZLLL);
        }
    }

    @Override // X.InterfaceC2348551Gpm
    public final void LJFF(C1A9A c1a9a) {
        YaTaLog.INSTANCE.d("PopupScreenManager", new ALambdaS840S0100000_9(c1a9a, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ.LIZ, c1a9a.optView());
        if (this.LIZ.LIZ.getChildCount() == 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.LJI.LIZ, R.id.ub7) != null) {
            PopupScreenManager popupScreenManager = this.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(popupScreenManager.LJI.LIZ, popupScreenManager.LIZ);
        }
        String strLIZLLL = c1a9a.getConfig().LIZLLL();
        if (strLIZLLL != null) {
            this.LIZ.LIZJ.remove(strLIZLLL);
        }
        this.LIZ.getClass();
        Pair pairLIZLLL = PopupScreenManager.LIZLLL(c1a9a);
        if (pairLIZLLL != null) {
            this.LIZ.LIZIZ().LIZJ((C0E6Y) pairLIZLLL.getFirst(), c1a9a.getConfig(), (Map) pairLIZLLL.getSecond());
            C363360E6h c363360E6h = this.LIZ.LJII;
            if (strLIZLLL != null) {
                c363360E6h.LIZLLL.remove(strLIZLLL);
            } else {
                c363360E6h.getClass();
            }
        }
    }

    public PopupScreenManager$createPopupCard$card$1(PopupScreenManager popupScreenManager, C0E3D c0e3d) {
        this.LIZ = popupScreenManager;
        this.LIZIZ = c0e3d;
    }
}

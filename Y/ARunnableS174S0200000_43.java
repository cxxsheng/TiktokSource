package Y;

import X.AbstractC21156117jw;
import X.AnonymousClass1754;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C176D;
import X.C17HF;
import X.C17HH;
import X.C17HI;
import X.C17HO;
import X.C17K3;
import X.C20901916k2;
import X.C20903316kG;
import X.C20936016pX;
import X.C20952016s7;
import X.C21148617ij;
import X.InterfaceC20867216eR;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveLinkDialog;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ARunnableS174S0200000_43 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$0(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        ((ScreenLiveLinkDialog) aRunnableS174S0200000_43.l0).lambda$goToFragment$4((C17K3) aRunnableS174S0200000_43.l1);
    }

    public static final void run$1(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        ((ScreenLiveLinkDialog) aRunnableS174S0200000_43.l0).lambda$updateFragment$7((C17K3) aRunnableS174S0200000_43.l1);
    }

    public static final void run$7(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        ((RevLinkDialog) aRunnableS174S0200000_43.l0).lambda$updateFragment$7((AnonymousClass1754) aRunnableS174S0200000_43.l1);
    }

    public static final void run$8(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        ((RevLinkDialog) aRunnableS174S0200000_43.l0).lambda$goToFragment$4((AnonymousClass1754) aRunnableS174S0200000_43.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        C17HI c17hi = (C17HI) aRunnableS174S0200000_43.l0;
        c17hi.LIZ.LIZIZ((C17HH) aRunnableS174S0200000_43.l1);
    }

    public static final void run$4(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        C17HI c17hi = (C17HI) aRunnableS174S0200000_43.l0;
        c17hi.LIZ.LIZ((C17HH) aRunnableS174S0200000_43.l1);
    }

    public static final void run$6(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        ((C21148617ij) aRunnableS174S0200000_43.l0).Lg((AbstractC21156117jw) aRunnableS174S0200000_43.l1);
    }

    public static final void run$2(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        ((C17HF) aRunnableS174S0200000_43.l0).LIZ.LIZLLL.transition(new C17HO(aRunnableS174S0200000_43.l1), null);
    }

    public static final void run$5(ARunnableS174S0200000_43 aRunnableS174S0200000_43) {
        Map<String, String> mapEmptyMap;
        C176D c176d = (C176D) aRunnableS174S0200000_43.l0;
        View view = (View) aRunnableS174S0200000_43.l1;
        if (C20952016s7.LIZ.LIZ(c176d.isMobileHorizontal()) && !c176d.Q) {
            Intrinsics.checkNotNull(view);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ov1).getY() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iui).getY() < C1621630sBy.LIZIZ(c176d.wV())) {
                HashMap map = new HashMap();
                C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                if (c20903316kGLJJJJIZL != null) {
                    mapEmptyMap = c20903316kGLJJJJIZL.LJI();
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                map.putAll(mapEmptyMap);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_default_enlarge_item_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    c176d.Q = true;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    public ARunnableS174S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

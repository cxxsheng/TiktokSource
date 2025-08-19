package Y;

import X.C112J;
import X.C1231970i3U;
import X.C1BTA;
import X.C20175513qA;
import X.C20234513zg;
import X.C20234613zh;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.Observer;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.EnterFollowTabTrigger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes21.dex */
public class AObserverS257S0100000_27 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public AObserverS257S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObserverS257S0100000_27 aObserverS257S0100000_27, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObserverS257S0100000_27.l0;
        c1231970i3U.getClass();
        c1231970i3U.V0 = ((Integer) obj).intValue();
    }

    public static final void onChanged$1(AObserverS257S0100000_27 aObserverS257S0100000_27, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObserverS257S0100000_27.l0;
        Boolean bool = (Boolean) obj;
        c1231970i3U.getClass();
        if (bool != null) {
            c1231970i3U.u = bool.booleanValue();
        }
    }

    public static final void onChanged$5(AObserverS257S0100000_27 aObserverS257S0100000_27, Object obj) {
        C20234513zg c20234513zg = (C20234513zg) aObserverS257S0100000_27.l0;
        if (c20234513zg.C.il1(((Integer) obj).intValue()) == 1) {
            Bundle bundle = new Bundle();
            bundle.putInt("from_scene", 2);
            PopViewManager.LJIIIIZZ(c20234513zg, new String[]{"login_guide_from_scene"}, new AObjectS506S0100000_27(bundle, 5));
            PopViewManager.LJIIJJI(C112J.LIZIZ(c20234513zg.getActivity(), c20234513zg), EnterFollowTabTrigger.LIZ);
        }
    }

    public static final void onChanged$3(AObserverS257S0100000_27 aObserverS257S0100000_27, Object obj) {
        C20234613zh c20234613zh = (C20234613zh) aObserverS257S0100000_27.l0;
        Boolean bool = (Boolean) obj;
        if (c20234613zh.isViewValid()) {
            if (bool.booleanValue()) {
                if (c20234613zh.getCurrentAweme() != null && !c20234613zh.getCurrentAweme().getAid().equals(c20234613zh.V2)) {
                    c20234613zh.T2 = false;
                    c20234613zh.P2.set(false);
                    QmiHandler.removeCallbacks2(c20234613zh.H3, c20234613zh.H2);
                }
                if (!c20234613zh.P2.get() && !c20234613zh.T2) {
                    c20234613zh.P2.set(true);
                    c20234613zh.o3 = SystemClock.elapsedRealtime();
                    TransmitHandler transmitHandler = c20234613zh.H3;
                    ARunnableS363S0100000_27 aRunnableS363S0100000_27 = new ARunnableS363S0100000_27(c20234613zh, 43);
                    c20234613zh.H2 = aRunnableS363S0100000_27;
                    transmitHandler.postDelayed(aRunnableS363S0100000_27, c20234613zh.C3);
                    return;
                }
                return;
            }
            if (c20234613zh.T2) {
                c20234613zh.T2 = false;
            } else {
                QmiHandler.removeCallbacks2(c20234613zh.H3, c20234613zh.H2);
            }
            c20234613zh.P2.set(false);
            c20234613zh.o3 = 0L;
        }
    }

    public static final void onChanged$4(AObserverS257S0100000_27 aObserverS257S0100000_27, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObserverS257S0100000_27.l0;
        String str = (String) obj;
        c1231970i3U.getClass();
        if (!"PUBLISH".equals(str)) {
            if (c1231970i3U.LLLLIIL(str)) {
                if ((str.equals("HOME") && C1BTA.LIZIZ.LJIIL().equals("homepage_mall")) || C1BTA.LIZIZ.LJIIL().equals("homepage_hangout")) {
                    c1231970i3U.LLJZIJLIL(c1231970i3U.getCurrentAweme());
                }
                if (c1231970i3U.mPageResumed) {
                    if (!c1231970i3U.LLLLIIL(C1231970i3U.V1)) {
                        c1231970i3U.LLJZIJLIL(c1231970i3U.getCurrentAweme());
                    }
                } else {
                    return;
                }
            } else {
                c1231970i3U.LLJZIJLIL(null);
            }
            C1231970i3U.V1 = str;
        }
    }

    public static final void onChanged$2(AObserverS257S0100000_27 aObserverS257S0100000_27, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObserverS257S0100000_27.l0;
        Boolean bool = (Boolean) obj;
        if (c1231970i3U.isViewValid()) {
            if (bool.booleanValue()) {
                Aweme currentAweme = c1231970i3U.getCurrentAweme();
                if (currentAweme != null && currentAweme.getAid() != null && !c1231970i3U.A.equals(currentAweme.getAid())) {
                    c1231970i3U.z = false;
                    c1231970i3U.y.set(false);
                    QmiHandler.removeCallbacks2(c1231970i3U.F, c1231970i3U.x);
                }
                if (!c1231970i3U.y.get() && !c1231970i3U.z) {
                    c1231970i3U.y.set(true);
                    c1231970i3U.B = SystemClock.elapsedRealtime();
                    TransmitHandler transmitHandler = c1231970i3U.F;
                    ARunnableS363S0100000_27 aRunnableS363S0100000_27 = new ARunnableS363S0100000_27(c1231970i3U, 45);
                    c1231970i3U.x = aRunnableS363S0100000_27;
                    transmitHandler.postDelayed(aRunnableS363S0100000_27, c1231970i3U.C);
                    return;
                }
                return;
            }
            if (c1231970i3U.z) {
                c1231970i3U.z = false;
                C20175513qA.LIZ().LIZIZ(1);
            } else {
                QmiHandler.removeCallbacks2(c1231970i3U.F, c1231970i3U.x);
            }
            c1231970i3U.y.set(false);
            c1231970i3U.B = 0L;
        }
    }
}

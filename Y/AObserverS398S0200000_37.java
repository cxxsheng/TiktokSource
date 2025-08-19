package Y;

import X.C1908520zeh;
import X.C1912220zkf;
import X.C1915800zqR;
import X.C1916150zr0;
import X.C1916390zrO;
import X.InterfaceC1908160ze7;
import X.RunnableC1911220zj3;
import android.os.Bundle;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.common.plugin.DitoFpsPlugin;
import com.bytedance.locallife.dito.common.provider.DitoActionProvider;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.performance.DitoPagePerformancePlugin;
import com.bytedance.locallife.dito.plugin.DitoPresetSizePlugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class AObserverS398S0200000_37 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void onChanged$0(AObserverS398S0200000_37 aObserverS398S0200000_37, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (((Ref.IntRef) aObserverS398S0200000_37.l0).element != iIntValue) {
            InterfaceC1908160ze7 interfaceC1908160ze7 = ((DitoFpsPlugin) aObserverS398S0200000_37.l1).d;
            if (interfaceC1908160ze7 != null) {
                interfaceC1908160ze7.LIZIZ();
            }
            ((Ref.IntRef) aObserverS398S0200000_37.l0).element = iIntValue;
        }
    }

    public static final void onChanged$2(AObserverS398S0200000_37 aObserverS398S0200000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        QmiHandler.removeCallbacks2(((DitoFragment) aObserverS398S0200000_37.l0).eW().c, new RunnableC1911220zj3((Function0) aObserverS398S0200000_37.l1));
    }

    public static final void onChanged$4(AObserverS398S0200000_37 aObserverS398S0200000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoPresetSizePlugin) aObserverS398S0200000_37.l0).LJ().LJIIJ().removeObserver((com.ss.android.ugc.aweme.compat.nullable.Observer) aObserverS398S0200000_37.l1);
    }

    public static final void onChanged$5(AObserverS398S0200000_37 aObserverS398S0200000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TransmitHandler transmitHandler = ((DitoActionProvider) aObserverS398S0200000_37.l0).LIZJ;
        final BaseDitoView baseDitoView = (BaseDitoView) aObserverS398S0200000_37.l1;
        transmitHandler.postDelayed(new Runnable() { // from class: X.0zcH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1916390zrO.LIZ.i("dito_log", "destroy lynx instance load by load_headless_lynx action");
                    baseDitoView.onDestroy();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.pro4.DitoActionProvider$handleLoadHeadlessLynx$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C1916390zrO.LIZ.e("dito_log", "destroy lynx instance load by load_headless_lynx action failed! " + th);
                }
            }
        }, DitoCommonSettings.LIZ().getDestroyHeadlessLynxTimeout());
    }

    public static final void onChanged$1(AObserverS398S0200000_37 aObserverS398S0200000_37, Object obj) {
        C1908520zeh it = (C1908520zeh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -1292132087) {
            if (iHashCode != -1040011027) {
                if (iHashCode == 1470557208 && str.equals("REQUEST_ERROR")) {
                    C1916390zrO.LIZ.i("Dito", "REQUEST_ERROR");
                    ((DitoFragment) aObserverS398S0200000_37.l0).q = System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (!str.equals("API_REQUEST_START")) {
                return;
            }
            ((DitoFragment) aObserverS398S0200000_37.l0).q = -1L;
            C1916390zrO.LIZ.i("Dito", "API_REQUEST_START");
            return;
        }
        if (!str.equals("REQUEST_COMPLETE")) {
            return;
        }
        C1916390zrO.LIZ.i("Dito", "REQUEST_COMPLETE");
        ((DitoFragment) aObserverS398S0200000_37.l0).q = System.currentTimeMillis();
        C1912220zkf.LJIILJJIL(((DitoFragment) aObserverS398S0200000_37.l0).eW(), ((DitoFragment) aObserverS398S0200000_37.l0).cW().LJIIIZ.LJIIIZ, (Function0) aObserverS398S0200000_37.l1);
        if (((DitoFragment) aObserverS398S0200000_37.l0).PV().LJJLIIIJJI().getValue() == null) {
            return;
        }
        ((DitoFragment) aObserverS398S0200000_37.l0).IW();
    }

    public static final void onChanged$3(AObserverS398S0200000_37 aObserverS398S0200000_37, Object it) {
        long jMin;
        long jMin2;
        Intrinsics.checkNotNullParameter(it, "it");
        Bundle arguments = ((DitoPagePerformancePlugin) aObserverS398S0200000_37.l0).LJ().getArguments();
        if (arguments != null) {
            jMin = arguments.getLong("dito_page_open_ts", ((DitoPagePerformancePlugin) aObserverS398S0200000_37.l0).LJ().d);
        } else {
            jMin = ((DitoPagePerformancePlugin) aObserverS398S0200000_37.l0).LJ().d;
        }
        long jLIZJ = C1915800zqR.LIZJ(((DitoViewModel) aObserverS398S0200000_37.l1).LJIILIIL().LIZIZ, 0L, 3);
        if (jMin > 0) {
            jMin = Math.min(jLIZJ, jMin);
        }
        ((DitoPagePerformancePlugin) aObserverS398S0200000_37.l0).c.LJ(Long.valueOf(jMin));
        Long lLIZIZ = ((DitoPagePerformancePlugin) aObserverS398S0200000_37.l0).c.LIZIZ();
        if (lLIZIZ != null) {
            jMin2 = lLIZIZ.longValue();
        } else {
            jMin2 = ((DitoPagePerformancePlugin) aObserverS398S0200000_37.l0).LJ().d;
        }
        ((DitoPagePerformancePlugin) aObserverS398S0200000_37.l0).c.LJIIL(Long.valueOf(jLIZJ));
        long jLIZJ2 = C1915800zqR.LIZJ(((DitoViewModel) aObserverS398S0200000_37.l1).LJIILIIL().LIZLLL, 0L, 3);
        if (jLIZJ2 > 0) {
            jMin2 = Math.min(jLIZJ2, jMin2);
        }
        DitoPagePerformancePlugin ditoPagePerformancePlugin = (DitoPagePerformancePlugin) aObserverS398S0200000_37.l0;
        C1916150zr0 c1916150zr0 = ditoPagePerformancePlugin.c;
        Bundle arguments2 = ditoPagePerformancePlugin.LJ().getArguments();
        if (arguments2 != null) {
            jMin2 = arguments2.getLong("dito_router_ts", jMin2);
        }
        c1916150zr0.LJIILIIL(Long.valueOf(jMin2));
        ((DitoPagePerformancePlugin) aObserverS398S0200000_37.l0).c.LJFF(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObserverS398S0200000_37(Object obj, DitoActionProvider ditoActionProvider, BaseDitoView<?> baseDitoView) {
        this.$t = baseDitoView;
        this.l0 = obj;
        this.l1 = ditoActionProvider;
    }
}

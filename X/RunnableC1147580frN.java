package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.homepage.cta.entrance.CameraEntrance;
import com.ss.android.ugc.aweme.tool.view.IToolEntranceTipsFactory;
import com.ss.android.ugc.aweme.tool.view.impl.defaultimpl.ToolEntranceTipsFactoryDefaultImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0frN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1147580frN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CameraEntrance a;

    public RunnableC1147580frN(CameraEntrance cameraEntrance) {
        this.a = cameraEntrance;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IToolEntranceTipsFactory iToolEntranceTipsFactoryLIZIZ;
        CameraEntrance cameraEntrance = this.a;
        cameraEntrance.getClass();
        SplashAdServices.LIZ().LIZIZ();
        if (!ComplianceServiceProvider.teenModeService().isInTeenagerModeNewVersion()) {
            IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
            FragmentActivity fragmentActivityLJIILIIL = cameraEntrance.LJIILIIL();
            companion.getClass();
            Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ(fragmentActivityLJIILIIL);
            if ((fragmentLIZ instanceof C19WD) || (fragmentLIZ instanceof InterfaceC1676750tcs)) {
                CameraEntrance cameraEntrance2 = this.a;
                if (cameraEntrance2.d == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IToolEntranceTipsFactory.class, false);
                    if (serviceFromMap != null) {
                        iToolEntranceTipsFactoryLIZIZ = (IToolEntranceTipsFactory) serviceFromMap;
                    } else {
                        iToolEntranceTipsFactoryLIZIZ = ToolEntranceTipsFactoryDefaultImpl.LIZIZ();
                    }
                    cameraEntrance2.d = iToolEntranceTipsFactoryLIZIZ.LIZ(new WeakReference(this.a.LJIILIIL()));
                }
                CameraEntrance cameraEntrance3 = this.a;
                InterfaceC1147540frJ interfaceC1147540frJ = cameraEntrance3.d;
                if (interfaceC1147540frJ != null) {
                    cameraEntrance3.LJIILJJIL();
                    interfaceC1147540frJ.init();
                    interfaceC1147540frJ.LIZIZ();
                }
            }
        }
    }
}

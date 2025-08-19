package X;

import O.O;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;

/* renamed from: X.0fEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1123520fEZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CrossDiversionManager a;

    public RunnableC1123520fEZ(CrossDiversionManager crossDiversionManager) {
        this.a = crossDiversionManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap<C04CR, C1123470fEU> map;
        Unit unit;
        ViewGroup viewGroup;
        CrossDiversionManager crossDiversionManager = this.a;
        C04CS<C1123470fEU> c04cs = crossDiversionManager.LIZJ;
        if (c04cs != null && (map = c04cs.LIZIZ) != null) {
            ArrayList arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<C04CR, C1123470fEU>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                C1123470fEU value = it.next().getValue();
                try {
                    ViewParent parent = value.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        if (viewGroup.indexOfChild(value) > 0) {
                            crossDiversionManager.LJI = false;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, value);
                            CampaignLogger.INSTANCE.d("CrossDiversionManager", "removeView");
                            crossDiversionManager.LJIIIIZZ();
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.CrossDiversionManager$removeAllBuoyView$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    CampaignLogger.INSTANCE.e("CrossDiversionManager", O.C("removeBuoyView err: ", th.getMessage()));
                    unit = Unit.INSTANCE;
                }
                arrayList.add(unit);
            }
        }
        this.a.LIZJ = null;
    }
}

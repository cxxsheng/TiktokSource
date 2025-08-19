package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.monitor.AppBackgroundMonitor;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.common.jato.views.JatoOptXmlCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.CompletableSubject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Adn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C271520Adn extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public String taskID() {
        return "SimpleSessionComponentsTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public void run() {
        Resources resources;
        Handler handler;
        C1905007Rl.LIZ = true;
        C1905007Rl.LIZJ = false;
        C1905007Rl.LIZIZ = new CompletableSubject();
        Integer value = C273330Agi.LIZ.getValue();
        if (value.intValue() > 0) {
            Intrinsics.checkNotNull(value);
            C1156904Xs.LIZ(value.intValue());
        }
        final C1161304Zk c1161304ZkLJI = LJI();
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            iFeatureService.onLiveRoomFragmentCreate(c1161304ZkLJI.LJIILJJIL);
        }
        if (C1611380rvR.LIZIZ()) {
            ((ConcurrentHashMap) C280520AsJ.LIZIZ).clear();
            ((ConcurrentHashMap) C280520AsJ.LIZJ).clear();
        }
        long j = C273240AgZ.LIZ.LIZJ;
        if (j > 0 && (handler = LJI().LJIJI) != null) {
            handler.postDelayed(new Runnable() { // from class: X.0Aff
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C273240AgZ.LIZ(70, c1161304ZkLJI.LJIIJJI);
                }
            }, j);
        }
        C273030AgE value2 = LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue();
        if (value2 != null && value2.LIZIZ()) {
            Context context = LJI().LJIILIIL;
            if (context != null) {
                resources = context.getResources();
            } else {
                resources = null;
            }
            JatoOptXmlCache.expandXmlArraySize(resources, value2.LIZJ());
        }
        if (C273350Agk.LIZ.getValue().intValue() > 0) {
            boolean z = C18CQ.LIZ;
            C275410Ak4.LIZIZ(true);
            Handler handler2 = LJI().LJIJI;
            if (handler2 != null) {
                handler2.postDelayed(new Runnable() { // from class: X.0Afo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z2 = C18CQ.LIZ;
                        C275410Ak4.LIZIZ(false);
                    }
                }, r1.intValue());
            }
        }
        C273200AgV c273200AgV = C273210AgW.LIZ;
        long j2 = c273200AgV.LIZIZ;
        if (c273200AgV.LIZ && j2 > 0) {
            C273210AgW.LIZ(true);
            Handler handler3 = LJI().LJIJI;
            if (handler3 != null) {
                handler3.postDelayed(new Runnable() { // from class: X.0Afz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C273210AgW.LIZ(false);
                    }
                }, j2);
            }
        }
        C278020AoH.LJIILL().LJIILLIIL((FragmentActivity) LJI().LJIIJJI, LJI().LJIILJJIL);
        C1774606qT.LIZIZ().getClass();
        C07F3.LIZLLL().getClass();
        C07F3.LJII = 0;
        C1774606qT.LIZLLL = 0;
        if (!AppBackgroundMonitor.LIZ) {
            AppBackgroundMonitor.LIZ = true;
            Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
            C1887107Ko.LIZ().LIZ((InterfaceC1269100j1N) AppBackgroundMonitor.LIZIZ.getValue());
        }
        ActivityLifeObserver.getInstance().register(C273740AhN.LIZ);
        ALogger.d("SessionBaseComponentsTask", "init SessionBaseComponentsTask");
    }
}

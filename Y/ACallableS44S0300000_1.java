package Y;

import X.C04CE;
import X.C1028103tM;
import X.C1132940fTl;
import X.C970803k7;
import X.InterfaceC1028803tT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceOwner;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.not_login_guide.LoginGuideUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ACallableS44S0300000_1 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS44S0300000_1 aCallableS44S0300000_1) {
        if (!Intrinsics.areEqual(String.valueOf((CoinPendantConf) aCallableS44S0300000_1.l0), ((CoinPendantConf) aCallableS44S0300000_1.l1).toString())) {
            CrowdFirstCycleExperienceOwner crowdFirstCycleExperienceOwner = (CrowdFirstCycleExperienceOwner) aCallableS44S0300000_1.l2;
            crowdFirstCycleExperienceOwner.getClass();
            C1028103tM.LIZIZ(crowdFirstCycleExperienceOwner);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS44S0300000_1 aCallableS44S0300000_1) {
        if (!Intrinsics.areEqual(String.valueOf((CoinPendantConf) aCallableS44S0300000_1.l0), ((CoinPendantConf) aCallableS44S0300000_1.l1).toString())) {
            CrowdIncentiveLotteryBusinessOwner crowdIncentiveLotteryBusinessOwner = (CrowdIncentiveLotteryBusinessOwner) aCallableS44S0300000_1.l2;
            crowdIncentiveLotteryBusinessOwner.getClass();
            C1028103tM.LIZIZ(crowdIncentiveLotteryBusinessOwner);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS44S0300000_1 aCallableS44S0300000_1) {
        try {
            ((Function0) aCallableS44S0300000_1.l0).invoke();
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.im.ExecutorImpl$io$callable$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e(((C970803k7) aCallableS44S0300000_1.l1).LIZ, "ExecutorImpl io: " + e);
            Function1 function1 = (Function1) aCallableS44S0300000_1.l2;
            if (function1 != null) {
                function1.invoke(e);
                return Unit.INSTANCE;
            }
            return null;
        }
    }

    public static final Object call$5(ACallableS44S0300000_1 aCallableS44S0300000_1) {
        try {
            ((Function0) aCallableS44S0300000_1.l0).invoke();
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.im.ExecutorImpl$ui$callable$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e(((C970803k7) aCallableS44S0300000_1.l1).LIZ, "ExecutorImpl ui: " + e);
            Function1 function1 = (Function1) aCallableS44S0300000_1.l2;
            if (function1 != null) {
                function1.invoke(e);
                return Unit.INSTANCE;
            }
            return null;
        }
    }

    public static final Object call$0(ACallableS44S0300000_1 aCallableS44S0300000_1) {
        String string;
        Map<String, Object> logExtra;
        List<C1132940fTl> textList = ((CoinPendantCapsule) aCallableS44S0300000_1.l0).getTextList();
        if (textList != null && !textList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = textList.iterator();
            while (it.hasNext()) {
                sb.append(((C1132940fTl) it.next()).LIZJ());
            }
            string = sb.toString();
            Intrinsics.checkNotNull(string);
        } else {
            string = "";
        }
        HashMap map = new HashMap();
        try {
            CoinPendantConf coinPendantConf = (CoinPendantConf) aCallableS44S0300000_1.l1;
            if (coinPendantConf != null && (logExtra = coinPendantConf.getLogExtra()) != null) {
                for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                    if (entry.getValue() instanceof String) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                        map.put(key, (String) value);
                    } else {
                        map.put(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.act26.ActivateUIHandler$sendShowEvent$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("ActivateUIHandler", "build map event e:" + th);
        }
        map.put("bar_type", "capsule");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((ActivateUIHandler) aCallableS44S0300000_1.l2).LIZ.getClass();
        interfaceC1028803tTEventHelper.LIZ(99997, string, map);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS44S0300000_1 aCallableS44S0300000_1) {
        String string;
        Map<String, Object> logExtra;
        List<C1132940fTl> textList = ((CoinPendantCapsule) aCallableS44S0300000_1.l0).getTextList();
        if (textList != null && !textList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = textList.iterator();
            while (it.hasNext()) {
                sb.append(((C1132940fTl) it.next()).LIZJ());
            }
            string = sb.toString();
            Intrinsics.checkNotNull(string);
        } else {
            string = "";
        }
        HashMap map = new HashMap();
        try {
            CoinPendantConf coinPendantConf = (CoinPendantConf) aCallableS44S0300000_1.l1;
            if (coinPendantConf != null && (logExtra = coinPendantConf.getLogExtra()) != null) {
                for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                    if (entry.getValue() instanceof String) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                        map.put(key, (String) value);
                    } else {
                        map.put(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.not35.LoginGuideUIHandler$sendShowEvent$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("LoginGuideUIHandler", "build map event e:" + th);
        }
        map.put("bar_type", "capsule");
        map.put(Scene.SCENE_SERVICE, "guide");
        map.put("content_type", "login_get_coin");
        InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
        ((LoginGuideUIHandler) aCallableS44S0300000_1.l2).LIZ.getClass();
        interfaceC1028803tTEventHelper.LIZ(13, string, map);
        return Unit.INSTANCE;
    }

    public ACallableS44S0300000_1(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}

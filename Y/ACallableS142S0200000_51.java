package Y;

import X.C08CF;
import X.C1114080ezL;
import X.C19921012qD;
import X.C1GP7;
import X.C1GP8;
import X.C1GPA;
import X.C1GPP;
import X.C1GPR;
import X.C1GPS;
import X.C1GPT;
import X.C1GPW;
import X.C580930Mjg;
import X.C779860Ubl;
import Y.ACallableS437S0100000_51;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.wechattask.WeChatTaskRulesManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class ACallableS142S0200000_51 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS142S0200000_51 aCallableS142S0200000_51) {
        C1GP7 frequencyModel = (C1GP7) aCallableS142S0200000_51.l0;
        C1GP8 provider = (C1GP8) aCallableS142S0200000_51.l1;
        Intrinsics.checkNotNullParameter(frequencyModel, "frequencyModel");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C1GPA c1gpaLIZ = provider.LIZ(frequencyModel);
        frequencyModel.LJFF(c1gpaLIZ);
        frequencyModel.LIZLLL();
        frequencyModel.LJ();
        Pair pair = new Pair(c1gpaLIZ, Boolean.valueOf(c1gpaLIZ.LIZ()));
        final boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        final C1GPA c1gpa = (C1GPA) pair.getFirst();
        final C1GP7 c1gp7 = (C1GP7) aCallableS142S0200000_51.l0;
        C580930Mjg.LIZIZ(new Runnable() { // from class: X.1GP5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (zBooleanValue) {
                    if (c1gp7.show()) {
                        ImTask.callInBackground("ImFrequencyHelper_show", new ACallableS437S0100000_51(c1gpa, 1));
                        return;
                    }
                    return;
                }
                c1gp7.onFail();
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS142S0200000_51 aCallableS142S0200000_51) {
        HashMap map;
        C1GPT c1gpt = ((WeChatTaskRulesManager) aCallableS142S0200000_51.l0).LJFF;
        if (!c1gpt.LJ) {
            boolean z = true;
            c1gpt.LJ = true;
            long jLIZIZ = C1114080ezL.LIZIZ();
            try {
                map = (HashMap) GsonUtil.getGson().fromJson(C19921012qD.LIZ().getString("invalid_show_times_wechat_map", null), new TypeToken<HashMap<Long, Integer>>() { // from class: X.0887
                }.getType());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wec.wec1", "ginv4sho10tima", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "null";
                }
                C779860Ubl.LIZIZ("WeChatFrequencyRepo", message);
            }
            if (map == null) {
                map = new HashMap();
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Long l = (Long) ((Map.Entry) it.next()).getKey();
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > c1gpt.LIZJ) {
                        c1gpt.LIZJ = jLongValue;
                    }
                }
            }
            c1gpt.LIZ = C19921012qD.LIZ().getInt("invalid_show_times_wechat_number", 0);
            c1gpt.LIZIZ = map.size();
            Integer num = (Integer) map.get(Long.valueOf(jLIZIZ));
            if (num == null || num.intValue() <= 0) {
                z = false;
            }
            c1gpt.LIZLLL = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init continuousInvalidNumber:");
            sb.append(c1gpt.LIZ);
            sb.append(" continuousInvalidDays:");
            sb.append(c1gpt.LIZIZ);
            sb.append(" invalidToady:");
            sb.append(c1gpt.LIZLLL);
            C779860Ubl.LIZJ("WechatGoldExitRules", StringBuilderCache.release(sb));
        }
        ((WeChatTaskRulesManager) aCallableS142S0200000_51.l0).LJFF.LIZ((C1GPW) aCallableS142S0200000_51.l1);
        C779860Ubl.LIZJ("WeChatTaskRulesManager", "init by setRulesInfo");
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS142S0200000_51 aCallableS142S0200000_51) {
        HashMap map;
        C1GPS c1gps = ((C1GPP) aCallableS142S0200000_51.l0).LJII;
        if (!c1gps.LJ) {
            boolean z = true;
            c1gps.LJ = true;
            long jLIZIZ = C1114080ezL.LIZIZ();
            try {
                map = (HashMap) GsonUtil.getGson().fromJson(C08CF.LIZ().getString("invalid_show_times_social_map", null), new TypeToken<HashMap<Long, Integer>>() { // from class: X.088D
                }.getType());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.rep3.soc3", "ginv4sho10tima", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "null";
                }
                C779860Ubl.LIZIZ("SocialGoldFrequencyRepo", message);
            }
            if (map == null) {
                map = new HashMap();
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Long l = (Long) ((Map.Entry) it.next()).getKey();
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > c1gps.LIZJ) {
                        c1gps.LIZJ = jLongValue;
                    }
                }
            }
            c1gps.LIZ = C08CF.LIZ().getInt("invalid_show_times_social_number", 0);
            c1gps.LIZIZ = map.size();
            Integer num = (Integer) map.get(Long.valueOf(jLIZIZ));
            if (num == null || num.intValue() <= 0) {
                z = false;
            }
            c1gps.LIZLLL = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init continuousInvalidNumber:");
            sb.append(c1gps.LIZ);
            sb.append(" continuousInvalidDays:");
            sb.append(c1gps.LIZIZ);
            sb.append(" invalidToady:");
            sb.append(c1gps.LIZLLL);
            C779860Ubl.LIZJ("SocialGoldExitRules", StringBuilderCache.release(sb));
        }
        ((C1GPP) aCallableS142S0200000_51.l0).LJII.LIZ((C1GPR) aCallableS142S0200000_51.l1);
        ((C1GPP) aCallableS142S0200000_51.l0).LJII.LIZIZ((C1GPR) aCallableS142S0200000_51.l1);
        C779860Ubl.LIZJ("SocialGoldRulesManager", "init by setRulesInfo");
        return Unit.INSTANCE;
    }

    public ACallableS142S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

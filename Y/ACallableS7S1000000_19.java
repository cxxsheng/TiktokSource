package Y;

import X.C19512111Fk;
import X.C997103oM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityRepository;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes13.dex */
public class ACallableS7S1000000_19 implements Callable {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS7S1000000_19 aCallableS7S1000000_19) {
        String str = aCallableS7S1000000_19.s0;
        DetailFeedManager.LIZ.getClass();
        return DetailFeedManager.LIZ().queryAweme(str, "image_full_page", true);
    }

    public static final Object call$3(ACallableS7S1000000_19 aCallableS7S1000000_19) {
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        return c19512111Fk.getProfileApi().queryUser(c19512111Fk.getProfileApi().LJI(aCallableS7S1000000_19.s0));
    }

    public static final Object call$0(ACallableS7S1000000_19 aCallableS7S1000000_19) {
        PluginOrderAlgo pluginOrderAlgo = PluginOrderAlgo.LIZ;
        String str = aCallableS7S1000000_19.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        pluginOrderAlgo.getClass();
        Keva kevaLIZ = PluginOrderAlgo.LIZ();
        if (kevaLIZ != null) {
            ConcurrentHashSet<String> concurrentHashSet = PluginOrderAlgo.LJIIIIZZ;
            if (!concurrentHashSet.contains(str)) {
                concurrentHashSet.add(str);
                try {
                    PluginOrderAlgo.LJFF(jCurrentTimeMillis, kevaLIZ, str);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.plu20", "saplufirentim", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS7S1000000_19 aCallableS7S1000000_19) {
        MusicActivityRepository.LIZ.getClass();
        Boolean boolValueOf = Boolean.valueOf(((Keva) MusicActivityRepository.LIZIZ.getValue()).getBoolean(aCallableS7S1000000_19.s0, false));
        MusicActivityRepository.LIZJ.put(aCallableS7S1000000_19.s0, Boolean.valueOf(boolValueOf.booleanValue()));
        return boolValueOf;
    }

    public ACallableS7S1000000_19(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}

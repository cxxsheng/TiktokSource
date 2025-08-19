package Y;

import X.InterfaceC1011300cJZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.component.ConflictCardManager;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ACallableS10S0001000_23 implements Callable {
    public final int $t;
    public int i0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS10S0001000_23 aCallableS10S0001000_23) throws JSONException {
        int i = aCallableS10S0001000_23.i0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_success", 0);
            jSONObject.put("cache_num", i);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("pull_out_cache_video", jSONObject, "com.ss.android.ugc.aweme.feed.cache.FeedLogger", "com.ss.android.ugc.aweme.feed.cache.FeedLogger", "lambda$statCacheSuccess$1", "(I)Ljava/lang/Object;", ProfileManager.VERSION);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.fee58", "lam28casuc2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$1(ACallableS10S0001000_23 aCallableS10S0001000_23) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ConflictCardManager.LIZ.getValue();
        int i = aCallableS10S0001000_23.i0;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1011300cJZ) it.next()).LJJIIZI(i);
        }
        return Unit.INSTANCE;
    }

    public ACallableS10S0001000_23(int i, int i2) {
        this.$t = i2;
        if (i2 != 0) {
            this.i0 = i;
        } else {
            this.i0 = i;
        }
    }
}

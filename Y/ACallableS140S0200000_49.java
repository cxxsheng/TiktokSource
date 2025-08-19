package Y;

import X.C2295541EmT;
import X.InterfaceC2271371Doa;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.mvp.presenter.MvpPresenter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.visionsearch.model.data.VisionSearchRsp;
import com.ss.ugc.android.cachalot.api.TaskInfo;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ACallableS140S0200000_49 implements Callable {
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
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS140S0200000_49 aCallableS140S0200000_49) {
        return ((MvpPresenter) aCallableS140S0200000_49.l1).doWork((Object[]) aCallableS140S0200000_49.l0);
    }

    public static final Object call$1(ACallableS140S0200000_49 aCallableS140S0200000_49) {
        AwemeCollectEventDispatcher.LIZIZ.observe((LifecycleOwner) aCallableS140S0200000_49.l0, (Observer) aCallableS140S0200000_49.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS140S0200000_49 aCallableS140S0200000_49) {
        AwemeCollectEventDispatcher.LIZIZ.observe((LifecycleOwner) aCallableS140S0200000_49.l0, (Observer) aCallableS140S0200000_49.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS140S0200000_49 aCallableS140S0200000_49) {
        ((InterfaceC2271371Doa) aCallableS140S0200000_49.l0).onException((Throwable) aCallableS140S0200000_49.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS140S0200000_49 aCallableS140S0200000_49) {
        ((InterfaceC2271371Doa) aCallableS140S0200000_49.l0).LIZ((VisionSearchRsp) aCallableS140S0200000_49.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS140S0200000_49 aCallableS140S0200000_49) {
        ((InterfaceC2271371Doa) aCallableS140S0200000_49.l0).onException((Exception) aCallableS140S0200000_49.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS140S0200000_49 aCallableS140S0200000_49) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, ((C2295541EmT) aCallableS140S0200000_49.l0).LIZ);
        jSONObject.put("position", ((TaskInfo) aCallableS140S0200000_49.l1).getPosition());
        jSONObject.put("card_type", ((TaskInfo) aCallableS140S0200000_49.l1).getCardType());
        jSONObject.put("cache_status", "miss");
        ((C2295541EmT) aCallableS140S0200000_49.l0).LIZ(jSONObject, (TaskInfo) aCallableS140S0200000_49.l1, null);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_pre_render_cache_status", jSONObject, "com.ss.android.ugc.aweme.search.performance.async.SearchPreloadMonitor", "com.ss.android.ugc.aweme.search.performance.async.SearchPreloadMonitor$onCacheRecycled$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS140S0200000_49 aCallableS140S0200000_49) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, ((C2295541EmT) aCallableS140S0200000_49.l0).LIZ);
        jSONObject.put("position", ((TaskInfo) aCallableS140S0200000_49.l1).getPosition());
        jSONObject.put("card_type", ((TaskInfo) aCallableS140S0200000_49.l1).getCardType());
        jSONObject.put("cache_status", "hit");
        ((C2295541EmT) aCallableS140S0200000_49.l0).LIZ(jSONObject, (TaskInfo) aCallableS140S0200000_49.l1, null);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_pre_render_cache_status", jSONObject, "com.ss.android.ugc.aweme.search.performance.async.SearchPreloadMonitor", "com.ss.android.ugc.aweme.search.performance.async.SearchPreloadMonitor$onCacheConsumed$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS140S0200000_49(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

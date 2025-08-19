package Y;

import X.C1484260ocP;
import X.C1564490qho;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.profile.CommerceApi;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS224S0000000_31 implements Callable {
    public final int $t;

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

    public ACallableS224S0000000_31(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS224S0000000_31 aCallableS224S0000000_31) {
        IRetrofitService iRetrofitService = CommerceApi.LIZ;
        try {
            return ((CommerceApi.RealApi) CommerceApi.LIZIZ.create(CommerceApi.RealApi.class)).getShopUserMessage().get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pr.com383", "gsho1usme", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw CommerceApi.LIZ.propagateCompatibleException(e);
        }
    }

    public static final Object call$1(ACallableS224S0000000_31 aCallableS224S0000000_31) {
        try {
            SharedPreferences sharedPreferences = C1564490qho.LIZLLL;
            String str = C1564490qho.LIZJ;
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString(str, ""));
            C1484260ocP.LIZ("AnnieSettingCache", "init settings success");
            ((ConcurrentHashMap) C1564490qho.LIZ).put(str, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.se.set.ann2", "lam2orinlocsetsp$", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init e: ");
            sb.append(e);
            C1484260ocP.LIZ("AnnieSettingCache", StringBuilderCache.release(sb));
            ((ConcurrentHashMap) C1564490qho.LIZ).put(C1564490qho.LIZJ, new JSONObject());
        }
        return Boolean.TRUE;
    }
}

package Y;

import X.C1484260ocP;
import X.C1564490qho;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.Function;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AFunctionS236S0000000_31 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS236S0000000_31(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS236S0000000_31 aFunctionS236S0000000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            try {
                return new JSONObject(C1564490qho.LIZIZ().getString(C1564490qho.LIZJ, ""));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.se.set.ann2", "lam52", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update settings failed :");
                sb.append(e);
                C1484260ocP.LIZ("AnnieSettingCache", StringBuilderCache.release(sb));
                return null;
            }
        }
        return null;
    }

    public static final Object apply$1(AFunctionS236S0000000_31 aFunctionS236S0000000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            try {
                return new JSONObject(C1564490qho.LIZIZ().getString(C1564490qho.LIZJ, ""));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.se.set.ann2", "lam40", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update settings failed :");
                sb.append(e);
                C1484260ocP.LIZ("AnnieSettingCache", StringBuilderCache.release(sb));
                return null;
            }
        }
        return null;
    }
}

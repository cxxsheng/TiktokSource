package Y;

import com.bytedance.ies.bullet.lynx.util.JsonConvertHelper;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AObjectS124S0000000_31 implements Function1 {
    public final int $t;

    public static final Object invoke$2(AObjectS124S0000000_31 aObjectS124S0000000_31, Object obj) {
        return GeckoUtils.lambda$initGeckoGlobal$4((CallScope) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public AObjectS124S0000000_31(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS124S0000000_31 aObjectS124S0000000_31, Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof JSONObject)) {
            return null;
        }
        return params;
    }

    public static final Object invoke$0(AObjectS124S0000000_31 aObjectS124S0000000_31, Object p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (p instanceof ReadableMap) {
            JsonConvertHelper.INSTANCE.getClass();
            return JsonConvertHelper.LIZJ((ReadableMap) p);
        }
        return null;
    }

    public static final Object invoke$3(AObjectS124S0000000_31 aObjectS124S0000000_31, Object obj) {
        AdLog.Log log = (AdLog.Log) obj;
        log.refer("playable");
        log.adExtraData("is_playable", 1);
        return null;
    }
}

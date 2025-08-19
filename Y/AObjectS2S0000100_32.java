package Y;

import X.C1641770siS;
import X.C21223317um;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class AObjectS2S0000100_32 implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS2S0000100_32(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }

    public static final Object invoke$0(AObjectS2S0000100_32 aObjectS2S0000100_32, Object obj) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS2S0000100_32.j0;
        C1641770siS.LIZ(true, jCurrentTimeMillis, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request finished in ");
        sb.append(jCurrentTimeMillis);
        sb.append(" ms");
        C21223317um.LIZLLL("Recharge/DealSetApiDataSource", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS2S0000100_32 aObjectS2S0000100_32, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS2S0000100_32.j0;
        new LinkedHashMap();
        C1641770siS.LIZ(false, jCurrentTimeMillis, th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request failed in ");
        sb.append(jCurrentTimeMillis);
        sb.append(" ms: ");
        sb.append(th);
        C21223317um.LIZJ(4, "Recharge/DealSetApiDataSource", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }
}

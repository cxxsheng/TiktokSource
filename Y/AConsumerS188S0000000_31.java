package Y;

import X.C1484260ocP;
import X.C1564490qho;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes26.dex */
public class AConsumerS188S0000000_31 implements Consumer {
    public final int $t;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public AConsumerS188S0000000_31(int i) {
        this.$t = i;
    }

    public static final void accept$0(AConsumerS188S0000000_31 aConsumerS188S0000000_31, Object obj) {
        if (obj != null) {
            ((ConcurrentHashMap) C1564490qho.LIZ).put(C1564490qho.LIZJ, obj);
        }
    }

    public static final void accept$2(AConsumerS188S0000000_31 aConsumerS188S0000000_31, Object obj) {
        if (obj != null) {
            ((ConcurrentHashMap) C1564490qho.LIZ).put(C1564490qho.LIZJ, obj);
        }
    }

    public static final void accept$1(AConsumerS188S0000000_31 aConsumerS188S0000000_31, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update settings subscribe exception ");
        sb.append(obj);
        C1484260ocP.LIZ("AnnieSettingCache", StringBuilderCache.release(sb));
    }

    public static final void accept$3(AConsumerS188S0000000_31 aConsumerS188S0000000_31, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update settings subscribe exception ");
        sb.append(obj);
        C1484260ocP.LIZ("AnnieSettingCache", StringBuilderCache.release(sb));
    }
}

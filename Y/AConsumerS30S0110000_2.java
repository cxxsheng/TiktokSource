package Y;

import X.C0C07;
import X.C1184404dT;
import X.C289910BHu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes23.dex */
public class AConsumerS30S0110000_2 implements Consumer {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS30S0110000_2 aConsumerS30S0110000_2, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioTalk update_setting ");
        sb.append((HashMap) aConsumerS30S0110000_2.l0);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = C0C07.LLFFF;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS30S0110000_2.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        RxBus.LIZJ().LIZ(new C1184404dT(aConsumerS30S0110000_2.z1));
    }

    public static final void accept$1(AConsumerS30S0110000_2 aConsumerS30S0110000_2, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioTalk update_setting ");
        sb.append((Map) aConsumerS30S0110000_2.l0);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        PluginProperty<Boolean> pluginProperty = C0C07.LLFII;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS30S0110000_2.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AConsumerS30S0110000_2(Object obj, Map<String, Object> map, boolean z) {
        this.$t = z ? 1 : 0;
        this.l0 = obj;
        this.z1 = map;
    }
}

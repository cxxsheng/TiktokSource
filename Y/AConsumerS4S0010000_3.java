package Y;

import X.C0C07;
import X.C289910BHu;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import io.reactivex.functions.Consumer;

/* loaded from: classes34.dex */
public class AConsumerS4S0010000_3 implements Consumer {
    public final int $t;
    public boolean z0;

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
        }
    }

    public AConsumerS4S0010000_3(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }

    public static final void accept$0(AConsumerS4S0010000_3 aConsumerS4S0010000_3, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLFF;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS4S0010000_3.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$1(AConsumerS4S0010000_3 aConsumerS4S0010000_3, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLFF;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS4S0010000_3.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public static final void accept$2(AConsumerS4S0010000_3 aConsumerS4S0010000_3, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJJIL;
        Boolean boolValueOf = Boolean.valueOf(aConsumerS4S0010000_3.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }
}

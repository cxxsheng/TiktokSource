package Y;

import X.C0GH8;
import com.ss.android.ugc.aweme.effectplatform.EffectNetworkAPI;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class AObjectS103S1100000_39 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS103S1100000_39 aObjectS103S1100000_39) {
        return CreativeNetworkFactory.LIZ(aObjectS103S1100000_39.s0, EffectNetworkAPI.class, 1401, (C0GH8) aObjectS103S1100000_39.l1);
    }

    public static final Object invoke$1(AObjectS103S1100000_39 aObjectS103S1100000_39) {
        return CreativeNetworkFactory.LIZ(aObjectS103S1100000_39.s0, EffectNetworkAPI.class, 1401, (C0GH8) aObjectS103S1100000_39.l1);
    }

    public AObjectS103S1100000_39(String str, C0GH8 c0gh8, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = c0gh8;
    }
}

package Y;

import com.ss.android.ugc.aweme.video.simplayer.PlayerConfigImpl;
import com.ss.android.ugc.aweme.video.simpreloader.ADPlayTimePredictor;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class AObjectS131S0000000_40 implements Function1 {
    public final int $t;

    public static final Object invoke$2(AObjectS131S0000000_40 aObjectS131S0000000_40, Object obj) {
        return PlayerConfigImpl.lambda$enableFileIoOpt$2((CallScope) obj);
    }

    public static final Object invoke$3(AObjectS131S0000000_40 aObjectS131S0000000_40, Object obj) {
        return ADPlayTimePredictor.lambda$triggerPredict$0((String) obj);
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

    public AObjectS131S0000000_40(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS131S0000000_40 aObjectS131S0000000_40, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS44S0000000_40(0));
        return callScope.onDefault(new AObjectS44S0000000_40(1));
    }

    public static final Object invoke$1(AObjectS131S0000000_40 aObjectS131S0000000_40, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS43S0000000_39(0));
        return callScope.onDefault(new AObjectS44S0000000_40(4));
    }
}

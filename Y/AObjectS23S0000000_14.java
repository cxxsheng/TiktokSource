package Y;

import com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi;
import kotlin.jvm.functions.Function0;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* loaded from: classes7.dex */
public class AObjectS23S0000000_14 implements Function0 {
    public final int $t;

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

    public AObjectS23S0000000_14(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS23S0000000_14 aObjectS23S0000000_14) {
        return Boolean.valueOf(LynxServiceImpl.LIZLLL().LIZ());
    }

    public static final Object invoke$1(AObjectS23S0000000_14 aObjectS23S0000000_14) {
        ILegouMallBizApi.CC.get().LIZLLL();
        return Boolean.FALSE;
    }
}

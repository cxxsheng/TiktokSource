package Y;

import X.C271440Adf;
import X.C271550Adq;
import com.bytedance.android.livesdk.overscroll.config.OverScrollDecoratorConfig;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class AObjectS76S0101000_6 implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object invoke$0(AObjectS76S0101000_6 aObjectS76S0101000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aObjectS76S0101000_6.l0;
        int i = aObjectS76S0101000_6.i1;
        OverScrollDecoratorConfig.Builder builder = (OverScrollDecoratorConfig.Builder) obj;
        builder.setEnableRefresh(c271440Adf.e5);
        builder.setIsVs(false);
        builder.setFootViewStyle(i);
        return null;
    }

    public static final Object invoke$1(AObjectS76S0101000_6 aObjectS76S0101000_6, Object obj) {
        C271550Adq c271550Adq = (C271550Adq) aObjectS76S0101000_6.l0;
        int i = aObjectS76S0101000_6.i1;
        OverScrollDecoratorConfig.Builder builder = (OverScrollDecoratorConfig.Builder) obj;
        builder.setEnableRefresh(c271550Adq.LJ().LJIILL);
        builder.setIsVs(false);
        builder.setFootViewStyle(i);
        return null;
    }

    public AObjectS76S0101000_6(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}

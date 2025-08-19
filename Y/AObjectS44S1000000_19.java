package Y;

import android.text.TextUtils;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class AObjectS44S1000000_19 implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS44S1000000_19 aObjectS44S1000000_19) {
        return String.format("火山号: %s", aObjectS44S1000000_19.s0);
    }

    public static final Object invoke$1(AObjectS44S1000000_19 aObjectS44S1000000_19) {
        return String.format("抖音号: %s", aObjectS44S1000000_19.s0);
    }

    public static final Object invoke$2(AObjectS44S1000000_19 aObjectS44S1000000_19) {
        return Boolean.valueOf(TextUtils.isEmpty(aObjectS44S1000000_19.s0));
    }

    public AObjectS44S1000000_19(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}

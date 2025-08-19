package Y;

import X.C0BV6;
import X.C0CKO;
import X.C21000716zy;
import X.C306480Bt5;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class AObjectS16S0000000_6 implements Function0 {
    public final int $t;

    public static final Object invoke$0(AObjectS16S0000000_6 aObjectS16S0000000_6) {
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public AObjectS16S0000000_6(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS16S0000000_6 aObjectS16S0000000_6) {
        return new C0CKO();
    }

    public static final Object invoke$2(AObjectS16S0000000_6 aObjectS16S0000000_6) {
        return new C0BV6();
    }

    public static final Object invoke$3(AObjectS16S0000000_6 aObjectS16S0000000_6) {
        return new C306480Bt5();
    }

    public static final Object invoke$5(AObjectS16S0000000_6 aObjectS16S0000000_6) {
        return new RevSeiFrame("");
    }

    public static final Object invoke$6(AObjectS16S0000000_6 aObjectS16S0000000_6) {
        NextLiveData nextLiveData = new NextLiveData();
        nextLiveData.setValue(0L);
        return nextLiveData;
    }

    public static final Object invoke$4(AObjectS16S0000000_6 aObjectS16S0000000_6) {
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        return Boolean.valueOf(((Boolean) C21000716zy.LJLIIIL.getValue(c21000716zy, C21000716zy.LIZIZ[75])).booleanValue());
    }
}

package Y;

import X.C1215880hdX;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class AObjectS2S1101100_26 implements Function0 {
    public final int $t;
    public int i2;
    public long j3;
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

    public static final Object invoke$0(AObjectS2S1101100_26 aObjectS2S1101100_26) {
        EventBusWrapper.post(new C1215880hdX(aObjectS2S1101100_26.s0, aObjectS2S1101100_26.i2, aObjectS2S1101100_26.j3, ((Aweme) aObjectS2S1101100_26.l1).getAid()));
        return null;
    }

    public static final Object invoke$1(AObjectS2S1101100_26 aObjectS2S1101100_26) {
        EventBusWrapper.post(new C1215880hdX(aObjectS2S1101100_26.s0, aObjectS2S1101100_26.i2, aObjectS2S1101100_26.j3, ((Aweme) aObjectS2S1101100_26.l1).getAid()));
        return null;
    }

    public AObjectS2S1101100_26(String str, int i, long j, Aweme aweme, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.j3 = j;
        this.l1 = aweme;
    }
}

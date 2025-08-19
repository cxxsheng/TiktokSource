package Y;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class AObjectS2S0000001_16 implements Function1 {
    public final int $t;
    public float f0;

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

    public AObjectS2S0000001_16(float f, int i) {
        this.$t = i;
        this.f0 = f;
    }

    public static final Object invoke$0(AObjectS2S0000001_16 aObjectS2S0000001_16, Object obj) {
        ((EventMapBuilder) obj).appendParam("size", Float.valueOf(aObjectS2S0000001_16.f0));
        return null;
    }

    public static final Object invoke$1(AObjectS2S0000001_16 aObjectS2S0000001_16, Object obj) {
        ((EventMapBuilder) obj).appendParam("size", Float.valueOf(aObjectS2S0000001_16.f0));
        return null;
    }
}

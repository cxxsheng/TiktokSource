package Y;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class AObjectS24S1000000_16 implements Function1 {
    public final int $t;
    public String s0;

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

    public AObjectS24S1000000_16(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$0(AObjectS24S1000000_16 aObjectS24S1000000_16, Object obj) {
        String str = aObjectS24S1000000_16.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("content_type", "prop");
        eventMapBuilder.appendParam("shoot_way", str);
        return null;
    }

    public static final Object invoke$1(AObjectS24S1000000_16 aObjectS24S1000000_16, Object obj) {
        String str = aObjectS24S1000000_16.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("content_type", "normal_type");
        eventMapBuilder.appendParam("shoot_way", str);
        return null;
    }
}

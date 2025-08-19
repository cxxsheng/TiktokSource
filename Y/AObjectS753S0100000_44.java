package Y;

import com.ss.android.ugc.aweme.feed.event.DislikeEventV2;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes40.dex */
public class AObjectS753S0100000_44 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS753S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((VideoPlayTimeEvent) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((VideoPlayTimeEvent) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((ClickMoreButtonEvent) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((ClickMoreButtonEvent) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((ClickMoreButtonEvent) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$5(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((EnterPersonalDetailEvent) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$6(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((FollowUserEvent) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((VideoPlayTimeEvent) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((DislikeEventV2) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$9(AObjectS753S0100000_44 aObjectS753S0100000_44, Object obj, Object obj2) {
        ((DislikeEventV2) aObjectS753S0100000_44.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }
}

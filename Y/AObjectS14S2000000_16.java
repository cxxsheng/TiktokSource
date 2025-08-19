package Y;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class AObjectS14S2000000_16 implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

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

    public static final Object invoke$0(AObjectS14S2000000_16 aObjectS14S2000000_16, Object obj) {
        String str = aObjectS14S2000000_16.s0;
        String str2 = aObjectS14S2000000_16.s1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("content_type", str);
        eventMapBuilder.appendParam("shoot_way", str2);
        return null;
    }

    public static final Object invoke$1(AObjectS14S2000000_16 aObjectS14S2000000_16, Object obj) {
        String str = aObjectS14S2000000_16.s0;
        String str2 = aObjectS14S2000000_16.s1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        String string = UUID.randomUUID().toString();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        eventMapBuilder.appendParam("task_id", str);
        eventMapBuilder.appendParam("shoot_way", "task_platform");
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("creation_id", string);
        if (orNull != null) {
            eventMapBuilder.appendParam("publish_cnt", orNull.publishService().getPublishTaskSize());
            return null;
        }
        return null;
    }

    public AObjectS14S2000000_16(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}

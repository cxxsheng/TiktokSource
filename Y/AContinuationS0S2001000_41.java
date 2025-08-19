package Y;

import X.C157W;
import X.C158P;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C700290RSe;
import X.InterfaceC1865840yXr;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class AContinuationS0S2001000_41 implements Continuation {
    public final int $t;
    public int i2;
    public String s0;
    public String s1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS0S2001000_41 aContinuationS0S2001000_41, Task task) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("source", aContinuationS0S2001000_41.s0);
        c1849320y7D.LJIL(aContinuationS0S2001000_41.i2, "familiar_count");
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        c1849320y7D.LJIL(((Number) result).intValue(), "notification_count");
        C1866710yZG.LJFF("notice_data_from_socket", c1849320y7D.builder());
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1865840yXr awemeMain = platformAbility.getAwemeMain();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source = ");
        sb.append(aContinuationS0S2001000_41.s0);
        sb.append(", familiarCount = ");
        sb.append(aContinuationS0S2001000_41.i2);
        sb.append(", notificationCount = ");
        sb.append(task.getResult());
        awemeMain.log(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual("cold_launch", aContinuationS0S2001000_41.s0) && aContinuationS0S2001000_41.i2 >= 0) {
            platformAbility.getAwemeMain().log("setColdLaunchDotNumberAndLogId");
            C157W familiarTab = platformAbility.getFamiliarTab();
            int i = aContinuationS0S2001000_41.i2;
            String str = aContinuationS0S2001000_41.s1;
            if (str == null) {
                str = "";
            }
            familiarTab.LIZ(i, str);
        }
        if (aContinuationS0S2001000_41.i2 >= 0) {
            platformAbility.getAwemeMain().log("saveFamiliarDotLogId");
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS0S2001000_41 aContinuationS0S2001000_41, Task task) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", aContinuationS0S2001000_41.s0);
        eventMapBuilderNewBuilder.appendParam("familiar_count", aContinuationS0S2001000_41.i2);
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        eventMapBuilderNewBuilder.appendParam("notification_count", ((Number) result).intValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_data_from_socket", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler", "com.ss.android.ugc.aweme.socialnotice.utils.SocialNoticeHandler$mobNoticeDataFromSocket$2", "then", "(Lbolts/Task;)V", "0");
        C700290RSe.LIZ("source = " + aContinuationS0S2001000_41.s0 + ", familiarCount = " + aContinuationS0S2001000_41.i2 + ", notificationCount = " + task.getResult(), "mobNoticeDataFromSocket");
        if (Intrinsics.areEqual("cold_launch", aContinuationS0S2001000_41.s0) && aContinuationS0S2001000_41.i2 >= 0) {
            C700290RSe.LIZ("setColdLaunchDotNumberAndLogId", "mobNoticeDataFromSocket");
            C158P c158pDotService = FamiliarTabService.INSTANCE.dotService();
            int i = aContinuationS0S2001000_41.i2;
            String str = aContinuationS0S2001000_41.s1;
            if (str == null) {
                str = "";
            }
            c158pDotService.LIZ(i, str);
        }
        if (aContinuationS0S2001000_41.i2 >= 0) {
            C700290RSe.LIZ("saveFamiliarDotLogId", "mobNoticeDataFromSocket");
        }
        return Unit.INSTANCE;
    }

    public AContinuationS0S2001000_41(String str, int i, String str2, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.s1 = str2;
    }
}

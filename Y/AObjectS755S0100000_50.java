package Y;

import X.C1F4Z;
import X.C2301001EvH;
import X.C2301011EvI;
import X.C2304981F4b;
import android.content.Context;
import android.os.SystemClock;
import com.byted.mgl.merge.service.api.im.BdpImGroupService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.SignedFormatStructure;

/* loaded from: classes47.dex */
public class AObjectS755S0100000_50 implements Function2 {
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
            default:
                return null;
        }
    }

    public AObjectS755S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS755S0100000_50 aObjectS755S0100000_50, Object obj, Object obj2) {
        DuxToast.showText((Context) aObjectS755S0100000_50.l0, R.string.__res_0x7f110531);
        return null;
    }

    public static final Object invoke$1(AObjectS755S0100000_50 aObjectS755S0100000_50, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDismissCallback code=");
        sb.append(num);
        sb.append(", msg= ");
        sb.append(str);
        BdpLogger.i("RouterImpl", StringBuilderCache.release(sb));
        C2301011EvI c2301011EvILIZ = C2301001EvH.LIZ(num.intValue(), str);
        if (c2301011EvILIZ.LIZ) {
            ((BdpImGroupService.JoinUnionGroupListener) aObjectS755S0100000_50.l0).onSuccess();
        } else {
            ((BdpImGroupService.JoinUnionGroupListener) aObjectS755S0100000_50.l0).onFailed(c2301011EvILIZ.LIZIZ, c2301011EvILIZ.LIZJ, c2301011EvILIZ.LIZLLL, c2301011EvILIZ.LJ);
        }
        ((BdpImGroupService.JoinUnionGroupListener) aObjectS755S0100000_50.l0).onDismiss();
        return null;
    }

    public static final Object invoke$2(AObjectS755S0100000_50 aObjectS755S0100000_50, Object obj, Object obj2) {
        LocalVideoPlayerManager localVideoPlayerManager = (LocalVideoPlayerManager) aObjectS755S0100000_50.l0;
        Long l = (Long) obj2;
        localVideoPlayerManager.LJI();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("from", "video_cache");
        eventJsonBuilderNewBuilder.addValuePair("remove_cache_size", l);
        eventJsonBuilderNewBuilder.addValuePair("remove_cache_age", Long.valueOf(SystemClock.elapsedRealtime() - ((VideoUrlModel) obj).getCreateTime()));
        eventJsonBuilderNewBuilder.addValuePair("total_size", Long.valueOf(localVideoPlayerManager.a.LIZJ + l.longValue()));
        eventJsonBuilderNewBuilder.addValuePair("remove_reason", "reqUriNotEqual");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_remove_local_personal_video_cache", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager", "com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager", "lambda$getPlayAddress$3", "(Lcom/ss/android/ugc/aweme/video/local/LocalVideoUrlModel;Ljava/lang/Long;)Lkotlin/Unit;", "0");
        return null;
    }

    public static final Object invoke$3(AObjectS755S0100000_50 aObjectS755S0100000_50, Object obj, Object obj2) {
        LocalVideoPlayerManager localVideoPlayerManager = (LocalVideoPlayerManager) aObjectS755S0100000_50.l0;
        Long l = (Long) obj2;
        localVideoPlayerManager.LJI();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("from", "video_cache");
        eventJsonBuilderNewBuilder.addValuePair("remove_cache_size", l);
        eventJsonBuilderNewBuilder.addValuePair("remove_cache_age", Long.valueOf(SystemClock.elapsedRealtime() - ((VideoUrlModel) obj).getCreateTime()));
        eventJsonBuilderNewBuilder.addValuePair("total_size", Long.valueOf(localVideoPlayerManager.a.LIZJ + l.longValue()));
        eventJsonBuilderNewBuilder.addValuePair("remove_reason", "checkExpire");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tools_remove_local_personal_video_cache", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager", "com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager", "lambda$isLocalCacheAvailable$6", "(Lcom/ss/android/ugc/aweme/video/local/LocalVideoUrlModel;Ljava/lang/Long;)Lkotlin/Unit;", "0");
        return null;
    }

    public static final Object invoke$4(AObjectS755S0100000_50 aObjectS755S0100000_50, Object obj, Object obj2) {
        boolean z;
        SignedFormatStructure this$0 = (SignedFormatStructure) aObjectS755S0100000_50.l0;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator it = this$0.LIZJ.iterator();
        while (it.hasNext()) {
            C1F4Z c1f4z = (C1F4Z) it.next();
            boolean zAreEqual = Intrinsics.areEqual(c1f4z.LIZ().LIZ(obj), Boolean.TRUE);
            C2304981F4b c2304981F4bLIZ = c1f4z.LIZ();
            if (zBooleanValue != zAreEqual) {
                z = true;
            } else {
                z = false;
            }
            c2304981F4bLIZ.LIZJ(obj, Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }
}

package Y;

import X.C1320800kMl;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.presenter.FeedBottomDislikeUIPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ACallableS0S4201000_22 implements Callable {
    public final int $t;
    public int i6;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S4201000_22 aCallableS0S4201000_22) {
        String str = aCallableS0S4201000_22.s0;
        String str2 = aCallableS0S4201000_22.s1;
        String aid = ((Aweme) aCallableS0S4201000_22.l4).getAid();
        if (aid == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        C1320800kMl.LJ(str, str2, aid, String.valueOf(((Aweme) aCallableS0S4201000_22.l4).authorUserId), aCallableS0S4201000_22.s2, aCallableS0S4201000_22.s3, null, AFLambdaS380S0000000_22.get$arr$(148));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", aCallableS0S4201000_22.s0);
        eventMapBuilderNewBuilder.appendParam("group_id", ((Aweme) aCallableS0S4201000_22.l4).getAid());
        eventMapBuilderNewBuilder.appendParam("un_select_position", ((FeedBottomDislikeUIPresenter) aCallableS0S4201000_22.l5).s);
        eventMapBuilderNewBuilder.appendParam("select_position", aCallableS0S4201000_22.i6);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_dislike_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.presenter.FeedBottomDislikeUIPresenter", "com.ss.android.ugc.aweme.dislike.presenter.FeedBottomDislikeUIPresenter$mobShow$1$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS0S4201000_22 aCallableS0S4201000_22) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("group_id", aCallableS0S4201000_22.s0);
        eventMapBuilder.appendParam("enter_from", aCallableS0S4201000_22.s1);
        eventMapBuilder.appendParam("action_type", (String) ((Ref.ObjectRef) aCallableS0S4201000_22.l4).element);
        eventMapBuilder.appendParam("platform", (String) ((Ref.ObjectRef) aCallableS0S4201000_22.l5).element);
        eventMapBuilder.appendParam("is_long", aCallableS0S4201000_22.s2);
        eventMapBuilder.appendParam("logo_name", aCallableS0S4201000_22.s3);
        eventMapBuilder.appendParam("watermark_type", aCallableS0S4201000_22.i6);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watermark_share_download", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.ShareDownloadSuccessMonitor", "com.ss.android.ugc.aweme.share.ShareDownloadSuccessMonitor$Companion$monitorWaterMarkStatus$1", "call", "()Ljava/lang/Void;", "0");
        return null;
    }

    public ACallableS0S4201000_22(String str, String str2, Object obj, String str3, String str4, Object obj2, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.s1 = str2;
        this.l4 = obj;
        this.s2 = str3;
        this.s3 = str4;
        this.l5 = obj2;
        this.i6 = i;
    }
}

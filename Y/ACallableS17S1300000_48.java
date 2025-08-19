package Y;

import X.C1847660y4X;
import X.C1D4G;
import X.C1D4M;
import X.C2254131D4m;
import X.C410370FwG;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public class ACallableS17S1300000_48 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static final Object call$0(ACallableS17S1300000_48 aCallableS17S1300000_48) {
        IMUser iMUser = (IMUser) aCallableS17S1300000_48.l1;
        Context context = (Context) aCallableS17S1300000_48.l2;
        C1847660y4X.LIZ(iMUser, context, aCallableS17S1300000_48.s0, new ALambdaS879S0100000_48(context, 288));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS17S1300000_48 aCallableS17S1300000_48) {
        String strValueOf;
        String strReplace$default;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((C1D4G) aCallableS17S1300000_48.l1).LIZIZ);
        eventMapBuilderNewBuilder.appendParam("action_type", (String) ((Ref.ObjectRef) aCallableS17S1300000_48.l2).element);
        eventMapBuilderNewBuilder.appendParam("notice_type", ((C1D4G) aCallableS17S1300000_48.l1).LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("video_show_cnt", ((C1D4G) aCallableS17S1300000_48.l1).LJ);
        eventMapBuilderNewBuilder.appendParam("ignore_cnt", ((C1D4G) aCallableS17S1300000_48.l1).LJII);
        eventMapBuilderNewBuilder.appendParam("show_cnt", String.valueOf(((C1D4G) aCallableS17S1300000_48.l1).LIZJ));
        if (Intrinsics.areEqual(((C1D4G) aCallableS17S1300000_48.l1).LJIIIIZZ, "number_dot")) {
            strValueOf = String.valueOf(((C1D4G) aCallableS17S1300000_48.l1).LIZJ);
        } else {
            strValueOf = "";
        }
        eventMapBuilderNewBuilder.appendParam("number_cnt", strValueOf);
        eventMapBuilderNewBuilder.appendParam("show_click_interval_ms", aCallableS17S1300000_48.s0);
        String str = C2254131D4m.LJIJJLI;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "resume_", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        eventMapBuilderNewBuilder.appendParam("source", strReplace$default);
        C1D4M.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("content_source", C1D4M.LIZ());
        C2254131D4m.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("page_position", C2254131D4m.LIZJ());
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        if (Intrinsics.areEqual(((C1D4G) aCallableS17S1300000_48.l1).LJIIIIZZ, "number_dot") && (TextUtils.equals(((C1D4G) aCallableS17S1300000_48.l1).LIZ, "show") || TextUtils.equals(((C1D4G) aCallableS17S1300000_48.l1).LIZ, "click"))) {
            eventMapBuilderNewBuilder.appendParam("number_show_cnt", ((C1D4G) aCallableS17S1300000_48.l1).LJFF);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2254131D4m.LIZ(eventMapBuilderNewBuilder, (C1D4G) aCallableS17S1300000_48.l1);
        if (!C410370FwG.LIZ((Set) aCallableS17S1300000_48.l3)) {
            eventMapBuilderNewBuilder.appendParam("item_id_list", (Set) aCallableS17S1300000_48.l3);
        }
        C1D4G c1d4g = (C1D4G) aCallableS17S1300000_48.l1;
        if (c1d4g.LIZ()) {
            eventMapBuilderNewBuilder.appendParam("new_mate_cnt", c1d4g.LJFF);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_familiar_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics$mobFamiliarNotice$runnable$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS17S1300000_48(Object obj, C1D4G c1d4g, Ref.ObjectRef<String> objectRef, String str, Set<String> set) {
        this.$t = set;
        this.l1 = obj;
        this.l2 = c1d4g;
        this.s0 = objectRef;
        this.l3 = str;
    }
}

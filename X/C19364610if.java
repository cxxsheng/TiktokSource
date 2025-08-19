package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10if, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19364610if implements InterfaceC19364310ic {
    public static final C19364610if LIZ = new C19364610if();
    public static String LIZIZ = "";
    public static long LIZJ;
    public static boolean LIZLLL;

    @Override // X.InterfaceC19364310ic
    public final void LIZ() {
        LIZLLL = true;
    }

    public static void LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZJ > 0) {
            return;
        }
        LIZJ = 0L;
        LIZLLL = false;
        LIZIZ = enterFrom;
        LIZJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC19364310ic
    public final void LIZIZ(String action, RelationItemViewMobParams mobParams) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (LIZJ > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LIZIZ);
            eventMapBuilderNewBuilder.appendParam("event_type", action);
            eventMapBuilderNewBuilder.appendParam("if_act", LIZLLL ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - LIZJ);
            eventMapBuilderNewBuilder.appendParam("card_type", mobParams.LJJII);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("big_follow_card_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bigcard.utils.FeedRecommendUserExitActionMobHelper", "com.ss.android.ugc.aweme.bigcard.utils.FeedRecommendUserExitActionMobHelper", "exit", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/recuser/config/RelationItemViewMobParams;)V", "0");
        }
        LIZIZ = "";
        LIZJ = 0L;
        LIZLLL = false;
    }
}

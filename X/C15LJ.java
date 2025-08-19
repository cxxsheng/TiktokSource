package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15LJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15LJ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(final String enterFrom, final String position) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(position, "position");
        C0VO9.LIZ(new Runnable() { // from class: X.01x4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                eventMapBuilderNewBuilder.appendParam("click_position", position);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_personal_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recall.RecallPersonalRecommendTracker", "com.ss.android.ugc.aweme.recall.RecallPersonalRecommendTracker$onHomeDialogClick$1", "run", "()V", "0");
            }
        });
    }
}

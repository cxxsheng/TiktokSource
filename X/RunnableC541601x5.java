package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.01x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC541601x5 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public RunnableC541601x5(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.a);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_personal_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recall.RecallPersonalRecommendTracker", "com.ss.android.ugc.aweme.recall.RecallPersonalRecommendTracker$onHomeDialogShow$1", "run", "()V", "0");
    }
}

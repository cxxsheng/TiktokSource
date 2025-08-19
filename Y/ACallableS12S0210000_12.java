package Y;

import X.C19305510Xy;
import X.C540770L2q;
import X.C559630LqQ;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes5.dex */
public class ACallableS12S0210000_12 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final Object call$0(ACallableS12S0210000_12 aCallableS12S0210000_12) {
        boolean z;
        try {
            NotificationContent notificationContentBuildImAssembleNotificationContent = ImInnerPushManager.INSTANCE.buildImAssembleNotificationContent(aCallableS12S0210000_12.z2, (ArrayList) aCallableS12S0210000_12.l0);
            TraceLog traceLog = (TraceLog) aCallableS12S0210000_12.l1;
            IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
            if (notificationContentBuildImAssembleNotificationContent == null) {
                z = true;
            } else {
                z = false;
            }
            pairArr[1] = TuplesKt.to("content is null", Boolean.valueOf(z));
            IMLog2.LJIIJ(iMModuleTag, "ImInnerPushManager_showAggregatedNotification build", MapsKt__MapsKt.mapOf(pairArr));
            return notificationContentBuildImAssembleNotificationContent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ImInnerPushManager$showAggregatedNotification$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }

    public static final Object call$1(ACallableS12S0210000_12 aCallableS12S0210000_12) {
        try {
            C540770L2q.LIZIZ.LJFF();
            C19305510Xy.LIZ("PostDraftComponent <loadDraftBox> before query");
            long jCurrentTimeMillis = System.currentTimeMillis();
            final AwemeDraft awemeDraftQueryFirstNormalDraft = ((IAVDraftService) aCallableS12S0210000_12.l0).queryFirstNormalDraft();
            PostDraftComponent postDraftComponent = (PostDraftComponent) aCallableS12S0210000_12.l1;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            postDraftComponent.getClass();
            PostDraftComponent.LJIIL(jCurrentTimeMillis2);
            final PostDraftComponent postDraftComponent2 = (PostDraftComponent) aCallableS12S0210000_12.l1;
            final boolean z = aCallableS12S0210000_12.z2;
            Worker.postMain(new Runnable() { // from class: X.0L2p
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    if (awemeDraftQueryFirstNormalDraft == null) {
                        C19305510Xy.LIZ("PostDraftComponent <loadDraftBox> draft = null");
                        postDraftComponent2.LJIIJ();
                    } else {
                        C19305510Xy.LIZ("PostDraftComponent <loadDraftBox> done");
                        postDraftComponent2.LJIILJJIL(awemeDraftQueryFirstNormalDraft, z);
                    }
                }
            });
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab2.pos.com3.my.PostDraftComponent$loadDraftBox$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            C19305510Xy.LIZ("PostDraftComponent <loadDraftBox> draft_plugin_load_error " + Log.getStackTraceString(th));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "crash " + th.getStackTrace());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("post_draft_ability_is_null", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent$loadDraftBox$1", "call", "()Ljava/lang/Object;", "0");
            CrashlyticsWrapper.logException(th);
            return null;
        }
    }

    public ACallableS12S0210000_12(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}

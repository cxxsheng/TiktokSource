package Y;

import X.C0H60;
import X.C1046320dE3;
import X.C1690690tzM;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ACallableS2S1200100_24 implements Callable {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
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

    public static final Object call$0(ACallableS2S1200100_24 aCallableS2S1200100_24) throws JSONException {
        String uid;
        User userLIZIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("group_id", ((CommentListFragment) aCallableS2S1200100_24.l1).getAwemeId());
            C0H60.LIZIZ = SystemClock.uptimeMillis() - aCallableS2S1200100_24.j3;
            jSONObject.put("duration", String.valueOf(C0H60.LIZIZ));
            long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            C1046320dE3.LIZJ.getClass();
            jSONObject.put("when", currentPosition + (C1046320dE3.LIZLLL * C1046320dE3.LJ));
            jSONObject.put("repeat", C1046320dE3.LIZLLL);
            if (Intrinsics.areEqual((Boolean) aCallableS2S1200100_24.l2, Boolean.TRUE) && TextUtils.equals("playlet", ((CommentListFragment) aCallableS2S1200100_24.l1).j.getEventType())) {
                jSONObject.put("playlet_id", aCallableS2S1200100_24.s0);
                CommentRoot<?> commentRoot = ((CommentListFragment) aCallableS2S1200100_24.l1).k;
                if (commentRoot == null || (userLIZIZ = commentRoot.LIZIZ()) == null || (uid = userLIZIZ.getUid()) == null) {
                    uid = "";
                }
                jSONObject.put("author_id", uid);
                jSONObject.put("business", "playlet");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.lis.mon.CommentPageLoadTimeMonitor$recordPageLoadTimeOld$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("comment_list", jSONObject, "com.ss.android.ugc.aweme.comment.ui.list.monitor.CommentPageLoadTimeMonitor", "com.ss.android.ugc.aweme.comment.ui.list.monitor.CommentPageLoadTimeMonitor$recordPageLoadTimeOld$1", "call", "()Ljava/lang/Object;", "0");
        return null;
    }

    public static final Object call$1(ACallableS2S1200100_24 aCallableS2S1200100_24) throws JSONException {
        String uid;
        User userLIZIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("group_id", ((CommentListFragment) aCallableS2S1200100_24.l1).getAwemeId());
            C0H60.LIZIZ = SystemClock.uptimeMillis() - aCallableS2S1200100_24.j3;
            jSONObject.put("duration", String.valueOf(C0H60.LIZIZ));
            long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            C1046320dE3.LIZJ.getClass();
            jSONObject.put("when", currentPosition + (C1046320dE3.LIZLLL * C1046320dE3.LJ));
            jSONObject.put("repeat", C1046320dE3.LIZLLL);
            if (Intrinsics.areEqual((Boolean) aCallableS2S1200100_24.l2, Boolean.TRUE) && TextUtils.equals("playlet", ((CommentListFragment) aCallableS2S1200100_24.l1).j.getEventType())) {
                jSONObject.put("playlet_id", aCallableS2S1200100_24.s0);
                CommentRoot<?> commentRoot = ((CommentListFragment) aCallableS2S1200100_24.l1).k;
                if (commentRoot == null || (userLIZIZ = commentRoot.LIZIZ()) == null || (uid = userLIZIZ.getUid()) == null) {
                    uid = "";
                }
                jSONObject.put("author_id", uid);
                jSONObject.put("business", "playlet");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.CommentListFragment$recordPageLoadTimeOld$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("comment_list", jSONObject, "com.ss.android.ugc.aweme.comment.ui.CommentListFragment", "com.ss.android.ugc.aweme.comment.ui.CommentListFragment$recordPageLoadTimeOld$1", "call", "()Ljava/lang/Object;", "0");
        return null;
    }

    public ACallableS2S1200100_24(CommentListFragment commentListFragment, long j, Boolean bool, String str, int i) {
        this.$t = i;
        this.l1 = commentListFragment;
        this.j3 = j;
        this.l2 = bool;
        this.s0 = str;
    }
}

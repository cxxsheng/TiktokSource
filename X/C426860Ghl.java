package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.FileTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.PageTrackNode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ghl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426860Ghl {
    public static final void LJ(PageTrackNode node, Integer num, String str) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            DraftEventTracker draftEventTracker = DraftEventTracker.LIZ;
            C426880Ghn c426880Ghn = new C426880Ghn(node);
            c426880Ghn.LIZJ = num;
            c426880Ghn.LIZLLL = str;
            DraftEventTracker.LIZ(c426880Ghn);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.BizExtKt", "draftPageLog", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LIZLLL(BriefAwemeDraft briefAwemeDraft, FileTrackNode node, String target, String extra) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(extra, "extra");
        try {
            DraftEventTracker draftEventTracker = DraftEventTracker.LIZ;
            C426870Ghm c426870Ghm = new C426870Ghm(node);
            c426870Ghm.LIZJ = briefAwemeDraft;
            c426870Ghm.LIZLLL = target;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", extra);
            c426870Ghm.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            DraftEventTracker.LIZ(c426870Ghm);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.BizExtKt", "draftFileLog", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LIZ(BriefAwemeDraft briefAwemeDraft, CurdTrackNode node, String scene, DraftTrackEvent.NodeStatus nodeStatus, String str) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZIZ(briefAwemeDraft, node, scene, nodeStatus, str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft r20, com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode r21, java.lang.String r22, com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent.NodeStatus r23, java.lang.String r24, java.lang.Integer r25) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C426860Ghl.LIZIZ(com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft, com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode, java.lang.String, com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent$NodeStatus, java.lang.String, java.lang.Integer):void");
    }
}

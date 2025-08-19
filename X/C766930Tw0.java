package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766930Tw0 {
    public static final String LIZ(NLETrack nLETrack) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Object obj = null;
        if (!nLETrack.hasExtra("InfiniTrackNameInExtra")) {
            return null;
        }
        try {
            objCreateFailure = nLETrack.getExtra("InfiniTrackNameInExtra");
            if (objCreateFailure == null) {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.mai10.tra50", "gext2tratyna", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final boolean LIZIZ(NLETrack nLETrack, C766990Tw6 nleTrackMsg) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(nleTrackMsg, "nleTrackMsg");
        if (nleTrackMsg.LIZ) {
            return nLETrack.LJJLIIIJ();
        }
        return Intrinsics.areEqual(LIZ(nLETrack), nleTrackMsg.LIZIZ);
    }
}

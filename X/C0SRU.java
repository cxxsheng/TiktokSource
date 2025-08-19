package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRU {
    public static C0SRS LIZ(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            return (C0SRS) CukaieManifest.LJ().fromJson(json, C0SRS.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.adv.v2.ef.AdvanceEffectExtraDataModel$Companion", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            return null;
        }
    }
}

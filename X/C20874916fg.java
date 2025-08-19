package X;

import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20874916fg {
    public static final C20875016fh LIZ(IProfitInteractionScoreMessage iProfitInteractionScoreMessage) {
        Intrinsics.checkNotNullParameter(iProfitInteractionScoreMessage, "<this>");
        C20875016fh c20875016fh = new C20875016fh();
        try {
            JSONObject jSONObject = new JSONObject(iProfitInteractionScoreMessage.getExtraJson());
            c20875016fh.LIZ = jSONObject.optString("change_status_anchor_name");
            c20875016fh.LIZIZ = String.valueOf(jSONObject.optLong("change_status_anchor_id"));
            Result.m1866constructorimpl(Unit.INSTANCE);
            return c20875016fh;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.lin.mo.ipr3", "gex", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return c20875016fh;
        }
    }
}

package X;

import com.bytedance.android.livesdkapi.depend.model.live.HeadBubble;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924930a4G {
    public static boolean LIZ(HeadBubble bubble) {
        Object objCreateFailure;
        Boolean boolLJI;
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        try {
            objCreateFailure = (JsonObject) GsonUtil.fromJson(bubble.getExtra(), JsonObject.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.tre8", "shoautoptapanafenlivro", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonObject jsonObject = (JsonObject) objCreateFailure;
        if (jsonObject == null || (boolLJI = JsonObjectExtensionKt.LJI(jsonObject, "show_task_panel")) == null) {
            return false;
        }
        return boolLJI.booleanValue();
    }
}

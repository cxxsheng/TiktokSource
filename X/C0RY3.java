package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.ugc.aweme.importmodel.Import;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RY3, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RY3 {
    public final Import LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public int LIZLLL;

    public C0RY3(Import importCompat, String creationId, boolean z) {
        Intrinsics.checkNotNullParameter(importCompat, "importCompat");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = importCompat;
        this.LIZIZ = creationId;
        this.LIZJ = z;
    }

    public static void LIZ(C0RY3 c0ry3, int i, long j, long j2, C1ANJ c1anj) {
        c0ry3.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fps_time", String.valueOf(j));
            jSONObject.put("compile_time", String.valueOf(j2));
            jSONObject.put("singleVideoAutoClip", ProfileManager.VERSION);
            jSONObject.put("is_hard_encode", String.valueOf(c1anj.LJI));
            jSONObject.put("fps", String.valueOf(c1anj.LJFF));
            jSONObject.put("errorCode", String.valueOf(0));
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "");
            TerminalMonitor.monitorStatusRate("av_ve_import_compile", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.edi.edi15", "mocom4pr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}

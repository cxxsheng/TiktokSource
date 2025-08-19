package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C494901pY {
    public static final void LIZ(JSONObject jSONObject, JSONObject json) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Iterator<String> itKeys = json.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Result.m1866constructorimpl(jSONObject.putOpt(next, json.opt(next)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.ut.JsonUtilsKt", "mer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}

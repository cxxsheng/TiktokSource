package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.025o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5741025o {
    public static JsonObject LIZ(Uri uri) {
        JsonObject jsonObject = new JsonObject();
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "queryParameterNames");
            for (String str : queryParameterNames) {
                jsonObject.addProperty(str, uri.getQueryParameter(str));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jsonObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.se.lat.lat8", "cqjob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jsonObject;
        }
    }
}

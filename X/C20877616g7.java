package X;

import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16g7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20877616g7 {
    public static final String LIZ(IClientAttachedInfo iClientAttachedInfo) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(iClientAttachedInfo, "<this>");
        try {
            objCreateFailure = Json.getGson().toJson(iClientAttachedInfo);
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "gson.toJson(obj)");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.lin.mo.icl2", "tp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }
}

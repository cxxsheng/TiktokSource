package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380300Eor {
    public static final /* synthetic */ int LIZ = 0;

    public static JsonObject LIZ(String uid) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(uid, "uid");
        PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
        privacyIdlModel.setOriginUid(uid);
        Object obj = null;
        try {
            JsonElement jsonElement = GsonUtil.toJsonElement(privacyIdlModel);
            if (jsonElement instanceof JsonObject) {
                objCreateFailure = (JsonObject) jsonElement;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.imcontact.dat.pri.PrivacyDataReportUtils", "generatePrivacyIdlModel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonObject) obj;
    }
}

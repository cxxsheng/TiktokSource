package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TtY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765410TtY {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    public static OpenPlatformMicroAppExtraInfo LIZ(String str, MicroAppModel microAppModel) {
        Object objCreateFailure;
        MicroAppModel microAppModel2 = microAppModel;
        if (microAppModel == 0) {
            try {
                microAppModel = C09E0.LIZ().fromJson(str, MicroAppModel.class);
                Result.m1866constructorimpl(Unit.INSTANCE);
                microAppModel2 = microAppModel;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.ope49", "buoppla1micappexi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                microAppModel2 = microAppModel;
            }
        }
        if (microAppModel2 == null) {
            return null;
        }
        try {
            objCreateFailure = new JSONObject(microAppModel2.getExtra());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.edi.ope49", "buoppla1micappexi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            return null;
        }
        String appId = microAppModel2.getAppId();
        int iOptInt = jSONObject.optInt("pai_douyin_test", 0);
        boolean zOptBoolean = jSONObject.optBoolean("hide_micro_app_anchor_entrance", false);
        String strOptString = jSONObject.optString("channel", "");
        String strOptString2 = jSONObject.optString("from", "");
        String strOptString3 = jSONObject.optString("mp_shoot_way", "");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        return new OpenPlatformMicroAppExtraInfo(appId, iOptInt, zOptBoolean, strOptString, strOptString2, strOptString3);
    }
}

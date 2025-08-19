package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.08DZ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08DZ {
    public static final String LIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        Object obj;
        String str;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
        Object obj2 = null;
        if (business_data == null || (obj = business_data.get(MiPushMessage.KEY_EXTRA)) == null) {
            return null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = JSONObjectProtectorUtils.getString(new JSONObject(str), "recommend_music_id");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ut.gen45", "grec2muid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (String) obj2;
    }
}

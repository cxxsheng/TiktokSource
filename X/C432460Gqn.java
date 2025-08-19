package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Gqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432460Gqn {
    public static final boolean LIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        try {
            if (TextUtils.isEmpty(cKGenericTemplateModel.getBiz_extra()) || (jSONObjectOptJSONObject = new JSONObject(cKGenericTemplateModel.getBiz_extra()).optJSONObject("trans_metrics")) == null) {
                return false;
            }
            if (jSONObjectOptJSONObject.optInt("rec_tag") != 8) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.gen13.dat.CKGenericTemplateModelExtKt", "isMusicRecommendTemplateModel", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}

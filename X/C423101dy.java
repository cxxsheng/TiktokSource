package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

@ABKey("groupon_bff_params")
/* renamed from: X.01dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C423101dy {
    public static final Map<String, Map<String, String>> LIZ;

    static {
        Object objCreateFailure;
        Object obj = null;
        try {
            JsonElement jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "groupon_bff_params", 31744, JsonElement.class, null);
            if (jsonElement != null) {
                objCreateFailure = (Map) C021T.LIZIZ().fromJson(jsonElement, new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.01dz
                }.getType());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.bff.GrouponBffParams", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        LIZ = (Map) obj;
    }
}

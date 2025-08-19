package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

@ABKey("rifle_ab_aweme")
/* renamed from: X.01SP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SP {

    @Group(isDefault = true)
    public static final JsonObject LIZ;

    static {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        Boolean bool = Boolean.TRUE;
        jsonObject2.addProperty("enable_xbridge_v3", bool);
        jsonObject2.addProperty("enable_web_xbridge_v3", bool);
        jsonObject2.addProperty("context_provider_register_option", (Number) 3);
        jsonObject.add("rifle_self_settings", jsonObject2);
        LIZ = jsonObject;
    }

    @JvmStatic
    public static final String LIZ() {
        Object objCreateFailure;
        Object obj = "";
        try {
            JsonObject jsonObject = (JsonObject) ABManager.getInstance().getValueSafely(true, "rifle_ab_aweme", 31744, JsonObject.class, LIZ);
            if (jsonObject == null || (objCreateFailure = jsonObject.toString()) == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.rif.rif5", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}

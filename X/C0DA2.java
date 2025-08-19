package X;

import com.bytedance.android.ec.model.InnerFlowAdRawData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

/* renamed from: X.0DA2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DA2 {
    public static final /* synthetic */ int LIZ = 0;

    public static InnerFlowAdRawData LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (InnerFlowAdRawData) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<InnerFlowAdRawData>() { // from class: X.0DA3
            }.getType());
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.vie1.inn21", "con1traadd", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            return null;
        }
    }
}

package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0oMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474540oMj implements InterfaceC1477360oRH {
    public final /* synthetic */ C1474530oMi LIZ;

    public C1474540oMj(C1474530oMi c1474530oMi) {
        this.LIZ = c1474530oMi;
    }

    @Override // X.InterfaceC1477360oRH
    public final void LIZ(C2055407uf config) throws JSONException {
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            LJIIZILJ(FastJSONObject.anyToJSONObject(GsonHelper.get(), config));
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.GetCounterRuleInfoMethod$call$1", "osu", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C1474530oMi c1474530oMi = this.LIZ;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            c1474530oMi.LJIIL(-1, null, message);
        }
    }

    @Override // X.InterfaceC1477360oRH
    public final void onFailed(int i, String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LJIIL(i, null, errorMsg);
    }
}

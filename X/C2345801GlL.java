package X;

import android.content.Context;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345801GlL extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("ListVisibility");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        boolean z;
        JSONObject jSONObject2 = jSONObject;
        if (context != null && jSONObject2 != null) {
            String strOptString = jSONObject2.optString("room_id");
            if (strOptString != null && strOptString.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z && this != null) {
                this.LIZ.LIZ("room_id is null");
            }
            String strOptString2 = jSONObject2.optString("room_unique_key");
            if ((strOptString2 == null || strOptString2.length() == 0) && this != null) {
                this.LIZ.LIZ("room_unique_key is null");
            }
            String strOptString3 = jSONObject2.optString("component");
            if ((strOptString3 == null || strOptString3.length() == 0) && this != null) {
                LIZIZ(interfaceC2346711Gmo, "component is null");
                return;
            }
            try {
                boolean z2 = JSONObjectProtectorUtils.getBoolean(jSONObject2, "visible");
                boolean zOptBoolean = jSONObject2.optBoolean("reset_state", false);
                C0OWG c0owgLIZIZ = C623840OSd.LIZIZ(strOptString, strOptString2);
                if (c0owgLIZIZ != null) {
                    if (c0owgLIZIZ.isDialogShowing()) {
                        Intrinsics.checkNotNull(strOptString3);
                        c0owgLIZIZ.IN(strOptString3, z2, zOptBoolean);
                        if (interfaceC2346711Gmo == null) {
                            return;
                        }
                        interfaceC2346711Gmo.onSuccess();
                        return;
                    }
                    LIZIZ(interfaceC2346711Gmo, "live list instance of room_id[" + strOptString + "] is hidden");
                    return;
                }
                LIZIZ(interfaceC2346711Gmo, "cannot find live list instance of room_id[" + strOptString + ']');
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.abi.liv483", "exe", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                LIZIZ(interfaceC2346711Gmo, "visibility of component is not specified");
                return;
            }
        }
        LIZIZ(interfaceC2346711Gmo, "context or params is null");
    }
}

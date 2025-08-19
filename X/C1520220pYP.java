package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.PermissionConfig;
import com.bytedance.ies.web.jsbridge2.SwitchConfigEnum;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pYP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520220pYP implements InterfaceC1520460pYn {
    public final /* synthetic */ List LIZ;
    public final /* synthetic */ Executor LIZIZ;
    public final /* synthetic */ PermissionConfig LIZJ;

    @Override // X.InterfaceC1520460pYn
    public final void LIZ(final String str) {
        boolean z;
        C1520320pYZ c1520320pYZ = JsBridge2.LJIIJ;
        if (c1520320pYZ.LIZ() != null && c1520320pYZ.LIZ().LIZ(SwitchConfigEnum.PERMISSION_CONFIG_SYNC_PARSE_SWITCH)) {
            z = true;
        } else {
            z = false;
        }
        Runnable runnable = new Runnable() { // from class: X.0pYQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.LIZ != null) {
                    C1519850pXo c1519850pXo = new C1519850pXo();
                    c1519850pXo.LIZJ(Boolean.valueOf(!TextUtils.isEmpty(str)), "value");
                    c1519850pXo.LIZ("label_permission_storage", this.b.LIZ);
                }
                if (!TextUtils.isEmpty(str)) {
                    try {
                        this.b.LIZJ.LJ(this.b.LIZ, new JSONObject(str));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.PermissionConfig$1$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        };
        if (z) {
            runnable.run();
        } else {
            this.LIZIZ.execute(runnable);
        }
    }

    public C1520220pYP(PermissionConfig permissionConfig, List list, Executor executor) {
        this.LIZJ = permissionConfig;
        this.LIZ = list;
        this.LIZIZ = executor;
    }
}

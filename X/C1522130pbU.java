package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0pbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522130pbU extends AbstractC1522160pbX {
    public final String LIZIZ = "BuiltInPermissionConfigLoader";

    @Override // X.AbstractC1522160pbX
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1522160pbX
    public final JSONObject LIZIZ() {
        String strProvideBuiltInPermissionConfig;
        IPermissionConfigProvider iPermissionConfigProvider = this.LIZ;
        if (iPermissionConfigProvider != null) {
            strProvideBuiltInPermissionConfig = iPermissionConfigProvider.provideBuiltInPermissionConfig();
        } else {
            strProvideBuiltInPermissionConfig = null;
        }
        if (strProvideBuiltInPermissionConfig != null) {
            try {
                return new JSONObject(strProvideBuiltInPermissionConfig);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.aut.loa.bui12", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return null;
    }
}

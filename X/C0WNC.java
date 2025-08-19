package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0WNC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WNC {
    public static final /* synthetic */ int LIZ = 0;

    public static C1574880qyZ LIZ(Context context) {
        SharedPreferences sharedPreferences;
        String string;
        Object objCreateFailure;
        Object obj = null;
        if (context == null || (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "LOKI_DEV_SP_NAMESPACE", 0)) == null || (string = sharedPreferences.getString("SP_STORE_SETTINGS_KEY", null)) == null) {
            return null;
        }
        try {
            Lazy lazy = GsonUtils.LIZ;
            objCreateFailure = (C1574880qyZ) GsonUtils.LIZ(string, C1574880qyZ.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_base.dev.SettingsSpHelper", "gset1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1574880qyZ) obj;
    }
}

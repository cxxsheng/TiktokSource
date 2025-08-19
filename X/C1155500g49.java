package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0g49, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155500g49 {
    public final C1150310fvm LIZ;

    public C1155500g49() {
        Object objCreateFailure;
        try {
            objCreateFailure = C1150310fvm.LIZ();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.SettingsStorage", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.LIZ = (C1150310fvm) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
    }

    public final JSONObject LIZ() {
        Object objCreateFailure;
        boolean z;
        Object obj = null;
        try {
            C1150310fvm c1150310fvmLIZ = this.LIZ;
            if (c1150310fvmLIZ == null) {
                c1150310fvmLIZ = C1150310fvm.LIZ();
                Intrinsics.checkExpressionValueIsNotNull(c1150310fvmLIZ, "SharePrefHelper.getInstance()");
            }
            String strLIZJ = c1150310fvmLIZ.LIZJ("cat_settings", "");
            if (strLIZJ != null && strLIZJ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    objCreateFailure = new JSONObject(strLIZJ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.SettingsStorage", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } else {
                try {
                    C1150310fvm c1150310fvmLIZ2 = this.LIZ;
                    if (c1150310fvmLIZ2 == null) {
                        c1150310fvmLIZ2 = C1150310fvm.LIZ();
                        Intrinsics.checkExpressionValueIsNotNull(c1150310fvmLIZ2, "SharePrefHelper.getInstance()");
                    }
                    objCreateFailure = new JSONObject(c1150310fvmLIZ2.LIZJ("app_settings", "")).optJSONObject("sdk_key_LuckyCat");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.man.SettingsStorage", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    return null;
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ug.sd.lu.im.man.SettingsStorage", "rea", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JSONObject) obj;
    }
}

package X;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0H25, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H25 {
    public static final Bundle LIZ(Intent intent) {
        Object objCreateFailure;
        try {
            objCreateFailure = intent.getExtras();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.IntentUtilsKt", "getSafetyExtra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Bundle) objCreateFailure;
    }

    public static final String LIZIZ(Intent intent, String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = intent.getStringExtra(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.IntentUtilsKt", "getSafetyStringExtra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }
}

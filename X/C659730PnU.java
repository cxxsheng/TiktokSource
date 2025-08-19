package X;

import android.net.Uri;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0PnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659730PnU {
    public final String LIZ = new SSettingKey<String>() { // from class: X.0PsV
    }.getValue();
    public final boolean LIZIZ = !new SSettingKey<Boolean>() { // from class: X.0Okp
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue().booleanValue();

    public final String LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Uri.parse(this.LIZ).buildUpon().appendQueryParameter("sdkVersion", ProfileManager.VERSION).build().toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.sc.im.ge.gec21", "gur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("web_url_params_security_intercept")
/* renamed from: X.019a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3283019a {
    public static final C3283019a LIZ = new C3283019a();

    @Group(isDefault = true)
    public static final C360601Ll LIZIZ = new C360601Ll();

    public static C360601Ll LIZ() {
        C360601Ll c360601Ll;
        try {
            c360601Ll = (C360601Ll) SettingsManager.getInstance().getValueSafely("web_url_params_security_intercept", C360601Ll.class, LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.set1.web92", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (c360601Ll != null) {
            return c360601Ll;
        }
        Result.m1866constructorimpl(null);
        return LIZIZ;
    }
}

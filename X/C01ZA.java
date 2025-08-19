package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.01ZA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZA {
    public static final C01ZA LIZ = new C01ZA();

    public static String LIZ() {
        boolean z;
        String schema = null;
        try {
            schema = C01Z8.LIZIZ.LIZ.getDouyinOrder().getSchema();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.uti.SettingsHelper", "getProfileExpandMallSchema", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (schema != null && schema.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "sslocal://nativemall/wholepage?enter_from=personal_homepage";
        }
        return schema;
    }
}

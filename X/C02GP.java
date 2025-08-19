package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.02GP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GP {
    public static final JSONObject LIZ(String str) {
        try {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.com14.roo2.ent2.awe80", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}

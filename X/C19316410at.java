package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.10at, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19316410at {
    public static final C19349110gA LIZ(C19290610Sf c19290610Sf) {
        String strLIZLLL;
        Object objCreateFailure;
        Object obj = null;
        if (c19290610Sf != null && (strLIZLLL = c19290610Sf.LIZLLL(ProfileSchemaKey.RECOMMEND_USER_TO_PROFILE_JSON)) != null && strLIZLLL.length() != 0) {
            try {
                if (C285050Azc.LIZ == null) {
                    C285050Azc.LIZ = new Gson();
                }
                objCreateFailure = (C19349110gA) GsonProtectorUtils.fromJson(C285050Azc.LIZ, strLIZLLL, C19349110gA.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.rel1.ut.pro144", "grec2ustpropar", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            C19349110gA c19349110gA = (C19349110gA) obj;
            if (c19349110gA != null) {
                return c19349110gA;
            }
        }
        return new C19349110gA();
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.0j2I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269670j2I {
    public static final long LIZ(String str) {
        String value;
        Intrinsics.checkNotNullParameter(str, "<this>");
        long j = -1;
        try {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("\\d+"), str, 0, 2, null);
            if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null) {
                return -1L;
            }
            j = Long.parseLong(value);
            return j;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ut.mem18", "patlon", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse string to int failed! errorMsg = ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ToolsLogUtil.e(genericTemplatePerfOpt, StringBuilderCache.release(sb));
            }
            return j;
        }
    }
}

package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.io.File;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ktz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536360Ktz {
    public final Context LIZ;
    public final C536370Ku0 LIZIZ;

    public C536360Ktz(Context context, C536370Ku0 fileResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileResult, "fileResult");
        this.LIZ = context;
        this.LIZIZ = fileResult;
    }

    public static Pair LIZ(Context context, String str, String str2) {
        Object objCreateFailure;
        Pair pair = TuplesKt.to(Boolean.FALSE, "");
        if (!FileUtils.LIZ(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAndCopyFile, src file not exist: ");
            sb.append(str);
            RelationLog.i("avatar_setting_log", StringBuilderCache.release(sb));
            return pair;
        }
        File fileLIZIZ = C540020Kzt.LIZIZ(context);
        if (fileLIZIZ == null) {
            RelationLog.i("avatar_setting_log", "checkAndCopyFile, fail, dir null");
            return pair;
        }
        String absolutePath = new File(fileLIZIZ, str2).getAbsolutePath();
        try {
            C2376081Ht5.LIZ(new File(str), new File(absolutePath));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.rel1.ava.log1.ava12", "chandcopfi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return TuplesKt.to(Boolean.TRUE, absolutePath);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkAndCopyFile, copy failed, ");
            sb2.append(str);
            sb2.append(" -> ");
            sb2.append(absolutePath);
            sb2.append(", ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            RelationLog.i("avatar_setting_log", StringBuilderCache.release(sb2));
            return pair;
        }
        return TuplesKt.to(Boolean.TRUE, absolutePath);
    }
}

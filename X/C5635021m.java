package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5635021m {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            Uri uri = Uri.parse(schema);
            return new Pair(uri.getQueryParameter("channel"), uri.getQueryParameter("bundle"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.SchemaUtils", "gcha2bun", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return new Pair(null, null);
        }
    }
}

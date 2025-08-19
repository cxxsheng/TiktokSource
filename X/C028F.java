package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.028F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028F {
    public static final String LIZ(String str) {
        Object objCreateFailure;
        Object obj = null;
        if (StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            objCreateFailure = uri.buildUpon().clearQuery().toString();
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "toString(...)");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ca.tab36", "gk", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}

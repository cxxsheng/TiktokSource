package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2070007x1 {
    public static final String LIZ(String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            objCreateFailure = Uri.parse(str).getQueryParameter("version_type");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.o.ope81", "vety", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }
}

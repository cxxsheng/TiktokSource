package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08DX, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08DX {
    public static final boolean LIZ(String str, AbstractC21490618wn clickHandler) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            objCreateFailure = Uri.parse(str).getHost();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.man1.generalcomponent.MethodExtKt", "isHostMatched", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null && (CollectionsKt___CollectionsKt.contains(clickHandler.getMatchedUriHost(), objCreateFailure) || clickHandler.getMatchedUriHost().contains(str))) {
            return true;
        }
        return false;
    }
}

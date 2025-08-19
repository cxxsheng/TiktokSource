package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0B3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286280B3v {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(Throwable th) {
        int errorCode;
        String message;
        int i = 0;
        if (th instanceof ApiServerException) {
            errorCode = ((ApiException) th).getErrorCode();
            message = ((ApiServerException) th).getErrorMsg();
        } else {
            if (th instanceof NetworkErrorException) {
                errorCode = ((NetworkErrorException) th).statusCode;
            } else if (th instanceof ApiException) {
                errorCode = ((ApiException) th).getErrorCode();
            } else {
                errorCode = 0;
            }
            if (th instanceof NetworkErrorException) {
                message = ((NetworkErrorException) th).getMessage();
            } else if (th instanceof Exception) {
                message = th.getMessage();
            } else {
                message = null;
            }
        }
        if (errorCode == 0) {
            if (message == null) {
                return 0;
            }
            try {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) message, "InternalErrorCode=", 0, false, 6, (Object) null);
                String strSubstring = message.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) message, ',', iLastIndexOf$default, false, 4, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                i = Integer.parseInt(strSubstring);
                return i;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.n.im.ut.liv531", "paint1ercod", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                Integer numValueOf = Integer.valueOf(i);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = numValueOf;
                }
                return ((Number) objCreateFailure).intValue();
            }
        }
        return errorCode;
    }
}

package X;

import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC553610Lgi implements InterfaceC2193731Ame {
    @Override // X.InterfaceC2193731Ame
    public final boolean LIZ(Throwable failReason) {
        boolean z;
        ApiException apiException;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        Throwable cause = failReason.getCause();
        if ((cause instanceof ApiServerException) && (apiException = (ApiException) cause) != null && apiException.getErrorCode() == 1000057) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}

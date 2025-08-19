package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.067t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15990067t {
    public static final void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (Intrinsics.areEqual("local_test", ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getChannel())) {
            ALogger.e("Errors", message, new Throwable(message));
        }
    }
}

package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C9F, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C9F {
    public static final void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!Intrinsics.areEqual("local_test", ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getChannel())) {
        } else {
            throw new IllegalAccessError(message);
        }
    }
}

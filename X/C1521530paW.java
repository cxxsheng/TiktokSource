package X;

import android.content.Context;
import com.bytedance.android.latch.LatchProcessOptions;
import com.lynx.react.bridge.JavaOnlyMap;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0paW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521530paW implements InterfaceC1512310pLe {
    public static final C1521520paV LIZ = new Function3<Context, String, LatchProcessOptions, InterfaceC1512310pLe>() { // from class: X.0paV
        @Override // kotlin.jvm.functions.Function3
        public final InterfaceC1512310pLe invoke(Context context, String pageUrl, LatchProcessOptions processOptions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
            Intrinsics.checkNotNullParameter(processOptions, "processOptions");
            return new C1521530paW();
        }
    };

    @Override // X.InterfaceC1512310pLe
    public final void release() {
    }

    @Override // X.InterfaceC1512310pLe
    public final void LIZ(String methodName, JavaOnlyMap params, InterfaceC1510340pIT callback) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFail("Not yet implemented");
    }
}

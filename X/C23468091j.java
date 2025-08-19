package X;

import com.bytedance.android.ec.sdk.initalizer.ECBizInitializer;
import com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$Companion$toInitRunnable$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.091j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23468091j {
    public static void LIZ(ECBizInitializer[] eCBizInitializerArr) {
        CoroutineDispatcher context = Dispatchers.getUnconfined();
        Intrinsics.checkNotNullParameter(eCBizInitializerArr, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        new ECBizInitializer$Companion$toInitRunnable$1(context, eCBizInitializerArr).run();
    }
}

package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ecc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372710Ecc {
    public static final C372710Ecc LIZ = new C372710Ecc();

    public final void LIZ(String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("⛔ [COMPOTTIE] ");
        sb.append(message);
        System.out.println((Object) StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hLL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204600hLL {
    public static final NextLiveData<C0UUZ> LIZ = new NextLiveData<>();
    public static Object LIZIZ;

    public static void LIZ(C0UUY message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[send] ");
        sb.append(message);
        C1181130gjU.LIZ("AiSearchSharedLiveData", StringBuilderCache.release(sb));
        LIZ.setValue(message);
    }
}

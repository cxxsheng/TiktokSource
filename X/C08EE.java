package X;

import com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.08EE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08EE {
    public static final boolean LIZ = LIVE_FEATURE_CONFIG.INSTANCE.getValue().getLogEnable();
    public static final String LIZIZ = "LFM-";

    public static void LIZ(String str, Function0 msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ && str != null) {
            String str2 = LIZIZ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static void LIZIZ(String str, Function0 msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ && str != null) {
            String str2 = LIZIZ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static void LIZJ(String str, Function0 msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            String str2 = LIZIZ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static void LIZLLL(String str, Function0 msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ && str != null) {
            String str2 = LIZIZ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        }
    }
}

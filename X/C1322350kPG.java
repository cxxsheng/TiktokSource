package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322350kPG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append(']');
        sb.append(str);
        ALogger.e("ConvContentPlayer", StringBuilderCache.release(sb), null);
    }

    public static void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append(']');
        sb.append(str);
        ALogger.i("ConvContentPlayer", StringBuilderCache.release(sb));
    }
}

package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1571905ys {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name:DescriptorLoadInorderStrategy, msg:");
        sb.append(msg);
        ALogger.i("ttlive_descriptor_load_new", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name:DescriptorLoadTogetherStrategy, msg:");
        sb.append(msg);
        ALogger.i("ttlive_descriptor_load_new", StringBuilderCache.release(sb));
    }
}

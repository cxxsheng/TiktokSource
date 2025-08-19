package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* renamed from: X.0tce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676610tce {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, Object... message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("] ");
        spreadBuilder.add(StringBuilderCache.release(sb));
        spreadBuilder.addSpread(message);
        BdpLogger.e("lynx-pangle-ad", spreadBuilder.toArray(new Object[spreadBuilder.size()]));
    }

    public static void LIZIZ(String tag, Object... message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("] ");
        spreadBuilder.add(StringBuilderCache.release(sb));
        spreadBuilder.addSpread(message);
        BdpLogger.i("lynx-pangle-ad", spreadBuilder.toArray(new Object[spreadBuilder.size()]));
    }
}

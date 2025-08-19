package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138060fc1 {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        String anywhereChannelPath = GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource");
        Intrinsics.checkNotNullExpressionValue(anywhereChannelPath, "getAnywhereChannelPath(...)");
        sb.append(anywhereChannelPath);
        sb.append("/toast_sound.mp3");
        LIZ = StringBuilderCache.release(sb);
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137070faQ {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        String anywhereChannelPath = GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource");
        Intrinsics.checkNotNullExpressionValue(anywhereChannelPath, "getAnywhereChannelPath(...)");
        sb.append(anywhereChannelPath);
        sb.append("/commerce_widget_android");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        String anywhereChannelPath2 = GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource");
        Intrinsics.checkNotNullExpressionValue(anywhereChannelPath2, "getAnywhereChannelPath(...)");
        sb2.append(anywhereChannelPath2);
        sb2.append("/toast_sound.mp3");
        StringBuilderCache.release(sb2);
    }
}

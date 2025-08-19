package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w4Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770800w4Z {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("moment_camera_frame", 1);

    public static String LIZ() {
        String string = LIZ.getString("preview_frame_path", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read frame bitmap = ");
        sb.append(string);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(string, "also(...)");
        return string;
    }
}

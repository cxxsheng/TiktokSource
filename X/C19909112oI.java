package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMNetworkDowngradeSetting;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19909112oI {
    @JvmStatic
    public static final String LIZ() {
        if (!((C19909212oJ) IMNetworkDowngradeSetting.LIZIZ.getValue()).LIZIZ()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scene_tag=");
        sb2.append("chatroom");
        sb2.append(';');
        sb.append(StringBuilderCache.release(sb2));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

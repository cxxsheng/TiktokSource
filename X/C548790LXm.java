package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeKeva;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548790LXm {
    public static final C548790LXm LIZ = new C548790LXm();

    public static C548800LXn LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = ChatThemeKeva.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("V3_META_CACHE_");
        sb.append(key);
        String key2 = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key2, "key");
        return C552350Leg.LJ(((Keva) ChatThemeKeva.LIZ.getValue()).getString(key2, null));
    }
}

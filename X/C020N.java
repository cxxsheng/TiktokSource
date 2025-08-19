package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020N {
    public static final Keva LIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("nearby_feed_watch", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static String LIZ() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('/');
        sb.append(i2);
        sb.append('/');
        sb.append(i3);
        return StringBuilderCache.release(sb);
    }
}

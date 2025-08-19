package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.keva.PzKevaManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790080wZf {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        return PzKevaManager.LIZ().getString(LIZIZ(domain, "config_hash"), null);
    }

    public static String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}

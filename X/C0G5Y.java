package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5Y, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5Y {
    public static boolean LIZ;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xmoji_privacy_keva-");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        String strRelease = StringBuilderCache.release(sb);
        if (LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("_ai_emoji");
            strRelease = StringBuilderCache.release(sb2);
        }
        Keva repo = Keva.getRepo(strRelease);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}

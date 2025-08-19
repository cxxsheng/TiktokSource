package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642290P1c {
    public static final boolean LIZ(InterfaceC642470P1u service) {
        String str;
        String str2;
        List<String> urls;
        Intrinsics.checkNotNullParameter(service, "service");
        C0P1M c0p1mLIZ = service.LIZ();
        String str3 = null;
        if (c0p1mLIZ != null) {
            str = c0p1mLIZ.LJJIL;
        } else {
            str = null;
        }
        C0P1M c0p1mLIZ2 = service.LIZ();
        if (c0p1mLIZ2 != null) {
            C0P1E c0p1eLJIJJLI = service.LJIJJLI();
            if (c0p1eLJIJJLI != null && (urls = c0p1eLJIJJLI.getUrls()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0);
            } else {
                str2 = null;
            }
            c0p1mLIZ2.LJJIL = str2;
        }
        C0P1M c0p1mLIZ3 = service.LIZ();
        if (c0p1mLIZ3 != null) {
            str3 = c0p1mLIZ3.LJJIL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkLiveStreamUrlChanged preUrl ");
        sb.append(str);
        sb.append(" curUrl ");
        sb.append(str3);
        C0P9S.LIZJ("PlatformUtils", StringBuilderCache.release(sb));
        return !Intrinsics.areEqual(str, str3);
    }
}

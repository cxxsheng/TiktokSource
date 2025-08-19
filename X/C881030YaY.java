package X;

import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.bandage.ISearchBandageReporter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881030YaY implements ISearchBandageReporter {
    public static final C881030YaY LIZ = new C881030YaY();

    @Override // com.ss.android.ugc.aweme.search.bandage.ISearchBandageReporter
    public final void report(String key, Map<String, Object> map, Throwable e) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report, key = ");
        sb.append(key);
        sb.append(", data = ");
        sb.append(map);
        sb.append(", throwable = ");
        sb.append(e);
        C1181120gjT.LIZJ("CustomExceptionReporter", StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("search_bandage_exception_monitor, e: ");
        sb2.append(e);
        Ensure.ensureNotReachHereWithLogType("search_bandage_exception_monitor", e, StringBuilderCache.release(sb2));
    }
}

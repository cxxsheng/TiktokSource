package X;

import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.tools.prefetch.IPrefetchProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143060fk5 {
    public static final Map<String, IPrefetchProcessor> LIZ = new LinkedHashMap();

    public static IPrefetchProcessor LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        IPrefetchProcessor iPrefetchProcessor = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "prefetch_business=lucky_page", false, 2, (Object) null)) {
            iPrefetchProcessor = (IPrefetchProcessor) ((LinkedHashMap) LIZ).get("lucky_page");
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get Processor: ");
        sb.append(iPrefetchProcessor);
        sb.append(" For Url: ");
        sb.append(url);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
        return iPrefetchProcessor;
    }
}

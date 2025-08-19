package X;

import com.bytedance.android.formatimpl.typer.BaseTypeWriter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279111E2o {
    public static void LIZ(C2278741E1d typerConfig, AbstractC2279061E2j strategy) {
        Intrinsics.checkNotNullParameter(typerConfig, "typerConfig");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        String str = typerConfig.LIZ;
        ConcurrentHashMap<String, BaseTypeWriter> concurrentHashMap = BaseTypeWriter.LJIJI;
        BaseTypeWriter c2279131E2q = concurrentHashMap.get(str);
        if (c2279131E2q == null) {
            C2279101E2n c2279101E2n = new C2279101E2n(typerConfig, strategy);
            if (strategy instanceof C2279051E2i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StreamStrategy.FixedDelay: ");
                C2279051E2i c2279051E2i = (C2279051E2i) strategy;
                sb.append(FormatExtensionKtKt.toJSONString(c2279051E2i.LIZ));
                ALogger.i("BaseTypewriter", StringBuilderCache.release(sb));
                c2279131E2q = new C2279141E2r(typerConfig, c2279051E2i.LIZ);
                c2279131E2q.LJIILIIL = c2279101E2n;
            } else if (strategy instanceof C2279091E2m) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("StreamStrategy.SmoothFixedDelay: ");
                C2279091E2m c2279091E2m = (C2279091E2m) strategy;
                sb2.append(FormatExtensionKtKt.toJSONString(c2279091E2m.LIZ));
                ALogger.i("BaseTypewriter", StringBuilderCache.release(sb2));
                c2279131E2q = new C2279141E2r(typerConfig, c2279091E2m.LIZ);
                c2279131E2q.LJIILIIL = c2279101E2n;
            } else if (strategy instanceof C2279071E2k) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("StreamStrategy.DynamicDelay: ");
                C2279071E2k c2279071E2k = (C2279071E2k) strategy;
                sb3.append(FormatExtensionKtKt.toJSONString(c2279071E2k.LIZ));
                ALogger.i("BaseTypewriter", StringBuilderCache.release(sb3));
                c2279131E2q = new C2279131E2q(typerConfig, c2279071E2k.LIZ);
                c2279131E2q.LJIILIIL = c2279101E2n;
            } else if (strategy instanceof C2279081E2l) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("StreamStrategy.SmoothDynamicDelay: ");
                C2279081E2l c2279081E2l = (C2279081E2l) strategy;
                sb4.append(FormatExtensionKtKt.toJSONString(c2279081E2l.LIZ));
                ALogger.i("BaseTypewriter", StringBuilderCache.release(sb4));
                c2279131E2q = new C2279131E2q(typerConfig, c2279081E2l.LIZ);
                c2279131E2q.LJIILIIL = c2279101E2n;
            } else {
                ALogger.i("BaseTypewriter", "invalid strategy");
                return;
            }
        }
        concurrentHashMap.put(str, c2279131E2q);
    }
}

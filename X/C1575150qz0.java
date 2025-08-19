package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1575150qz0 {
    public final C1575200qz5 LIZ;
    public final C1575190qz4 LIZIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0qz5] */
    public C1575150qz0(C1575190qz4 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        final int i = config.LIZ;
        this.LIZ = new LruCache<String, C1575210qz6>(i) { // from class: X.0qz5
            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, C1575210qz6 c1575210qz6, C1575210qz6 c1575210qz62) {
                String str2;
                C1575210qz6 c1575210qz63 = c1575210qz6;
                super.entryRemoved(z, str, c1575210qz63, c1575210qz62);
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lru delete item url : ");
                if (c1575210qz63 != null) {
                    str2 = c1575210qz63.LIZ;
                } else {
                    str2 = null;
                }
                sb.append(str2);
                LokiLogger.LIZ("PreloadCache", StringBuilderCache.release(sb));
            }
        };
    }

    public final boolean LIZIZ(C1575210qz6 c1575210qz6) {
        if (this.LIZIZ.LIZIZ) {
            put(c1575210qz6.LIZ, c1575210qz6);
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("always cache latest, putCache => ");
            sb.append(c1575210qz6.LIZ);
            LokiLogger.LIZ("PreloadCache", StringBuilderCache.release(sb));
            return true;
        }
        if (size() < maxSize()) {
            put(c1575210qz6.LIZ, c1575210qz6);
            Lazy lazy2 = LokiLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("putCache => ");
            sb2.append(c1575210qz6.LIZ);
            LokiLogger.LIZ("PreloadCache", StringBuilderCache.release(sb2));
            return true;
        }
        if (size() == maxSize()) {
            LokiLogger.LIZ("PreloadCache", "reach max cache size");
            return false;
        }
        LokiLogger.LIZ("PreloadCache", "the cache size has errors");
        return false;
    }

    public static boolean LIZ(C1575210qz6 c1575210qz6) {
        Object objCreateFailure;
        int length;
        long jMax;
        long jMaxMemory;
        long j;
        try {
            long length2 = new File(c1575210qz6.LIZJ).length();
            byte[] bArr = c1575210qz6.LIZIZ;
            if (bArr != null) {
                length = bArr.length;
            } else {
                length = 0;
            }
            long j2 = length;
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file size is ");
            sb.append(length2);
            LokiLogger.LIZ("PreloadCache", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lynx byte array is ");
            sb2.append(j2);
            LokiLogger.LIZ("PreloadCache", StringBuilderCache.release(sb2));
            jMax = Math.max(length2, j2);
            long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
            jMaxMemory = Runtime.getRuntime().maxMemory();
            j = jMaxMemory - jFreeMemory;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_base.pre1.PreloadCache", "hasEnoughMemory", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (j + jMax < jMaxMemory * 0.1d) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("leftMemory ");
            sb3.append(j);
            sb3.append(", maxMemory ");
            sb3.append(jMaxMemory);
            sb3.append(", allocSize ");
            sb3.append(jMax);
            LokiLogger.LIZ("PreloadCache", StringBuilderCache.release(sb3));
            return true;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Lazy lazy2 = LokiLogger.LIZ;
            LokiLogger.LIZIZ("PreloadCache", "hasEnoughMemory occurs error: " + thM1869exceptionOrNullimpl.getMessage(), null);
        }
        LokiLogger.LIZ("PreloadCache", "has not enough memory");
        return false;
    }
}

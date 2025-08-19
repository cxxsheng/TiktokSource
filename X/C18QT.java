package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAwemeCacheLockOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18QT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18QT {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final ConcurrentHashMap<String, Aweme> LJ;
    public final String LJFF;

    public C18QT(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        this.LIZ = dirPath;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dirPath);
        sb.append("awemeJson/");
        this.LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(dirPath);
        sb2.append("splashJson/");
        this.LIZJ = StringBuilderCache.release(sb2);
        this.LIZLLL = "awemes.json";
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = "aweme_cache_";
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x02e7, code lost:
    
        if (r1 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0325, code lost:
    
        if (r1 == null) goto L113;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0331 A[PHI: r1
      0x0331: PHI (r1v29 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r1v14 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r1v30 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r1v41 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:104:0x02e7, B:114:0x032f, B:112:0x0325] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.Aweme LIZIZ(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18QT.LIZIZ(java.lang.String):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    public final Aweme LIZ(String splashId, boolean z) {
        Intrinsics.checkNotNullParameter(splashId, "splashId");
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAweme: ");
        sb.append(splashId);
        splashAdLogger.i("SplashAwemeCache", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Aweme awemeLIZIZ = this.LJ.get(splashId);
        if (awemeLIZIZ == null) {
            if (((Boolean) SplashAwemeCacheLockOpt.LIZ.getValue()).booleanValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJFF);
                sb2.append(splashId);
                synchronized (StringBuilderCache.release(sb2)) {
                    awemeLIZIZ = LIZIZ(splashId);
                }
            } else {
                synchronized (this) {
                    awemeLIZIZ = LIZIZ(splashId);
                }
            }
            if (z) {
                C18NF.LIZLLL(splashId, new C21288218Cn("from_cache", 0));
            }
        } else {
            splashAdLogger.i("SplashAwemeCache", "get aweme from cache");
            if (z) {
                C18NF.LIZLLL(splashId, new C21288218Cn("from_cache", 1));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("get aweme time cost: ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        splashAdLogger.i("SplashAwemeCache", StringBuilderCache.release(sb3));
        return awemeLIZIZ;
    }
}

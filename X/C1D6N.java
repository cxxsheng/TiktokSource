package X;

import com.bytedance.ies.beat.IBeatInitConfigProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.frequency.BeatInitConfigProviderImpl;

/* renamed from: X.1D6N, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D6N {
    public static C1D6Q LIZ;
    public static boolean LIZIZ;
    public static final C1D6N LIZJ = new C1D6N();

    public final C1D6Q LIZ() {
        IBeatInitConfigProvider iBeatInitConfigProviderLIZIZ;
        C1D6Q c1d6qLIZ;
        if (LIZ == null && !LIZIZ) {
            synchronized (this) {
                if (!LIZIZ) {
                    boolean z = false;
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBeatInitConfigProvider.class, false);
                    if (serviceFromMap != null) {
                        iBeatInitConfigProviderLIZIZ = (IBeatInitConfigProvider) serviceFromMap;
                    } else {
                        iBeatInitConfigProviderLIZIZ = BeatInitConfigProviderImpl.LIZIZ();
                    }
                    if (iBeatInitConfigProviderLIZIZ == null) {
                        c1d6qLIZ = null;
                    } else {
                        c1d6qLIZ = iBeatInitConfigProviderLIZIZ.LIZ();
                    }
                    LIZ = c1d6qLIZ;
                    LIZIZ = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("spi init result, ");
                    if (LIZ != null) {
                        z = true;
                    }
                    sb.append(z);
                    C1D6J.LIZ(StringBuilderCache.release(sb));
                }
            }
        }
        return LIZ;
    }
}

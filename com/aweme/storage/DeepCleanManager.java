package com.aweme.storage;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class DeepCleanManager {
    public static final Keva LIZ = Keva.getRepo("aweme_disk_deep_clean");
    public static long LIZIZ = -1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(0));
    public static long LIZLLL = -2;
    public static boolean LJ;

    public static boolean LIZ() {
        boolean z = false;
        if (!DiskCacheService.LJII().LJFF()) {
            return false;
        }
        long j = LIZIZ;
        if (j > 0) {
            if (LIZLLL == j) {
                return LJ;
            }
            LIZLLL = j;
        } else {
            long j2 = LIZLLL;
            Lazy lazy = LIZJ;
            if (j2 == ((Number) lazy.getValue()).longValue()) {
                return LJ;
            }
            LIZLLL = ((Number) lazy.getValue()).longValue();
        }
        if (System.currentTimeMillis() - LIZLLL < 1209600000) {
            z = true;
        }
        LJ = z;
        return z;
    }
}

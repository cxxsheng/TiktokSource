package com.bytedance.android.live.schema.poll;

import X.C1631590sS2;
import X.C1F5K;
import X.C937270aOA;
import Y.AConsumerS137S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;

/* loaded from: classes47.dex */
public final class RedirectPollHelper {
    public static boolean LIZ;
    public static long LIZIZ = 180;
    public static Disposable LIZJ;
    public static C1F5K LIZLLL;

    public static long LIZIZ() {
        C1F5K c1f5k = LIZLLL;
        if (c1f5k != null) {
            return c1f5k.LIZLLL();
        }
        return 180L;
    }

    public static String LIZ() {
        C1F5K c1f5k = LIZLLL;
        if (c1f5k != null && c1f5k.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("poll:true, internal:");
            sb.append(LIZIZ());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("poll:false, internal:");
        sb2.append(LIZIZ());
        return StringBuilderCache.release(sb2);
    }

    public static void LIZJ() {
        boolean zLIZ;
        boolean zLIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check poll config switch:");
        C1F5K c1f5k = LIZLLL;
        boolean zLIZ3 = false;
        if (c1f5k != null) {
            zLIZ = c1f5k.LIZ();
        } else {
            zLIZ = false;
        }
        sb.append(zLIZ);
        sb.append(", internal ");
        sb.append(LIZIZ());
        C937270aOA.LIZLLL("RedirectPollHelper", StringBuilderCache.release(sb));
        boolean z = LIZ;
        C1F5K c1f5k2 = LIZLLL;
        if (c1f5k2 != null) {
            zLIZ2 = c1f5k2.LIZ();
        } else {
            zLIZ2 = false;
        }
        if (z != zLIZ2 || LIZIZ != LIZIZ()) {
            C1F5K c1f5k3 = LIZLLL;
            if (c1f5k3 != null) {
                zLIZ3 = c1f5k3.LIZ();
            }
            LIZ = zLIZ3;
            LIZIZ = LIZIZ();
            if (LIZ) {
                Disposable disposable = LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                LIZJ = C1631590sS2.LIZIZ(10L, LIZIZ, TimeUnit.SECONDS).subscribe(new AConsumerS137S0100000_50((Function1) AFLambdaS410S0000000_50.get$arr$(15), 6));
                return;
            }
            Disposable disposable2 = LIZJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            LIZJ = null;
        }
    }
}

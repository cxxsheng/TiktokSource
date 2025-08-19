package X;

import android.content.Context;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequest;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.AFLambdaS444S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563960qgx {
    public final C02ND<String, PrefetchResult> LIZ;

    public final synchronized void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    public C1563960qgx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new C02ND<>(AFLambdaS444S0000000_31.get$arr$(1), AFLambdaS425S0000000_12.get$arr$(1));
    }

    public final synchronized void LIZ(PrefetchRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ.LIZJ(request.LJIIJJI);
    }

    public final synchronized PrefetchResult LIZIZ(PrefetchRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        PrefetchResult prefetchResultLIZ = this.LIZ.LIZ(request.LJIIJJI);
        if (prefetchResultLIZ == null) {
            return null;
        }
        if (prefetchResultLIZ.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("内存缓存过期: ");
            sb.append(request.LJIIJJI);
            C1530300pof.LIZJ(StringBuilderCache.release(sb));
            LIZLLL();
            return null;
        }
        return prefetchResultLIZ;
    }

    public final synchronized void LIZJ(PrefetchRequest request, PrefetchResult result) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LIZIZ(request.LJIIJJI, result);
    }
}

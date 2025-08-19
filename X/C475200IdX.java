package X;

import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.PageShieldConfigAB;
import com.bytedance.bdp.app.miniapp.business.security.Policy;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475200IdX {
    public static final SimpleLruCache<String, Policy> LIZ = new SimpleLruCache<>(10, false);

    public static Policy LIZ(String policyId) {
        Intrinsics.checkNotNullParameter(policyId, "policyId");
        SimpleLruCache<String, Policy> simpleLruCache = LIZ;
        Policy policy = simpleLruCache.get(policyId);
        if (policy != null) {
            if (SystemClock.elapsedRealtime() - policy.LIZJ > ((Number) PageShieldConfigAB.LIZJ.getValue()).longValue()) {
                simpleLruCache.LIZ(policyId);
                return null;
            }
            return policy;
        }
        return policy;
    }

    public static Policy LIZIZ(String mpId, String pageUrl) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (mpId.length() != 0 && pageUrl.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(mpId);
            sb.append(pageUrl);
            return LIZ(StringBuilderCache.release(sb));
        }
        return null;
    }
}

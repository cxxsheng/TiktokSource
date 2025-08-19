package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZL7, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZL7 implements InterfaceC926210a6K, C07VH {
    @Override // X.InterfaceC926210a6K
    public final void bU(Map<String, Object> m2) {
        Intrinsics.checkNotNullParameter(m2, "m");
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC926210a6K
    public final void nO0() {
        C0ZL6 c0zl6 = C0ZL5.LIZ;
        C0ZL5.LIZ = C0ZL8.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh ");
        sb.append(C0ZL5.LIZ);
        ALogger.i("RevenueJankOptUtils", StringBuilderCache.release(sb));
    }
}

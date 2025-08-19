package X;

import com.bytedance.frameworks.baselib.netx.NetX;
import com.bytedance.retrofit2.SsResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jXY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289050jXY {
    public static final void LIZ(SsResponse<?> mark, String key, Object value) {
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        NetX.INSTANCE.getNetXConfig().LIZLLL(mark, key, value);
    }
}

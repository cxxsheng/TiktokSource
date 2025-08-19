package X;

import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0x6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810510x6c {
    public static BdpHostMethodResult LIZ(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native exception");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(", ");
        sb2.append(th.getMessage());
        sb.append(StringBuilderCache.release(sb2));
        return BdpHostMethodResult.Builder.createFail(StringBuilderCache.release(sb)).build();
    }
}

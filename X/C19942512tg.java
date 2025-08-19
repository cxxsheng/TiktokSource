package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19942512tg extends C0ISC {
    public final String LIZIZ;
    public long LIZJ;

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEcomCartProduct(productId=");
        sb.append(this.LIZIZ);
        sb.append(", featureMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19942512tg(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.LIZIZ = productId;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19942612th extends C0ISC {
    public final String LIZIZ;

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEcomPopup(productId=");
        sb.append(this.LIZIZ);
        sb.append(", featureMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19942612th(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.LIZIZ = productId;
    }
}

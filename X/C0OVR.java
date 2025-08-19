package X;

import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OVR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OVR {
    public final ECPromotionInterationData LIZ;
    public int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[data=");
        sb.append(this.LIZ);
        sb.append(", rotationCount=");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C0OVR(ECPromotionInterationData interactionData) {
        Intrinsics.checkNotNullParameter(interactionData, "interactionData");
        this.LIZ = interactionData;
        this.LIZIZ = 0;
    }
}

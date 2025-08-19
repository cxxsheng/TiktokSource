package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.algorithm.VEScanResult;

/* renamed from: X.0RLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698600RLr extends VEScanResult {
    public float LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBachQRCodeDetectResult{zoomFactor=");
        sb.append(this.LIZ);
        sb.append(", isQRCode=");
        sb.append(false);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

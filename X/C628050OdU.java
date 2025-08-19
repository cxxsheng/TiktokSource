package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0OdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628050OdU {
    public Boolean LIZ;
    public Float LIZIZ;
    public Float LIZJ;
    public Float LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VPassParams(originEnableSITI=");
        sb.append(this.LIZ);
        sb.append(", ge1080pRatio=");
        sb.append(this.LIZIZ);
        sb.append(", lt1080pRatio=");
        sb.append(this.LIZJ);
        sb.append(", bFrameBitrateRatio=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Rak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702790Rak {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEEffectFrameCostStatistics{processTextureTime=");
        sb.append(this.LIZ);
        sb.append(", pureRenderTime=");
        sb.append(this.LIZIZ);
        sb.append(", waitAlgorithmTime=");
        sb.append(this.LIZJ);
        sb.append(", pureAlgorithmTime=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

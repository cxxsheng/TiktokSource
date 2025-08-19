package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmParam;

/* renamed from: X.0eYC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097250eYC extends VEAlgorithmParam {
    public String LIZ;
    public C1097210eY8 LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicLightWaveAlgorithmParam = sourcePath: ");
        sb.append(this.LIZ);
        sb.append(",videoMetaDataInfo:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;

/* renamed from: X.0Gy3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436960Gy3 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float[] LJ;
    public final float[] LJFF;
    public final float[] LJI;
    public final int LJII;

    public C436960Gy3() {
        this(false, -1, -1, -1, null, null, null, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable: ");
        sb.append(this.LIZ);
        sb.append("; targetBrightness: ");
        sb.append(this.LIZIZ);
        sb.append("; targetContrast: ");
        sb.append(this.LIZJ);
        sb.append("; targetSaturation: ");
        sb.append(this.LIZLLL);
        sb.append("; thresholdBrightness: ");
        sb.append(Arrays.toString(this.LJ));
        sb.append("; thresholdContrast: ");
        sb.append(Arrays.toString(this.LJFF));
        sb.append("; thresholdSaturation: ");
        sb.append(Arrays.toString(this.LJI));
        sb.append(';');
        return StringBuilderCache.release(sb);
    }

    public C436960Gy3(boolean z, int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = fArr;
        this.LJFF = fArr2;
        this.LJI = fArr3;
        this.LJII = i4;
    }
}

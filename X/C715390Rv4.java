package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rv4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715390Rv4 {
    public final String[] LIZ;
    public final int[] LIZIZ;
    public final int[] LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C715390Rv4)) {
            return false;
        }
        C715390Rv4 c715390Rv4 = (C715390Rv4) obj;
        return Intrinsics.areEqual(this.LIZ, c715390Rv4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c715390Rv4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c715390Rv4.LIZJ) && Float.compare(this.LIZLLL, c715390Rv4.LIZLLL) == 0 && Float.compare(this.LJ, c715390Rv4.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c715390Rv4.LJFF) && Intrinsics.areEqual(this.LJI, c715390Rv4.LJI);
    }

    public final int hashCode() {
        return (((((((((((Arrays.hashCode(this.LIZ) * 31) + Arrays.hashCode(this.LIZIZ)) * 31) + Arrays.hashCode(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvProcessTuningParams(inputAudio=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", trimIns=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", trimOut=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", lag=");
        sb.append(this.LIZLLL);
        sb.append(", shift=");
        sb.append(this.LJ);
        sb.append(", midiPath=");
        sb.append(this.LJFF);
        sb.append(", outputAudio=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C715390Rv4(String[] inputAudio, int[] trimIns, int[] trimOut, float f, String midiPath, String outputAudio) {
        Intrinsics.checkNotNullParameter(inputAudio, "inputAudio");
        Intrinsics.checkNotNullParameter(trimIns, "trimIns");
        Intrinsics.checkNotNullParameter(trimOut, "trimOut");
        Intrinsics.checkNotNullParameter(midiPath, "midiPath");
        Intrinsics.checkNotNullParameter(outputAudio, "outputAudio");
        this.LIZ = inputAudio;
        this.LIZIZ = trimIns;
        this.LIZJ = trimOut;
        this.LIZLLL = 30.0f;
        this.LJ = f;
        this.LJFF = midiPath;
        this.LJI = outputAudio;
    }
}

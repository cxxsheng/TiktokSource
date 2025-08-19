package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Upe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788470Upe {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public final String[] LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C788470Upe)) {
            return false;
        }
        C788470Upe c788470Upe = (C788470Upe) obj;
        return Intrinsics.areEqual(this.LIZ, c788470Upe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c788470Upe.LIZIZ) && this.LIZJ == c788470Upe.LIZJ && this.LIZLLL == c788470Upe.LIZLLL && Intrinsics.areEqual(this.LJ, c788470Upe.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + Arrays.hashCode(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoEndWatermarkData(endWatermarkFrame=");
        sb.append(this.LIZ);
        sb.append(", endAudioPath=");
        sb.append(this.LIZIZ);
        sb.append(", watermarkDuration=");
        sb.append(this.LIZJ);
        sb.append(", inputMediaDuration=");
        sb.append(this.LIZLLL);
        sb.append(", transitions=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C788470Upe(String endWatermarkFrame, String str, String[] transitions) {
        Intrinsics.checkNotNullParameter(endWatermarkFrame, "endWatermarkFrame");
        Intrinsics.checkNotNullParameter(transitions, "transitions");
        this.LIZ = endWatermarkFrame;
        this.LIZIZ = str;
        this.LIZJ = 3000;
        this.LIZLLL = 0;
        this.LJ = transitions;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371740lgv extends AbstractC1371810lh2 {
    public final String LIZ;
    public final Effect LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1371740lgv() {
        String str = null;
        this(str, str, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1371740lgv)) {
            return false;
        }
        C1371740lgv c1371740lgv = (C1371740lgv) obj;
        return Intrinsics.areEqual(this.LIZ, c1371740lgv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1371740lgv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1371740lgv.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Effect effect = this.LIZIZ;
        return ((iHashCode + (effect != null ? effect.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseAudio(musicTitle=");
        sb.append(this.LIZ);
        sb.append(", effect=");
        sb.append(this.LIZIZ);
        sb.append(", recognitionStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1371740lgv(String str, String str2, int i) {
        this((Effect) null, (i & 1) != 0 ? null : str, (i & 4) != 0 ? "pending" : str2);
    }

    public C1371740lgv(Effect effect, String str, String recognitionStatus) {
        Intrinsics.checkNotNullParameter(recognitionStatus, "recognitionStatus");
        this.LIZ = str;
        this.LIZIZ = effect;
        this.LIZJ = recognitionStatus;
    }
}

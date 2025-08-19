package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rt1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714120Rt1 {
    public final int LIZ;
    public final Integer LIZIZ;
    public final NLEModel LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714120Rt1)) {
            return false;
        }
        C714120Rt1 c714120Rt1 = (C714120Rt1) obj;
        return this.LIZ == c714120Rt1.LIZ && Intrinsics.areEqual(this.LIZIZ, c714120Rt1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c714120Rt1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c714120Rt1.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        return ((((i + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReshootStoreData(retakeIndex=");
        sb.append(this.LIZ);
        sb.append(", oriAudioIndex=");
        sb.append(this.LIZIZ);
        sb.append(", nleModel=");
        sb.append(this.LIZJ);
        sb.append(", retakeCommitId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C714120Rt1(int i, Integer num, NLEModel nleModel, String retakeCommitId) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(retakeCommitId, "retakeCommitId");
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = nleModel;
        this.LIZLLL = retakeCommitId;
    }
}

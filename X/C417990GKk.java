package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417990GKk {
    public final AICreationEditModel LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417990GKk)) {
            return false;
        }
        C417990GKk c417990GKk = (C417990GKk) obj;
        return Intrinsics.areEqual(this.LIZ, c417990GKk.LIZ) && this.LIZIZ == c417990GKk.LIZIZ && this.LIZJ == c417990GKk.LIZJ;
    }

    public final int hashCode() {
        AICreationEditModel aICreationEditModel = this.LIZ;
        return ((((aICreationEditModel == null ? 0 : aICreationEditModel.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCDiffCheckData(aiCreationEditModel=");
        sb.append(this.LIZ);
        sb.append(", isAICreationProp=");
        sb.append(this.LIZIZ);
        sb.append(", isAICreationForSave=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417990GKk() {
        this(null, false, false);
    }

    public C417990GKk(AICreationEditModel aICreationEditModel, boolean z, boolean z2) {
        this.LIZ = aICreationEditModel;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}

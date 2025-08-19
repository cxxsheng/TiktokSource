package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19E9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19E9 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final Integer LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgType: ");
        sb.append(this.LIZ);
        sb.append(", missionId: ");
        sb.append(this.LIZIZ);
        sb.append(", requirementId: ");
        sb.append(this.LIZJ);
        sb.append(", bizId: ");
        sb.append(this.LIZLLL);
        sb.append(", duration:");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C19E9(Integer num, String missionId, String str, int i, long j, String businessId) {
        Intrinsics.checkNotNullParameter(missionId, "missionId");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = i;
        this.LIZIZ = missionId;
        this.LIZJ = str;
        this.LIZLLL = businessId;
        this.LJ = j;
        this.LJFF = num;
    }
}

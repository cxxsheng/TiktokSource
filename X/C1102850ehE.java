package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102850ehE {
    public final String LIZ;
    public String LIZIZ;
    public final C1105240el5 LIZJ;

    public C1102850ehE() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102850ehE)) {
            return false;
        }
        C1102850ehE c1102850ehE = (C1102850ehE) obj;
        return Intrinsics.areEqual(this.LIZ, c1102850ehE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1102850ehE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1102850ehE.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1105240el5 c1105240el5 = this.LIZJ;
        return iHashCode2 + (c1105240el5 != null ? c1105240el5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTaskRequestBean(scene=");
        sb.append(this.LIZ);
        sb.append(", lastShowTimeStamp=");
        sb.append(this.LIZIZ);
        sb.append(", coinFollowTaskData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1102850ehE(String str, int i) {
        this((i & 1) != 0 ? "" : str, null, null);
    }

    public C1102850ehE(String str, String str2, C1105240el5 c1105240el5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1105240el5;
    }
}

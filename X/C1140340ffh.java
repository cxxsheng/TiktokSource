package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ffh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140340ffh {
    public final C1140330ffg LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ = true;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140340ffh)) {
            return false;
        }
        C1140340ffh c1140340ffh = (C1140340ffh) obj;
        return Intrinsics.areEqual(this.LIZ, c1140340ffh.LIZ) && this.LIZIZ == c1140340ffh.LIZIZ && this.LIZJ == c1140340ffh.LIZJ && this.LIZLLL == c1140340ffh.LIZLLL;
    }

    public final int hashCode() {
        C1140330ffg c1140330ffg = this.LIZ;
        return ((((((c1140330ffg == null ? 0 : c1140330ffg.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendVideoShareTaskInfoModel(visitData=");
        sb.append(this.LIZ);
        sb.append(", canShowGuideBanner=");
        sb.append(this.LIZIZ);
        sb.append(", canShowToast=");
        sb.append(this.LIZJ);
        sb.append(", canAutoOpenSharePanel=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1140340ffh(C1140330ffg c1140330ffg, boolean z, boolean z2) {
        this.LIZ = c1140330ffg;
        this.LIZIZ = z;
        this.LIZLLL = z2;
    }
}

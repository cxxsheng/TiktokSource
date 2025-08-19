package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a0Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922640a0Z {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;
    public final String LJFF;
    public final C384850EwC LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C922640a0Z)) {
            return false;
        }
        C922640a0Z c922640a0Z = (C922640a0Z) obj;
        return Intrinsics.areEqual(this.LIZ, c922640a0Z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c922640a0Z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c922640a0Z.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c922640a0Z.LIZLLL) && Intrinsics.areEqual(this.LJ, c922640a0Z.LJ) && Intrinsics.areEqual(this.LJFF, c922640a0Z.LJFF) && Intrinsics.areEqual(this.LJI, c922640a0Z.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        List<String> list = this.LJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C384850EwC c384850EwC = this.LJI;
        return iHashCode3 + (c384850EwC != null ? c384850EwC.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomEnterParams(enterFromMerge=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", roomId=");
        sb.append(this.LIZJ);
        sb.append(", anchorId=");
        sb.append(this.LIZLLL);
        sb.append(", roomIds=");
        sb.append(this.LJ);
        sb.append(", requestId=");
        sb.append(this.LJFF);
        sb.append(", preStreamData=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C922640a0Z(String enterFromMerge, String enterMethod, String roomId, String anchorId, List<String> list, String str, C384850EwC c384850EwC) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LIZ = enterFromMerge;
        this.LIZIZ = enterMethod;
        this.LIZJ = roomId;
        this.LIZLLL = anchorId;
        this.LJ = list;
        this.LJFF = str;
        this.LJI = c384850EwC;
    }
}

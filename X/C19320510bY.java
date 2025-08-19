package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10bY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19320510bY {
    public static final /* synthetic */ int LJ = 0;
    public final Object LIZ;
    public final String LIZIZ;
    public Integer LIZJ;
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19320510bY)) {
            return false;
        }
        C19320510bY c19320510bY = (C19320510bY) obj;
        return Intrinsics.areEqual(this.LIZ, c19320510bY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19320510bY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19320510bY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19320510bY.LIZLLL);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevertAssistInfo(target=");
        sb.append(this.LIZ);
        sb.append(", targetId=");
        sb.append(this.LIZIZ);
        sb.append(", targetPosition=");
        sb.append(this.LIZJ);
        sb.append(", idsSnapshot=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19320510bY(Integer num, Object obj, String str, List list) {
        this.LIZ = obj;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = list;
    }
}

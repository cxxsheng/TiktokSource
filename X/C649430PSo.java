package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649430PSo {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final HashMap<String, IImageModel> LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C649430PSo)) {
            return false;
        }
        C649430PSo c649430PSo = (C649430PSo) obj;
        return this.LIZ == c649430PSo.LIZ && this.LIZIZ == c649430PSo.LIZIZ && this.LIZJ == c649430PSo.LIZJ && Intrinsics.areEqual(this.LIZLLL, c649430PSo.LIZLLL) && this.LJ == c649430PSo.LJ;
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        HashMap<String, IImageModel> map = this.LIZLLL;
        return ((i + (map == null ? 0 : map.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraMusicData(isAdmin=");
        sb.append(this.LIZ);
        sb.append(", isInChorus=");
        sb.append(this.LIZIZ);
        sb.append(", multiChorusJoined=");
        sb.append(this.LIZJ);
        sb.append(", multiChorusInfo=");
        sb.append(this.LIZLLL);
        sb.append(", firstSongHasNoCopyright=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(C649430PSo newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (this.LJ != newData.LJ) {
            return false;
        }
        if (((Boolean) C668970Q5s.LLIIIZ.getValue(null, C668970Q5s.LIZ[112])).booleanValue()) {
            if (this.LIZ != newData.LIZ || this.LIZIZ != newData.LIZIZ || this.LIZJ != newData.LIZJ || !KtvUtilsKt.LJIJI(this.LIZLLL, newData.LIZLLL)) {
                return false;
            }
            return true;
        }
        if (this.LIZ != newData.LIZ || this.LIZIZ != newData.LIZIZ) {
            return false;
        }
        return true;
    }

    public C649430PSo(boolean z, boolean z2, boolean z3, HashMap<String, IImageModel> map, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = map;
        this.LJ = z4;
    }
}

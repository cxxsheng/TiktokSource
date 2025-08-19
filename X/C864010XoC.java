package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864010XoC {
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final C864030XoE LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C864010XoC)) {
            return false;
        }
        C864010XoC c864010XoC = (C864010XoC) obj;
        return Intrinsics.areEqual(this.LIZ, c864010XoC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c864010XoC.LIZIZ) && this.LIZJ == c864010XoC.LIZJ && Intrinsics.areEqual(this.LIZLLL, c864010XoC.LIZLLL);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C864030XoE c864030XoE = this.LIZLLL;
        return iHashCode2 + (c864030XoE != null ? c864030XoE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarData(avatarUrl=");
        sb.append(this.LIZ);
        sb.append(", contentDescription=");
        sb.append(this.LIZIZ);
        sb.append(", isLive=");
        sb.append(this.LIZJ);
        sb.append(", liveRoomData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C864010XoC() {
        this(null, null, false, null);
    }

    public C864010XoC(UrlModel urlModel, String str, boolean z, C864030XoE c864030XoE) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = c864030XoE;
    }
}

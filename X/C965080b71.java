package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b71, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965080b71 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Map<String, String> LJ;

    public C965080b71() {
        this(31, null, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965080b71)) {
            return false;
        }
        C965080b71 c965080b71 = (C965080b71) obj;
        return this.LIZ == c965080b71.LIZ && Intrinsics.areEqual(this.LIZIZ, c965080b71.LIZIZ) && this.LIZJ == c965080b71.LIZJ && this.LIZLLL == c965080b71.LIZLLL && Intrinsics.areEqual(this.LJ, c965080b71.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, String> map = this.LJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LightEmojiParams(randomChooseSubEmoji=");
        sb.append(this.LIZ);
        sb.append(", chooseSubEmojiName=");
        sb.append(this.LIZIZ);
        sb.append(", needMobClick=");
        sb.append(this.LIZJ);
        sb.append(", needReplyEmoji=");
        sb.append(this.LIZLLL);
        sb.append(", sendMsgExt=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965080b71(int i, Map map, boolean z, boolean z2) {
        boolean z3;
        z = (i & 1) != 0 ? false : z;
        if ((i & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z2 = (i & 8) != 0 ? false : z2;
        map = (i & 16) != 0 ? null : map;
        this.LIZ = z;
        this.LIZIZ = null;
        this.LIZJ = z3;
        this.LIZLLL = z2;
        this.LJ = map;
    }
}

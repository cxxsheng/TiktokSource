package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733090v5k {
    public final Message LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1733090v5k)) {
            return false;
        }
        C1733090v5k c1733090v5k = (C1733090v5k) obj;
        return Intrinsics.areEqual(this.LIZ, c1733090v5k.LIZ) && this.LIZIZ == c1733090v5k.LIZIZ && this.LIZJ == c1733090v5k.LIZJ && this.LIZLLL == c1733090v5k.LIZLLL && Intrinsics.areEqual(this.LJ, c1733090v5k.LJ) && Intrinsics.areEqual(this.LJFF, c1733090v5k.LJFF) && this.LJI == c1733090v5k.LJI && this.LJII == c1733090v5k.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatRoomQueryRecEmojiRequest(msg=");
        sb.append(this.LIZ);
        sb.append(", disableSelfMsg=");
        sb.append(this.LIZIZ);
        sb.append(", useBigEmoji=");
        sb.append(this.LIZJ);
        sb.append(", ignoreCache=");
        sb.append(this.LIZLLL);
        sb.append(", source=");
        sb.append(this.LJ);
        sb.append(", conversationId=");
        sb.append(this.LJFF);
        sb.append(", checkExtUseDefault=");
        sb.append(this.LJI);
        sb.append(", enableSmallEmojiReplyCache=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1733090v5k(Message msg, boolean z, String source, String str, boolean z2, boolean z3, int i) {
        boolean z4;
        if ((i & 2) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        z = (i & 4) != 0 ? false : z;
        str = (i & 32) != 0 ? null : str;
        z2 = (i & 64) != 0 ? false : z2;
        z3 = (i & 128) != 0 ? true : z3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = msg;
        this.LIZIZ = z4;
        this.LIZJ = z;
        this.LIZLLL = false;
        this.LJ = source;
        this.LJFF = str;
        this.LJI = z2;
        this.LJII = z3;
    }
}

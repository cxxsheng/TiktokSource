package X;

import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310430BzS {
    public final String LIZ;
    public final Integer LIZIZ;
    public final LinkApplyType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C310430BzS)) {
            return false;
        }
        C310430BzS c310430BzS = (C310430BzS) obj;
        return Intrinsics.areEqual(this.LIZ, c310430BzS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c310430BzS.LIZIZ) && this.LIZJ == c310430BzS.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        LinkApplyType linkApplyType = this.LIZJ;
        return iHashCode2 + (linkApplyType != null ? linkApplyType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreApplyData(fromSource=");
        sb.append(this.LIZ);
        sb.append(", applySource=");
        sb.append(this.LIZIZ);
        sb.append(", applyType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C310430BzS() {
        this(null, null, null);
    }

    public C310430BzS(String str, Integer num, LinkApplyType linkApplyType) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = linkApplyType;
    }
}

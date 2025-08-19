package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407300FrJ {
    public final String LIZ;
    public final List<C1858430yLu> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407300FrJ)) {
            return false;
        }
        C407300FrJ c407300FrJ = (C407300FrJ) obj;
        return Intrinsics.areEqual(this.LIZ, c407300FrJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407300FrJ.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C1858430yLu> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpsetData(conversationId=");
        sb.append(this.LIZ);
        sb.append(", upsertSettingBizExt=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407300FrJ(String conversationId, List<C1858430yLu> list) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = list;
    }
}

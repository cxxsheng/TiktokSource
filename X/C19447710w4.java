package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10w4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19447710w4 {
    public final int LIZ;
    public final FriendRecommendLabelUserStruct LIZIZ;
    public final String LIZJ;

    public C19447710w4() {
        this(0, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19447710w4)) {
            return false;
        }
        C19447710w4 c19447710w4 = (C19447710w4) obj;
        return this.LIZ == c19447710w4.LIZ && Intrinsics.areEqual(this.LIZIZ, c19447710w4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19447710w4.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = this.LIZIZ;
        int iHashCode = (i + (friendRecommendLabelUserStruct == null ? 0 : friendRecommendLabelUserStruct.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdapterItem(type=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", textContent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19447710w4(int i, FriendRecommendLabelUserStruct friendRecommendLabelUserStruct, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        friendRecommendLabelUserStruct = (i2 & 2) != 0 ? null : friendRecommendLabelUserStruct;
        this.LIZ = i;
        this.LIZIZ = friendRecommendLabelUserStruct;
        this.LIZJ = null;
    }
}

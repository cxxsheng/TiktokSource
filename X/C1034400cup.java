package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034400cup {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1034400cup)) {
            return false;
        }
        C1034400cup c1034400cup = (C1034400cup) obj;
        return Intrinsics.areEqual(this.LIZ, c1034400cup.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1034400cup.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1034400cup.LIZJ) && this.LIZLLL == c1034400cup.LIZLLL && Intrinsics.areEqual(this.LJ, c1034400cup.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Long l = this.LJ;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansGroupSelectableItem(conversationId=");
        sb.append(this.LIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZIZ);
        sb.append(", nickName=");
        sb.append(this.LIZJ);
        sb.append(", isSelect=");
        sb.append(this.LIZLLL);
        sb.append(", lastSelectedTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1034400cup(String conversationId, String avatarUrl, String nickName) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.LIZ = conversationId;
        this.LIZIZ = avatarUrl;
        this.LIZJ = nickName;
        this.LIZLLL = false;
        this.LJ = null;
    }
}

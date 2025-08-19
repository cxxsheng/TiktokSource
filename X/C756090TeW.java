package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.model.BottomListItemSelectSubType;
import com.ss.android.ugc.aweme.familiar.model.BottomListItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756090TeW {
    public final String LIZ;
    public final Integer LIZIZ;
    public final int LIZJ;
    public final BottomListItemType LIZLLL;
    public final BottomListItemSelectSubType LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C756090TeW)) {
            return false;
        }
        C756090TeW c756090TeW = (C756090TeW) obj;
        return Intrinsics.areEqual(this.LIZ, c756090TeW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c756090TeW.LIZIZ) && this.LIZJ == c756090TeW.LIZJ && this.LIZLLL == c756090TeW.LIZLLL && this.LJ == c756090TeW.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        BottomListItemSelectSubType bottomListItemSelectSubType = this.LJ;
        return iHashCode2 + (bottomListItemSelectSubType != null ? bottomListItemSelectSubType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomListDialogItem(title=");
        sb.append(this.LIZ);
        sb.append(", titleColor=");
        sb.append(this.LIZIZ);
        sb.append(", iconResId=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", subType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C756090TeW(String title, int i, BottomListItemType type, BottomListItemSelectSubType bottomListItemSelectSubType, int i2) {
        type = (i2 & 8) != 0 ? BottomListItemType.SAVE_CURRENT_ITEM : type;
        bottomListItemSelectSubType = (i2 & 16) != 0 ? null : bottomListItemSelectSubType;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = title;
        this.LIZIZ = null;
        this.LIZJ = i;
        this.LIZLLL = type;
        this.LJ = bottomListItemSelectSubType;
    }
}

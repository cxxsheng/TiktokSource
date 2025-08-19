package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.feedbackpanel.enums.WhereType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DUJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DUJ {
    public final String LIZ;
    public final ECUrlModel LIZIZ;
    public final String LIZJ;
    public WhereType LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DUJ)) {
            return false;
        }
        C0DUJ c0duj = (C0DUJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0duj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0duj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0duj.LIZJ) && this.LIZLLL == c0duj.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        WhereType whereType = this.LIZLLL;
        return iHashCode2 + (whereType != null ? whereType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackBoardItemData(uniqueKey=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", where=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DUJ(String uniqueKey, ECUrlModel eCUrlModel, String desc) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = uniqueKey;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = desc;
        this.LIZLLL = null;
    }
}

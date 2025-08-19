package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.UtilsKt$getForwardConfig$1$groupTypeFilter$1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575270MaY {
    public final Message LIZ;
    public final BaseContent LIZIZ;
    public final SharePackage LIZJ;
    public final boolean LIZLLL;
    public final EnterRelationParams.GroupTypeFilter LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C575270MaY)) {
            return false;
        }
        C575270MaY c575270MaY = (C575270MaY) obj;
        return Intrinsics.areEqual(this.LIZ, c575270MaY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c575270MaY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c575270MaY.LIZJ) && this.LIZLLL == c575270MaY.LIZLLL && Intrinsics.areEqual(this.LJ, c575270MaY.LJ) && this.LJFF == c575270MaY.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        BaseContent baseContent = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (baseContent == null ? 0 : baseContent.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        EnterRelationParams.GroupTypeFilter groupTypeFilter = this.LJ;
        return ((iHashCode2 + (groupTypeFilter != null ? groupTypeFilter.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForwardShareConfig(msg=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", sharePackage=");
        sb.append(this.LIZJ);
        sb.append(", isFilterGroup=");
        sb.append(this.LIZLLL);
        sb.append(", groupTypeFilter=");
        sb.append(this.LJ);
        sb.append(", filterBusinessAccount=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C575270MaY(Message msg, BaseContent baseContent, SharePackage sharePackage, boolean z, UtilsKt$getForwardConfig$1$groupTypeFilter$1 utilsKt$getForwardConfig$1$groupTypeFilter$1, boolean z2) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZ = msg;
        this.LIZIZ = baseContent;
        this.LIZJ = sharePackage;
        this.LIZLLL = z;
        this.LJ = utilsKt$getForwardConfig$1$groupTypeFilter$1;
        this.LJFF = z2;
    }
}

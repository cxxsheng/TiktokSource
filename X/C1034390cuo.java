package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034390cuo {
    public final SharePackage LIZ;
    public final Boolean LIZIZ;
    public final List<IMContact> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1034390cuo)) {
            return false;
        }
        C1034390cuo c1034390cuo = (C1034390cuo) obj;
        return Intrinsics.areEqual(this.LIZ, c1034390cuo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1034390cuo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1034390cuo.LIZJ);
    }

    public final int hashCode() {
        SharePackage sharePackage = this.LIZ;
        int iHashCode = (sharePackage == null ? 0 : sharePackage.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<IMContact> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentSharePanelEvent(sharePackage=");
        sb.append(this.LIZ);
        sb.append(", isSelect=");
        sb.append(this.LIZIZ);
        sb.append(", totalSelectedListWithVerticalList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1034390cuo(SharePackage sharePackage, Boolean bool, List<? extends IMContact> list) {
        this.LIZ = sharePackage;
        this.LIZIZ = bool;
        this.LIZJ = list;
    }
}

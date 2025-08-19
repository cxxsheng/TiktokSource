package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853090XRw {
    public final String LIZ;
    public final String LIZIZ;
    public final IHomePageBubbleListener LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C853090XRw)) {
            return false;
        }
        C853090XRw c853090XRw = (C853090XRw) obj;
        return Intrinsics.areEqual(this.LIZ, c853090XRw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c853090XRw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c853090XRw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c853090XRw.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        IHomePageBubbleListener iHomePageBubbleListener = this.LIZJ;
        int iHashCode2 = (iHashCode + (iHomePageBubbleListener == null ? 0 : iHomePageBubbleListener.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarBubbleRequest(businessId=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", listener=");
        sb.append(this.LIZJ);
        sb.append(", itemId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C853090XRw(String businessId, String text, IHomePageBubbleListener iHomePageBubbleListener, String str) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = businessId;
        this.LIZIZ = text;
        this.LIZJ = iHomePageBubbleListener;
        this.LIZLLL = str;
    }
}

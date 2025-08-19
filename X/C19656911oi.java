package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19656911oi implements InterfaceC673990QPa {
    public final String LIZ;
    public final String LIZIZ;
    public final C19656711og LIZJ;
    public final DetailPageViewItemProps LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19656911oi)) {
            return false;
        }
        C19656911oi c19656911oi = (C19656911oi) obj;
        return Intrinsics.areEqual(this.LIZ, c19656911oi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19656911oi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19656911oi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19656911oi.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        DetailPageViewItemProps detailPageViewItemProps = this.LIZLLL;
        return iHashCode + (detailPageViewItemProps == null ? 0 : detailPageViewItemProps.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailTabProps(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", uiStyle=");
        sb.append(this.LIZJ);
        sb.append(", contentProp=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19656911oi(String tabId, String tabName, C19656711og uiStyle, DetailPageViewItemProps detailPageViewItemProps) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.LIZ = tabId;
        this.LIZIZ = tabName;
        this.LIZJ = uiStyle;
        this.LIZLLL = detailPageViewItemProps;
    }
}

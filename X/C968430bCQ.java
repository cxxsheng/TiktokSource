package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968430bCQ implements DetailPageViewItemProps {
    public final String LIZ;
    public final C826990WPm LIZIZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968430bCQ)) {
            return false;
        }
        C968430bCQ c968430bCQ = (C968430bCQ) obj;
        return Intrinsics.areEqual(this.LIZ, c968430bCQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968430bCQ.LIZIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 10;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C826990WPm c826990WPm = this.LIZIZ;
        return iHashCode + (c826990WPm == null ? 0 : c826990WPm.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameAnnouncementProps(ID=");
        sb.append(this.LIZ);
        sb.append(", announcement=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C968430bCQ(C826990WPm c826990WPm, String ID) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c826990WPm;
    }
}

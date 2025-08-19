package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968410bCO implements DetailPageViewItemProps {
    public final String LIZ;
    public final C968060bBp LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968410bCO)) {
            return false;
        }
        C968410bCO c968410bCO = (C968410bCO) obj;
        return Intrinsics.areEqual(this.LIZ, c968410bCO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968410bCO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968410bCO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968410bCO.LIZLLL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 18;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C968060bBp c968060bBp = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c968060bBp == null ? 0 : c968060bBp.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelativeMiniGameProps(ID=");
        sb.append(this.LIZ);
        sb.append(", miniGameInfo=");
        sb.append(this.LIZIZ);
        sb.append(", gameDescription=");
        sb.append(this.LIZJ);
        sb.append(", gameIcon=");
        sb.append(this.LIZLLL);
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

    public C968410bCO(String ID, C968060bBp c968060bBp, String str, String str2) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c968060bBp;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}

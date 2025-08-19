package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969630bEM implements DetailPageViewItemProps {
    public final String LIZ;
    public final C968390bCM LIZIZ;
    public final IUniversalBtnConfig LIZJ;
    public final IUniversalBtnConfig LIZLLL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969630bEM)) {
            return false;
        }
        C969630bEM c969630bEM = (C969630bEM) obj;
        return Intrinsics.areEqual(this.LIZ, c969630bEM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969630bEM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969630bEM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c969630bEM.LIZLLL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 45;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C968390bCM c968390bCM = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c968390bCM == null ? 0 : c968390bCM.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iUniversalBtnConfig == null ? 0 : iUniversalBtnConfig.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig2 = this.LIZLLL;
        return iHashCode3 + (iUniversalBtnConfig2 != null ? iUniversalBtnConfig2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMiniGameProps(ID=");
        sb.append(this.LIZ);
        sb.append(", gameData=");
        sb.append(this.LIZIZ);
        sb.append(", supportStyle=");
        sb.append(this.LIZJ);
        sb.append(", unSupportStyle=");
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

    public C969630bEM(String ID, C968390bCM c968390bCM, UniversalBtnConfig universalBtnConfig, UniversalBtnConfig universalBtnConfig2) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c968390bCM;
        this.LIZJ = universalBtnConfig;
        this.LIZLLL = universalBtnConfig2;
    }
}

package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969620bEL implements DetailPageViewItemProps {
    public final String LIZ;
    public final C968390bCM LIZIZ;
    public final C19626911js LIZJ;
    public final Float LIZLLL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969620bEL)) {
            return false;
        }
        C969620bEL c969620bEL = (C969620bEL) obj;
        return Intrinsics.areEqual(this.LIZ, c969620bEL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969620bEL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969620bEL.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c969620bEL.LIZLLL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 16;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C968390bCM c968390bCM = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c968390bCM == null ? 0 : c968390bCM.hashCode())) * 31;
        C19626911js c19626911js = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19626911js == null ? 0 : c19626911js.hashCode())) * 31;
        Float f = this.LIZLLL;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameBarProps(ID=");
        sb.append(this.LIZ);
        sb.append(", gameData=");
        sb.append(this.LIZIZ);
        sb.append(", launchBtnStyle=");
        sb.append(this.LIZJ);
        sb.append(", dialogSlideOffset=");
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

    public C969620bEL(String ID, C968390bCM c968390bCM, C19626911js c19626911js, Float f) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c968390bCM;
        this.LIZJ = c19626911js;
        this.LIZLLL = f;
    }
}

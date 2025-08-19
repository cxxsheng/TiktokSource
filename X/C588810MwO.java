package X;

import android.view.ViewGroup;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588810MwO {
    public final int LIZ;
    public final ViewGroup LIZIZ;
    public final String LIZJ;
    public final C0N1J LIZLLL;
    public final DataEngineWrapper LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C588810MwO)) {
            return false;
        }
        C588810MwO c588810MwO = (C588810MwO) obj;
        return this.LIZ == c588810MwO.LIZ && Intrinsics.areEqual(this.LIZIZ, c588810MwO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c588810MwO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c588810MwO.LIZLLL) && Intrinsics.areEqual(this.LJ, c588810MwO.LJ) && Intrinsics.areEqual(this.LJFF, c588810MwO.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C0N1J c0n1j = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c0n1j == null ? 0 : c0n1j.hashCode())) * 31;
        DataEngineWrapper dataEngineWrapper = this.LJ;
        return ((iHashCode2 + (dataEngineWrapper != null ? dataEngineWrapper.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlexibleNativeCardConfig(itemType=");
        sb.append(this.LIZ);
        sb.append(", parent=");
        sb.append(this.LIZIZ);
        sb.append(", sceneID=");
        sb.append(this.LIZJ);
        sb.append(", lynxCardLoader=");
        sb.append(this.LIZLLL);
        sb.append(", dataEngineWrapper=");
        sb.append(this.LJ);
        sb.append(", pageName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C588810MwO(int i, ViewGroup parent, String sceneID, C0N1J c0n1j, DataEngineWrapper dataEngineWrapper, String pageName) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = i;
        this.LIZIZ = parent;
        this.LIZJ = sceneID;
        this.LIZLLL = c0n1j;
        this.LJ = dataEngineWrapper;
        this.LJFF = pageName;
    }
}

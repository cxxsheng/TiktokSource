package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PreloadType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179271AAo {
    public final PreloadType LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public ArrayList<String> LIZLLL;
    public final boolean LJ;

    public C2179271AAo() {
        this(null, 0, false, false, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2179271AAo)) {
            return false;
        }
        C2179271AAo c2179271AAo = (C2179271AAo) obj;
        return this.LIZ == c2179271AAo.LIZ && this.LIZIZ == c2179271AAo.LIZIZ && this.LIZJ == c2179271AAo.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2179271AAo.LIZLLL) && this.LJ == c2179271AAo.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        ArrayList<String> arrayList = this.LIZLLL;
        return ((iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadConfig(preloadType=");
        sb.append(this.LIZ);
        sb.append(", preTriggerLoadMore=");
        sb.append(this.LIZIZ);
        sb.append(", enableCardPreload=");
        sb.append(this.LIZJ);
        sb.append(", nitaBlockTagList=");
        sb.append(this.LIZLLL);
        sb.append(", enablePreRenderText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2179271AAo(PreloadType preloadType, int i, boolean z, boolean z2, int i2) {
        preloadType = (i2 & 1) != 0 ? PreloadType.COVER_AND_VIDEO : preloadType;
        i = (i2 & 2) != 0 ? 9 : i;
        z = (i2 & 4) != 0 ? false : z;
        z2 = (i2 & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        this.LIZ = preloadType;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = null;
        this.LJ = z2;
    }
}

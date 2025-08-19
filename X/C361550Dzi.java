package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.mall.ILoadMoreContainer;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dzi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361550Dzi {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Map<String, Object> LJ;
    public final String LJFF;
    public final LifecycleOwner LJI;
    public final IECMallFeedStateListener LJII;
    public final ILoadMoreContainer LJIIIIZZ;

    public C361550Dzi() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361550Dzi)) {
            return false;
        }
        C361550Dzi c361550Dzi = (C361550Dzi) obj;
        return Intrinsics.areEqual(this.LIZ, c361550Dzi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c361550Dzi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c361550Dzi.LIZJ) && this.LIZLLL == c361550Dzi.LIZLLL && Intrinsics.areEqual(this.LJ, c361550Dzi.LJ) && Intrinsics.areEqual(this.LJFF, c361550Dzi.LJFF) && Intrinsics.areEqual(this.LJI, c361550Dzi.LJI) && Intrinsics.areEqual(this.LJII, c361550Dzi.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c361550Dzi.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        IECMallFeedStateListener iECMallFeedStateListener = this.LJII;
        int iHashCode6 = (iHashCode5 + (iECMallFeedStateListener == null ? 0 : iECMallFeedStateListener.hashCode())) * 31;
        ILoadMoreContainer iLoadMoreContainer = this.LJIIIIZZ;
        return iHashCode6 + (iLoadMoreContainer != null ? iLoadMoreContainer.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallGulConfig(pageName=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", ecomSceneId=");
        sb.append(this.LIZJ);
        sb.append(", isDarkMode=");
        sb.append(this.LIZLLL);
        sb.append(", queryParams=");
        sb.append(this.LJ);
        sb.append(", title=");
        sb.append(this.LJFF);
        sb.append(", lifeCycleOwner=");
        sb.append(this.LJI);
        sb.append(", stateListener=");
        sb.append(this.LJII);
        sb.append(", loadMoreContainer=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C361550Dzi(String str, String str2, boolean z, LifecycleOwner lifeCycleOwner, C357630DtO c357630DtO, int i) {
        z = (i & 8) != 0 ? false : z;
        c357630DtO = (i & 128) != 0 ? null : c357630DtO;
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        this.LIZ = "collect_list_page";
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = lifeCycleOwner;
        this.LJII = c357630DtO;
        this.LJIIIIZZ = null;
    }
}

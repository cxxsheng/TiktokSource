package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z16, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z16 {
    public final RequestType LIZ;
    public final LoadState LIZIZ;
    public final ResponseType LIZJ;
    public final Map<String, Object> LIZLLL;
    public final C0Z0P LJ;
    public final boolean LJFF;
    public final C1184720gpH<?> LJI;
    public final Throwable LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z16)) {
            return false;
        }
        C0Z16 c0z16 = (C0Z16) obj;
        return this.LIZ == c0z16.LIZ && this.LIZIZ == c0z16.LIZIZ && this.LIZJ == c0z16.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0z16.LIZLLL) && Intrinsics.areEqual(this.LJ, c0z16.LJ) && this.LJFF == c0z16.LJFF && Intrinsics.areEqual(this.LJI, c0z16.LJI) && Intrinsics.areEqual(this.LJII, c0z16.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C0Z0P c0z0p = this.LJ;
        int iHashCode3 = (((iHashCode2 + (c0z0p == null ? 0 : c0z0p.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C1184720gpH<?> c1184720gpH = this.LJI;
        int iHashCode4 = (iHashCode3 + (c1184720gpH == null ? 0 : c1184720gpH.hashCode())) * 31;
        Throwable th = this.LJII;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkState(requestType=");
        sb.append(this.LIZ);
        sb.append(", loadState=");
        sb.append(this.LIZIZ);
        sb.append(", responseType=");
        sb.append(this.LIZJ);
        sb.append(", requestParams=");
        sb.append(this.LIZLLL);
        sb.append(", newRequestParamsWrapper=");
        sb.append(this.LJ);
        sb.append(", usePrefetchTask=");
        sb.append(this.LJFF);
        sb.append(", response=");
        sb.append(this.LJI);
        sb.append(", error=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Z16(RequestType requestType, LoadState loadState, ResponseType responseType, Map<String, Object> map, C0Z0P c0z0p, boolean z, C1184720gpH<?> c1184720gpH, Throwable th) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.LIZ = requestType;
        this.LIZIZ = loadState;
        this.LIZJ = responseType;
        this.LIZLLL = map;
        this.LJ = c0z0p;
        this.LJFF = z;
        this.LJI = c1184720gpH;
        this.LJII = th;
    }

    public /* synthetic */ C0Z16(RequestType requestType, LoadState loadState, ResponseType responseType, Map map, C0Z0P c0z0p, boolean z, C1184720gpH c1184720gpH, Throwable th, int i) {
        this(requestType, loadState, responseType, map, c0z0p, z, (i & 64) != 0 ? null : c1184720gpH, (i & 128) == 0 ? th : null);
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z15, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z15 {
    public final RequestType LIZ;
    public final ResponseType LIZIZ;
    public final LoadState LIZJ;
    public final boolean LIZLLL;
    public final Map<String, Object> LJ;
    public final C1184720gpH<?> LJFF;
    public final Throwable LJI;
    public final C1172020gUn LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z15)) {
            return false;
        }
        C0Z15 c0z15 = (C0Z15) obj;
        return this.LIZ == c0z15.LIZ && this.LIZIZ == c0z15.LIZIZ && this.LIZJ == c0z15.LIZJ && this.LIZLLL == c0z15.LIZLLL && Intrinsics.areEqual(this.LJ, c0z15.LJ) && Intrinsics.areEqual(this.LJFF, c0z15.LJFF) && Intrinsics.areEqual(this.LJI, c0z15.LJI) && Intrinsics.areEqual(this.LJII, c0z15.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C1184720gpH<?> c1184720gpH = this.LJFF;
        int iHashCode3 = (iHashCode2 + (c1184720gpH == null ? 0 : c1184720gpH.hashCode())) * 31;
        Throwable th = this.LJI;
        int iHashCode4 = (iHashCode3 + (th == null ? 0 : th.hashCode())) * 31;
        C1172020gUn c1172020gUn = this.LJII;
        return iHashCode4 + (c1172020gUn != null ? c1172020gUn.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataFetchStatus(requestType=");
        sb.append(this.LIZ);
        sb.append(", responseType=");
        sb.append(this.LIZIZ);
        sb.append(", loadState=");
        sb.append(this.LIZJ);
        sb.append(", usePrefetchTask=");
        sb.append(this.LIZLLL);
        sb.append(", requestParams=");
        sb.append(this.LJ);
        sb.append(", response=");
        sb.append(this.LJFF);
        sb.append(", error=");
        sb.append(this.LJI);
        sb.append(", requestEnv=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Z15(RequestType requestType, ResponseType responseType, LoadState loadState, boolean z, Map<String, ? extends Object> map, C1184720gpH<?> c1184720gpH, Throwable th, C1172020gUn c1172020gUn) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        this.LIZ = requestType;
        this.LIZIZ = responseType;
        this.LIZJ = loadState;
        this.LIZLLL = z;
        this.LJ = map;
        this.LJFF = c1184720gpH;
        this.LJI = th;
        this.LJII = c1172020gUn;
    }
}

package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0di6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064950di6 {
    public final Context LIZ;
    public final List<String> LIZIZ;
    public final TokenCert LIZJ;
    public String LIZLLL;
    public final String LJ;
    public int LJFF;
    public final Map<String, String> LJI;
    public final List<String> LJII;

    public C1064950di6() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064950di6)) {
            return false;
        }
        C1064950di6 c1064950di6 = (C1064950di6) obj;
        return Intrinsics.areEqual(this.LIZ, c1064950di6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1064950di6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1064950di6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1064950di6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1064950di6.LJ) && this.LJFF == c1064950di6.LJFF && Intrinsics.areEqual(this.LJI, c1064950di6.LJI) && Intrinsics.areEqual(this.LJII, c1064950di6.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        List<String> list2 = this.LJII;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadParam(context=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append(", cert=");
        sb.append(this.LIZJ);
        sb.append(", savePath=");
        sb.append(this.LIZLLL);
        sb.append(", saveName=");
        sb.append(this.LJ);
        sb.append(", listenerType=");
        sb.append(this.LJFF);
        sb.append(", errorMsg=");
        sb.append(this.LJI);
        sb.append(", liveList=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1064950di6(FragmentActivity context, List list, TokenCert cert, Map errorMsg, List list2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = context;
        this.LIZIZ = list;
        this.LIZJ = cert;
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = 0;
        this.LJI = errorMsg;
        this.LJII = list2;
    }
}

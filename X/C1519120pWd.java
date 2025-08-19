package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519120pWd {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public int LJII;
    public final String LJIIIIZZ;
    public final JSONObject LJIIIZ;
    public final LokiComponentContextHolder LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1519120pWd)) {
            return false;
        }
        C1519120pWd c1519120pWd = (C1519120pWd) obj;
        return Intrinsics.areEqual(this.LJIIIIZZ, c1519120pWd.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1519120pWd.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1519120pWd.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LJIIIIZZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        JSONObject jSONObject = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        LokiComponentContextHolder lokiComponentContextHolder = this.LJIIJ;
        return iHashCode2 + (lokiComponentContextHolder != null ? lokiComponentContextHolder.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("func = ");
        sb.append(this.LJIIIIZZ);
        sb.append(", testScene = ");
        sb.append(this.LJIIJ.LJ.LJI());
        sb.append(", ");
        sb.append("weburl = ");
        sb.append(this.LIZ);
        sb.append(", callbackId = ");
        sb.append(this.LIZIZ);
        sb.append(", timestamp = ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append("msgType = ");
        sb.append(this.LIZJ);
        sb.append(", sdkVersion = ");
        sb.append(this.LJ);
        sb.append(", namespace = ");
        sb.append(this.LJFF);
        sb.append(", ");
        sb.append("frameUrl = ");
        sb.append(this.LJI);
        sb.append(',');
        sb.append(" appId = ");
        sb.append(this.LJII);
        return StringBuilderCache.release(sb);
    }

    public C1519120pWd(String name, JSONObject params, LokiComponentContextHolder contextHolder) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        this.LJIIIIZZ = name;
        this.LJIIIZ = params;
        this.LJIIJ = contextHolder;
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = System.currentTimeMillis();
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = -1;
    }
}

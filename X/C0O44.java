package X;

import android.app.Application;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O44, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O44 {
    public final Map<String, GeckoClient> LIZ;
    public final List<Object> LIZIZ;
    public final String LIZJ;
    public final Application LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0O44)) {
            return false;
        }
        C0O44 c0o44 = (C0O44) obj;
        return Intrinsics.areEqual(this.LIZ, c0o44.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0o44.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0o44.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0o44.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<Object> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Application application = this.LIZLLL;
        return iHashCode3 + (application != null ? application.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultLokiPackage(geckoClients=");
        sb.append(this.LIZ);
        sb.append(", behaviors=");
        sb.append(this.LIZIZ);
        sb.append(", defaultChannel=");
        sb.append((Object) this.LIZJ);
        sb.append(", application=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0O44(Map geckoClients, List list, Application application) {
        Intrinsics.checkNotNullParameter(geckoClients, "geckoClients");
        this.LIZ = geckoClients;
        this.LIZIZ = list;
        this.LIZJ = "ad_lynx_feed_button";
        this.LIZLLL = application;
    }
}

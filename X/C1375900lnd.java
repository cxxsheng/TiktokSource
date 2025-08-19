package X;

import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375900lnd {
    public final Size LIZ;
    public final List<C1376270loE> LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final HashMap<String, Object> LJ;

    public final int hashCode() {
        return (((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uuid: ");
        sb.append(this.LIZJ);
        sb.append(", size: ");
        sb.append(this.LIZ);
        sb.append(", regions.Size: ");
        sb.append(this.LIZIZ.size());
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        C1375900lnd c1375900lnd;
        if (this.LIZJ.length() > 0) {
            String str = this.LIZJ;
            String str2 = null;
            if ((obj instanceof C1375900lnd) && (c1375900lnd = (C1375900lnd) obj) != null) {
                str2 = c1375900lnd.LIZJ;
            }
            if (Intrinsics.areEqual(str, str2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1375900lnd(Size size, List<C1376270loE> regions, String uuid, boolean z, HashMap<String, Object> perfParams) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(regions, "regions");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(perfParams, "perfParams");
        this.LIZ = size;
        this.LIZIZ = regions;
        this.LIZJ = uuid;
        this.LIZLLL = z;
        this.LJ = perfParams;
    }

    public static C1375900lnd LIZ(C1375900lnd c1375900lnd, String str, boolean z, HashMap map, int i) {
        Size size;
        HashMap perfParams = map;
        boolean z2 = z;
        String uuid = str;
        List<C1376270loE> regions = null;
        if ((i & 1) != 0) {
            size = c1375900lnd.LIZ;
        } else {
            size = null;
        }
        if ((i & 2) != 0) {
            regions = c1375900lnd.LIZIZ;
        }
        if ((i & 4) != 0) {
            uuid = c1375900lnd.LIZJ;
        }
        if ((i & 8) != 0) {
            z2 = c1375900lnd.LIZLLL;
        }
        if ((i & 16) != 0) {
            perfParams = c1375900lnd.LJ;
        }
        c1375900lnd.getClass();
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(regions, "regions");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(perfParams, "perfParams");
        return new C1375900lnd(size, regions, uuid, z2, perfParams);
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ca7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320200Ca7 {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320200Ca7)) {
            return false;
        }
        C320200Ca7 c320200Ca7 = (C320200Ca7) obj;
        return Intrinsics.areEqual(this.LIZ, c320200Ca7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320200Ca7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c320200Ca7.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotSkyLightApiValidConfig(key=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C320200Ca7(String key, String url, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = key;
        this.LIZIZ = url;
        this.LIZJ = map;
    }
}

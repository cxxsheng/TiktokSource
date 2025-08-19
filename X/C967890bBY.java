package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967890bBY {
    public final String LIZ;
    public final JsonObject LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967890bBY)) {
            return false;
        }
        C967890bBY c967890bBY = (C967890bBY) obj;
        return Intrinsics.areEqual(this.LIZ, c967890bBY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967890bBY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967890bBY.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JsonObject jsonObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestTask(url=");
        sb.append(this.LIZ);
        sb.append(", header=");
        sb.append(this.LIZIZ);
        sb.append(", protocols=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967890bBY(String url, List list, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = jsonObject;
        this.LIZJ = list;
    }
}

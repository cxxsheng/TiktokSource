package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21067617Pr {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;
    public final Map<String, List<String>> LJ;
    public final Map<String, List<String>> LJFF;
    public final JsonObject LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21067617Pr)) {
            return false;
        }
        C21067617Pr c21067617Pr = (C21067617Pr) obj;
        return Intrinsics.areEqual(this.LIZ, c21067617Pr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21067617Pr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21067617Pr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21067617Pr.LIZLLL) && Intrinsics.areEqual(this.LJ, c21067617Pr.LJ) && Intrinsics.areEqual(this.LJFF, c21067617Pr.LJFF) && Intrinsics.areEqual(this.LJI, c21067617Pr.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        JsonObject jsonObject = this.LJI;
        return iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkRequest(path=");
        sb.append(this.LIZ);
        sb.append(", headerMap=");
        sb.append(this.LIZIZ);
        sb.append(", queryMap=");
        sb.append(this.LIZJ);
        sb.append(", fieldMap=");
        sb.append(this.LIZLLL);
        sb.append(", queryListMap=");
        sb.append(this.LJ);
        sb.append(", fieldListMap=");
        sb.append(this.LJFF);
        sb.append(", jsonBody=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21067617Pr(String path, Map<String, String> headerMap, Map<String, String> queryMap, Map<String, String> fieldMap, Map<String, ? extends List<String>> queryListMap, Map<String, ? extends List<String>> fieldListMap, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        Intrinsics.checkNotNullParameter(queryListMap, "queryListMap");
        Intrinsics.checkNotNullParameter(fieldListMap, "fieldListMap");
        this.LIZ = path;
        this.LIZIZ = headerMap;
        this.LIZJ = queryMap;
        this.LIZLLL = fieldMap;
        this.LJ = queryListMap;
        this.LJFF = fieldListMap;
        this.LJI = jsonObject;
    }
}

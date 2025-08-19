package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899370Z9w {
    public final List<FeedStructModel> LIZ;
    public final Map<String, String> LIZIZ;
    public final JsonObject LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C899370Z9w)) {
            return false;
        }
        C899370Z9w c899370Z9w = (C899370Z9w) obj;
        return Intrinsics.areEqual(this.LIZ, c899370Z9w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c899370Z9w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c899370Z9w.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c899370Z9w.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        JsonObject jsonObject = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCommentFilterCache(data=");
        sb.append(this.LIZ);
        sb.append(", nextPage=");
        sb.append(this.LIZIZ);
        sb.append(", nextPageJson=");
        sb.append(this.LIZJ);
        sb.append(", backtrace=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C899370Z9w(List<FeedStructModel> data, Map<String, String> map, JsonObject jsonObject, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = map;
        this.LIZJ = jsonObject;
        this.LIZLLL = str;
    }
}

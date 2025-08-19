package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C491101ow {
    public final String LIZ;
    public final String LIZIZ;
    public final JsonObject LIZJ;
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C491101ow)) {
            return false;
        }
        C491101ow c491101ow = (C491101ow) obj;
        return Intrinsics.areEqual(this.LIZ, c491101ow.LIZ) && Intrinsics.areEqual(this.LIZIZ, c491101ow.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c491101ow.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c491101ow.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllowanceClickData(clickMethod=");
        sb.append(this.LIZ);
        sb.append(", clickMethodExtra=");
        sb.append(this.LIZIZ);
        sb.append(", taskPanelInfo=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C491101ow() {
        this("", "", null, null);
    }

    public C491101ow(String str, String str2, Map map, JsonObject jsonObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = jsonObject;
        this.LIZLLL = map;
    }
}

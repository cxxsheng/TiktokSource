package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopStyle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BYM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYM {

    @SerializedName("component_id")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    @SerializedName("data")
    public final Map<String, Object> LIZJ;

    @SerializedName("biz_params")
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BYM)) {
            return false;
        }
        C1BYM c1bym = (C1BYM) obj;
        return Intrinsics.areEqual(this.LIZ, c1bym.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bym.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bym.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1bym.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentConfig(componentId=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", dataMap=");
        sb.append(this.LIZJ);
        sb.append(", bizParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1BYM() {
        this(null, null, null, null);
    }

    public final Object LIZJ() {
        Map<String, Object> map = this.LIZJ;
        if (map != null) {
            return map.get("rich_text");
        }
        return null;
    }

    public final PinTopStyle LJFF() {
        C2210951BYk c2210951BYk = PinTopStyle.Companion;
        String str = this.LIZIZ;
        c2210951BYk.getClass();
        for (PinTopStyle pinTopStyle : PinTopStyle.values()) {
            if (Intrinsics.areEqual(pinTopStyle.getStrValue(), str)) {
                return pinTopStyle;
            }
        }
        return null;
    }

    public final Integer LIZLLL(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> map = this.LIZJ;
        if (map != null && (obj = map.get(key)) != null && (obj instanceof Number)) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        return null;
    }

    public final String LJ(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> map = this.LIZJ;
        if (map != null && (obj = map.get(key)) != null) {
            return obj.toString();
        }
        return null;
    }

    public C1BYM(String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
        this.LIZLLL = map2;
    }
}

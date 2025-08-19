package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977030bQI {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    @SerializedName("request_params")
    public final Map<String, Object> LIZJ;

    @SerializedName("track_params")
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C977030bQI)) {
            return false;
        }
        C977030bQI c977030bQI = (C977030bQI) obj;
        return Intrinsics.areEqual(this.LIZ, c977030bQI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c977030bQI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c977030bQI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c977030bQI.LIZLLL);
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
        sb.append("LifeFeedSaas(scene=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", requestParams=");
        sb.append(this.LIZJ);
        sb.append(", trackParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZLLL() {
        return this.LIZLLL;
    }

    public C977030bQI() {
        this("", "", null, null);
    }

    public C977030bQI(String str, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
        this.LIZLLL = map2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966630b9W {

    @SerializedName(Scene.SCENE_SERVICE)
    public final Integer LIZ;

    @SerializedName("router_keys")
    public final List<String> LIZIZ;

    @SerializedName("valid_time")
    public final Integer LIZJ;

    @SerializedName("allow_components")
    public final List<String> LIZLLL;

    @SerializedName("block_rules_list")
    public final List<Map<String, String>> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966630b9W)) {
            return false;
        }
        C966630b9W c966630b9W = (C966630b9W) obj;
        return Intrinsics.areEqual(this.LIZ, c966630b9W.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966630b9W.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966630b9W.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966630b9W.LIZLLL) && Intrinsics.areEqual(this.LJ, c966630b9W.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Map<String, String>> list3 = this.LJ;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreCacheConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", routerKeys=");
        sb.append(this.LIZIZ);
        sb.append(", validTime=");
        sb.append(this.LIZJ);
        sb.append(", allowList=");
        sb.append(this.LIZLLL);
        sb.append(", cacheBlockRulesList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final List<Map<String, String>> LIZIZ() {
        return this.LJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C966630b9W(Integer num, List<String> list, Integer num2, List<String> list2, List<? extends Map<String, String>> list3) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = num2;
        this.LIZLLL = list2;
        this.LJ = list3;
    }
}

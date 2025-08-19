package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534810KrU {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("enable_clean_manual")
    public Integer LIZIZ;

    @SerializedName("allow_img_tag")
    public List<String> LIZJ;

    @SerializedName("allow_scene")
    public List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534810KrU)) {
            return false;
        }
        C534810KrU c534810KrU = (C534810KrU) obj;
        return Intrinsics.areEqual(this.LIZ, c534810KrU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534810KrU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534810KrU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c534810KrU.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", enableCleanManual=");
        sb.append(this.LIZIZ);
        sb.append(", allowImgTag=");
        sb.append(this.LIZJ);
        sb.append(", allowScene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public C534810KrU() {
        this(0, 0, null, null);
    }

    public C534810KrU(Integer num, Integer num2, List<String> list, List<String> list2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}

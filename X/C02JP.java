package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02JP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JP {

    @SerializedName("collect_music")
    public final Integer LIZ;

    @SerializedName("collect_material_bind")
    public final Integer LIZIZ;

    @SerializedName("collect_material_aweme")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02JP)) {
            return false;
        }
        C02JP c02jp = (C02JP) obj;
        return Intrinsics.areEqual(this.LIZ, c02jp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02jp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02jp.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(collectMusic=");
        sb.append(this.LIZ);
        sb.append(", collectMaterialBind=");
        sb.append(this.LIZIZ);
        sb.append(", collectMaterialAweme=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C02JP() {
        this(null, null, null);
    }

    public C02JP(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}

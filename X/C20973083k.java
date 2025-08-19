package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20973083k {

    @SerializedName("config_list")
    public final List<C729780SdB> LIZ;

    @SerializedName("height")
    public final Integer LIZIZ;

    @SerializedName("width")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20973083k)) {
            return false;
        }
        C20973083k c20973083k = (C20973083k) obj;
        return Intrinsics.areEqual(this.LIZ, c20973083k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20973083k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20973083k.LIZJ);
    }

    public final int hashCode() {
        List<C729780SdB> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiVideoUploadConfig(configList=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C729780SdB> LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C20973083k() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0, 0);
    }

    public C20973083k(List<C729780SdB> list, Integer num, Integer num2) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}

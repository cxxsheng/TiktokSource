package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407940FsL {

    @SerializedName("pitaya_enable")
    public final Integer LIZ;

    @SerializedName("poi_smart_preload_switch")
    public final Integer LIZIZ;

    @SerializedName("poi_smart_preload_api_valid_time")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407940FsL)) {
            return false;
        }
        C407940FsL c407940FsL = (C407940FsL) obj;
        return Intrinsics.areEqual(this.LIZ, c407940FsL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407940FsL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407940FsL.LIZJ);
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
        sb.append("PoiSearchSmartConfig(pitayaEnable=");
        sb.append(this.LIZ);
        sb.append(", poiSmartPreloadSwitch=");
        sb.append(this.LIZIZ);
        sb.append(", poiSmartPreloadApiValidTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C407940FsL() {
        this(null, null, null);
    }

    public C407940FsL(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}

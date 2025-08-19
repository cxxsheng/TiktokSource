package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AF, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AF {

    @SerializedName("poi_id")
    public final String LIZ;

    @SerializedName("room_id")
    public final String LIZIZ;

    @SerializedName("poi_detail")
    public final AnonymousClass1614 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C09AF)) {
            return false;
        }
        C09AF c09af = (C09AF) obj;
        return Intrinsics.areEqual(this.LIZ, c09af.LIZ) && Intrinsics.areEqual(this.LIZIZ, c09af.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c09af.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        AnonymousClass1614 anonymousClass1614 = this.LIZJ;
        return iHashCode2 + (anonymousClass1614 != null ? anonymousClass1614.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRoomStruct(poiId=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", poiDetailCommonStruct=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnonymousClass1614 LIZ() {
        return this.LIZJ;
    }

    public C09AF(String str, String str2, AnonymousClass1614 anonymousClass1614) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = anonymousClass1614;
    }
}

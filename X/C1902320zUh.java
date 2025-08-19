package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902320zUh extends ECApiData {

    @SerializedName("label_type")
    public final Integer a;

    @SerializedName("id")
    public final Long b;

    @SerializedName("icon")
    public final ECUrlModel c;

    @SerializedName("right_text")
    public final C964460b61 d;

    @SerializedName("duration")
    public final Long e;

    @SerializedName("track_event")
    public final String f;

    @SerializedName("track_params")
    public final Map<String, String> g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1902320zUh)) {
            return false;
        }
        C1902320zUh c1902320zUh = (C1902320zUh) obj;
        return Intrinsics.areEqual(this.a, c1902320zUh.a) && Intrinsics.areEqual(this.b, c1902320zUh.b) && Intrinsics.areEqual(this.c, c1902320zUh.c) && Intrinsics.areEqual(this.d, c1902320zUh.d) && Intrinsics.areEqual(this.e, c1902320zUh.e) && Intrinsics.areEqual(this.f, c1902320zUh.f) && Intrinsics.areEqual(this.g, c1902320zUh.g);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.c;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        C964460b61 c964460b61 = this.d;
        int iHashCode4 = (iHashCode3 + (c964460b61 == null ? 0 : c964460b61.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.g;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmallWindowLabel(labelType=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", smallWindowText=");
        sb.append(this.d);
        sb.append(", duration=");
        sb.append(this.e);
        sb.append(", trackEvent=");
        sb.append(this.f);
        sb.append(", trackParams=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.e;
    }

    public final ECUrlModel LIZIZ() {
        return this.c;
    }

    public final Long LIZJ() {
        return this.b;
    }

    public final Integer LIZLLL() {
        return this.a;
    }

    public final C964460b61 LJ() {
        return this.d;
    }

    public final String LJFF() {
        return this.f;
    }

    public final Map<String, String> LJI() {
        return this.g;
    }

    public C1902320zUh() {
        this(null, null, null, null, null, null, null);
    }

    public C1902320zUh(Integer num, Long l, ECUrlModel eCUrlModel, C964460b61 c964460b61, Long l2, String str, Map<String, String> map) {
        this.a = num;
        this.b = l;
        this.c = eCUrlModel;
        this.d = c964460b61;
        this.e = l2;
        this.f = str;
        this.g = map;
    }
}

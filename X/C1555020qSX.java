package X;

import com.bytedance.android.monitorV2.util.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555020qSX {

    @SerializedName("settings")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LIZ;

    @SerializedName("vid_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LIZIZ;

    @SerializedName("ctx_infos")
    public final String LIZJ;

    @SerializedName("settings_time")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1555020qSX)) {
            return false;
        }
        C1555020qSX c1555020qSX = (C1555020qSX) obj;
        return Intrinsics.areEqual(this.LIZ, c1555020qSX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1555020qSX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1555020qSX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1555020qSX.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(settings=");
        sb.append(this.LIZ);
        sb.append(", vidInfo=");
        sb.append(this.LIZIZ);
        sb.append(", ctxInfos=");
        sb.append(this.LIZJ);
        sb.append(", settingsTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1555020qSX() {
        this(null, null, null, null);
    }

    public C1555020qSX(String str, String str2, String str3, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
    }
}

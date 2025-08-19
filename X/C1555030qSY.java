package X;

import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555030qSY {

    @SerializedName("settings")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LIZ;

    @SerializedName("vid_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LIZIZ;

    @SerializedName("ctx_infos")
    public final String LIZJ;

    @SerializedName("settings_time")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1555030qSY)) {
            return false;
        }
        C1555030qSY c1555030qSY = (C1555030qSY) obj;
        return Intrinsics.areEqual(this.LIZ, c1555030qSY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1555030qSY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1555030qSY.LIZJ) && this.LIZLLL == c1555030qSY.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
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

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public C1555030qSY() {
        this(null, null, null, 0L);
    }

    public C1555030qSY(String str, String str2, String str3, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
    }
}

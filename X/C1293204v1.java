package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1293204v1 {

    @SerializedName("main_title")
    public final String LIZ;

    @SerializedName("main_subtitle")
    public final String LIZIZ;

    @SerializedName("main_subtitle_url")
    public final String LIZJ;

    @SerializedName("items")
    public final List<C1293404v3> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1293204v1)) {
            return false;
        }
        C1293204v1 c1293204v1 = (C1293204v1) obj;
        return Intrinsics.areEqual(this.LIZ, c1293204v1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1293204v1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1293204v1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1293204v1.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C1293404v3> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantExplanationConfig(mainTitle=");
        sb.append(this.LIZ);
        sb.append(", mainSubtitle=");
        sb.append(this.LIZIZ);
        sb.append(", mainSubtitleUrl=");
        sb.append(this.LIZJ);
        sb.append(", items=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1293404v3> LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1293204v1() {
        this(null, null, null, null);
    }

    public C1293204v1(String str, String str2, String str3, List<C1293404v3> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
    }
}

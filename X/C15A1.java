package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15A1, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15A1 {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("text")
    public String LIZIZ;

    @SerializedName("right_text")
    public String LIZJ;

    @SerializedName("ui_info")
    public C15A5 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15A1)) {
            return false;
        }
        C15A1 c15a1 = (C15A1) obj;
        return Intrinsics.areEqual(this.LIZ, c15a1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15a1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15a1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15a1.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C15A5 c15a5 = this.LIZLLL;
        return iHashCode3 + (c15a5 != null ? c15a5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeSchemaStruct(url=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", rightText=");
        sb.append(this.LIZJ);
        sb.append(", uiInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C15A5 LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C15A1() {
        this("", "", "", null);
    }

    public C15A1(String str, String str2, String str3, C15A5 c15a5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c15a5;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668980Q5t {

    @SerializedName("first_title")
    public String LIZ;

    @SerializedName("second_title_has_test")
    public String LIZIZ;

    @SerializedName("second_title_no_test")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C668980Q5t)) {
            return false;
        }
        C668980Q5t c668980Q5t = (C668980Q5t) obj;
        return Intrinsics.areEqual(this.LIZ, c668980Q5t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c668980Q5t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c668980Q5t.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSingStageConfig(firstTitle=");
        sb.append(this.LIZ);
        sb.append(", secondTitleHasTest=");
        sb.append(this.LIZIZ);
        sb.append(", secondTitleNoTest=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C668980Q5t() {
        this("你点我唱", "欢迎选择嘉宾送礼试音/点唱", "欢迎选择嘉宾送礼点唱");
    }

    public C668980Q5t(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

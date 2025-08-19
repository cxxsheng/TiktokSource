package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14R1, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14R1 {

    @SerializedName("mock_module")
    public final String LIZ;

    @SerializedName("setting_name")
    public final String LIZIZ;

    @SerializedName("type")
    public final String LIZJ;

    @SerializedName("value")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14R1)) {
            return false;
        }
        C14R1 c14r1 = (C14R1) obj;
        return Intrinsics.areEqual(this.LIZ, c14r1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14r1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14r1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14r1.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MockListPath(mockModule=");
        sb.append(this.LIZ);
        sb.append(", settingName=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", value=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C14R1(String mockModule, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(mockModule, "mockModule");
        this.LIZ = mockModule;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}

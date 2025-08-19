package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.155x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205066155x {

    @SerializedName("stranger_text")
    public final String LIZ;

    @SerializedName("garbage_text")
    public final String LIZIZ;

    @SerializedName("cooperation_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C205066155x)) {
            return false;
        }
        C205066155x c205066155x = (C205066155x) obj;
        return Intrinsics.areEqual(this.LIZ, c205066155x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c205066155x.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c205066155x.LIZJ);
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
        sb.append("Config(strangerText=");
        sb.append(this.LIZ);
        sb.append(", garbageText=");
        sb.append(this.LIZIZ);
        sb.append(", cooperationText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C205066155x() {
        this("陌生人消息", "垃圾消息", "合作消息");
    }

    public C205066155x(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

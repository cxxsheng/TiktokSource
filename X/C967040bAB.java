package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bAB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967040bAB {

    @SerializedName("value_text")
    public final String LIZ;

    @SerializedName("value_icon")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967040bAB)) {
            return false;
        }
        C967040bAB c967040bAB = (C967040bAB) obj;
        return Intrinsics.areEqual(this.LIZ, c967040bAB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967040bAB.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ElderModeInnerConfig(text=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C967040bAB() {
        this(null, null);
    }

    public final boolean LIZJ() {
        String str;
        String str2 = this.LIZ;
        if (str2 == null || StringsKt__StringsKt.isBlank(str2) || (str = this.LIZIZ) == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return true;
    }

    public C967040bAB(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15m6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20659915m6 {

    @SerializedName("show_panel")
    public final boolean LIZ;

    @SerializedName("toast_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20659915m6)) {
            return false;
        }
        C20659915m6 c20659915m6 = (C20659915m6) obj;
        return this.LIZ == c20659915m6.LIZ && Intrinsics.areEqual(this.LIZIZ, c20659915m6.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvalidDealData(showPanel=");
        sb.append(this.LIZ);
        sb.append(", toastText=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C20659915m6() {
        this(false, null);
    }

    public C20659915m6(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}

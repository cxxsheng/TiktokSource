package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233490i5w {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("regex")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1233490i5w)) {
            return false;
        }
        C1233490i5w c1233490i5w = (C1233490i5w) obj;
        return this.LIZ == c1233490i5w.LIZ && Intrinsics.areEqual(this.LIZIZ, c1233490i5w.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendEmailShowOptimizeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", emailAddress=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1233490i5w() {
        this(1, "[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}\\@[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}(\\.[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25})+");
    }

    public C1233490i5w(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}

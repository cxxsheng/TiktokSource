package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21104817bf {

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final int LIZ;

    @SerializedName("arg1")
    public final int LIZIZ;

    @SerializedName("arg2")
    public final int LIZJ;

    @SerializedName("arg3")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21104817bf)) {
            return false;
        }
        C21104817bf c21104817bf = (C21104817bf) obj;
        return this.LIZ == c21104817bf.LIZ && this.LIZIZ == c21104817bf.LIZIZ && this.LIZJ == c21104817bf.LIZJ && Intrinsics.areEqual(this.LIZLLL, c21104817bf.LIZLLL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(type=");
        sb.append(this.LIZ);
        sb.append(", arg1=");
        sb.append(this.LIZIZ);
        sb.append(", arg2=");
        sb.append(this.LIZJ);
        sb.append(", arg3=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C21104817bf(int i, int i2, int i3, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
    }
}

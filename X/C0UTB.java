package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTB {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("greeting_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTB)) {
            return false;
        }
        C0UTB c0utb = (C0UTB) obj;
        return this.LIZ == c0utb.LIZ && Intrinsics.areEqual(this.LIZIZ, c0utb.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMFriendSayHelloToChatOpenSayHelloConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", greetingText=");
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

    public C0UTB() {
        this(true, "打个招呼");
    }

    public C0UTB(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}

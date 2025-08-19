package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960070ayw {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("show_name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960070ayw)) {
            return false;
        }
        C960070ayw c960070ayw = (C960070ayw) obj;
        return Intrinsics.areEqual(this.LIZ, c960070ayw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c960070ayw.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyEmojiBean(emojiName=");
        sb.append(this.LIZ);
        sb.append(", showName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C960070ayw() {
        this("", "");
    }

    public C960070ayw(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1994007kl {

    @SerializedName("android_resource_md5")
    public final String LIZ;

    @SerializedName("ios_resource_md5")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1994007kl)) {
            return false;
        }
        C1994007kl c1994007kl = (C1994007kl) obj;
        return Intrinsics.areEqual(this.LIZ, c1994007kl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1994007kl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmallEmojiUpdate(androidResourceMd5=");
        sb.append(this.LIZ);
        sb.append(", iosResourceMd5=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1994007kl() {
        this("", "");
    }

    public C1994007kl(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

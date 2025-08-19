package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919910zx4 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("note")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919910zx4)) {
            return false;
        }
        C1919910zx4 c1919910zx4 = (C1919910zx4) obj;
        return Intrinsics.areEqual(this.LIZ, c1919910zx4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919910zx4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919910zx4.LIZJ);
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
        sb.append("NoticeNumberStruct(title=");
        sb.append(this.LIZ);
        sb.append(", note=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1919910zx4() {
        this("", "", "");
    }

    public C1919910zx4(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

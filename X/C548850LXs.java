package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548850LXs {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C548850LXs)) {
            return false;
        }
        C548850LXs c548850LXs = (C548850LXs) obj;
        return Intrinsics.areEqual(this.LIZ, c548850LXs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c548850LXs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c548850LXs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c548850LXs.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetChatThemeOtherInfoReq(chat_theme_type=");
        sb.append(this.LIZ);
        sb.append(", chat_theme_meta=");
        sb.append(this.LIZIZ);
        sb.append(", chat_theme_version=");
        sb.append(this.LIZJ);
        sb.append(", chat_theme_bubble_id=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C548850LXs() {
        this(null, null, null, null);
    }

    public C548850LXs(String str, String str2, Integer num, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
    }
}

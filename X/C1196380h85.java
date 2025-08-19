package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h85, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196380h85 {
    public final String LIZ;
    public final String LIZIZ;

    public C1196380h85() {
        this((String) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1196380h85)) {
            return false;
        }
        C1196380h85 c1196380h85 = (C1196380h85) obj;
        return Intrinsics.areEqual(this.LIZ, c1196380h85.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1196380h85.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestFeelGoodData(searchChannel=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1196380h85(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    public /* synthetic */ C1196380h85(String str, int i) {
        this((i & 1) != 0 ? null : str, (String) null);
    }
}

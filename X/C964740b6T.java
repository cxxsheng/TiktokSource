package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964740b6T {

    @SerializedName("use_new_text")
    public final boolean LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964740b6T)) {
            return false;
        }
        C964740b6T c964740b6T = (C964740b6T) obj;
        return this.LIZ == c964740b6T.LIZ && Intrinsics.areEqual(this.LIZIZ, c964740b6T.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964740b6T.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentShareCollectionUi(useNewText=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", description=");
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

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C964740b6T() {
        this(false, null, null);
    }

    public C964740b6T(boolean z, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B21, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B21 {

    @SerializedName("top_data")
    public final C276950AmY LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("sub_title")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0B21)) {
            return false;
        }
        C0B21 c0b21 = (C0B21) obj;
        return Intrinsics.areEqual(this.LIZ, c0b21.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0b21.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0b21.LIZJ);
    }

    public final int hashCode() {
        C276950AmY c276950AmY = this.LIZ;
        int iHashCode = (c276950AmY == null ? 0 : c276950AmY.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedInnerCardData(topData=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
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

    public final C276950AmY LIZJ() {
        return this.LIZ;
    }

    public C0B21() {
        this(null, null, null);
    }

    public C0B21(C276950AmY c276950AmY, String str, String str2) {
        this.LIZ = c276950AmY;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}

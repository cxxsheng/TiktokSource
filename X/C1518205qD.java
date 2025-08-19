package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05qD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1518205qD {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("button_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1518205qD)) {
            return false;
        }
        C1518205qD c1518205qD = (C1518205qD) obj;
        return Intrinsics.areEqual(this.LIZ, c1518205qD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1518205qD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1518205qD.LIZJ);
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
        sb.append("CraftsmanScanRedirectAlertInfo(title=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", buttonText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1518205qD() {
        this(null, null, null);
    }

    public C1518205qD(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

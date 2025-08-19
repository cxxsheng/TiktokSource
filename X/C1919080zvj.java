package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919080zvj {

    @SerializedName("top_image_url")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("subtitle")
    public final String LIZJ;

    @SerializedName("submit_button")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919080zvj)) {
            return false;
        }
        C1919080zvj c1919080zvj = (C1919080zvj) obj;
        return Intrinsics.areEqual(this.LIZ, c1919080zvj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919080zvj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919080zvj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1919080zvj.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantGuideConfig(headerImageUrl=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subtitle=");
        sb.append(this.LIZJ);
        sb.append(", submitButton=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1919080zvj() {
        this(null, null, null, null);
    }

    public C1919080zvj(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}

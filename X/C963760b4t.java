package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963760b4t {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("text_right")
    public final String LIZIZ;

    @SerializedName("bottom_hint")
    public final String LIZJ;

    @SerializedName("bottom_tip_area_force_show")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963760b4t)) {
            return false;
        }
        C963760b4t c963760b4t = (C963760b4t) obj;
        return Intrinsics.areEqual(this.LIZ, c963760b4t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963760b4t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963760b4t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c963760b4t.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseItemInfo(title=");
        sb.append(this.LIZ);
        sb.append(", textRight=");
        sb.append(this.LIZIZ);
        sb.append(", bottomHint=");
        sb.append(this.LIZJ);
        sb.append(", bottomHintAreaForceShow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C963760b4t() {
        this(null, null, null, Boolean.FALSE);
    }

    public C963760b4t(String str, String str2, String str3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
    }
}

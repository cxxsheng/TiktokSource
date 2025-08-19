package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADG {

    @SerializedName("pic_url")
    public final String LIZ;

    @SerializedName("background_url")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C0ADE LIZJ;

    @SerializedName("sub_title")
    public final C0ADE LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADG)) {
            return false;
        }
        C0ADG c0adg = (C0ADG) obj;
        return Intrinsics.areEqual(this.LIZ, c0adg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0adg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0adg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0adg.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0ADE c0ade = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0ade == null ? 0 : c0ade.hashCode())) * 31;
        C0ADE c0ade2 = this.LIZLLL;
        return iHashCode3 + (c0ade2 != null ? c0ade2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RectangleInfo(picUrl=");
        sb.append(this.LIZ);
        sb.append(", backgroundUrl=");
        sb.append(this.LIZIZ);
        sb.append(", rectangleTitle=");
        sb.append(this.LIZJ);
        sb.append(", rectangleSubTitle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ADG() {
        this(null, null, null, null);
    }

    public C0ADG(String str, String str2, C0ADE c0ade, C0ADE c0ade2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c0ade;
        this.LIZLLL = c0ade2;
    }
}

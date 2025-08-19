package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21423318lw {

    @SerializedName("img")
    public final UrlStruct LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("intro")
    public final String LIZJ;

    @SerializedName("button_text")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21423318lw)) {
            return false;
        }
        C21423318lw c21423318lw = (C21423318lw) obj;
        return Intrinsics.areEqual(this.LIZ, c21423318lw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21423318lw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21423318lw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21423318lw.LIZLLL) && Intrinsics.areEqual(this.LJ, c21423318lw.LJ);
    }

    public final int hashCode() {
        UrlStruct urlStruct = this.LIZ;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Popup(img=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", intro=");
        sb.append(this.LIZJ);
        sb.append(", buttonText=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final UrlStruct LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C21423318lw() {
        this(null, null, null, null, null);
    }

    public C21423318lw(UrlStruct urlStruct, String str, String str2, String str3, String str4) {
        this.LIZ = urlStruct;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}

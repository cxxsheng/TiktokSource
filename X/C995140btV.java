package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0btV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995140btV extends C995320btn {

    @SerializedName("action")
    public final String LIZIZ;

    @SerializedName("style")
    public final String LIZJ;

    @SerializedName("nearby_dialog_open_session_id")
    public final String LIZLLL;

    @SerializedName("will_to_bottom_banner")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C995140btV)) {
            return false;
        }
        C995140btV c995140btV = (C995140btV) obj;
        return Intrinsics.areEqual(this.LIZIZ, c995140btV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c995140btV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c995140btV.LIZLLL) && Intrinsics.areEqual(this.LJ, c995140btV.LJ);
    }

    public final int hashCode() {
        String str = this.LIZIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogCloseModel(action=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", sessionId=");
        sb.append(this.LIZLLL);
        sb.append(", willToBottomBanner=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public C995140btV() {
        this(null, null, null, null);
    }

    public C995140btV(String str, String str2, String str3, Boolean bool) {
        super(str3);
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = bool;
    }
}

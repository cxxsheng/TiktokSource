package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0imr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260100imr {

    @SerializedName("kefu_ticket_id_signed")
    public final String LIZ;

    @SerializedName("alog_uploaded")
    public final Boolean LIZIZ;

    @SerializedName("settings_uploaded")
    public final Boolean LIZJ;

    @SerializedName("extra_data")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1260100imr)) {
            return false;
        }
        C1260100imr c1260100imr = (C1260100imr) obj;
        return Intrinsics.areEqual(this.LIZ, c1260100imr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1260100imr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1260100imr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1260100imr.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackUploadParams(ticket=");
        sb.append(this.LIZ);
        sb.append(", alogUploaded=");
        sb.append(this.LIZIZ);
        sb.append(", settingsUploaded=");
        sb.append(this.LIZJ);
        sb.append(", extraData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1260100imr(String ticket, Boolean bool, Boolean bool2, String str) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        this.LIZ = ticket;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = str;
    }
}

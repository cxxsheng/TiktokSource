package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865830yXq {

    @SerializedName("is_open")
    public final int LIZ;

    @SerializedName("im_unread_share_video_feed_quick_reply_dismiss")
    public final int LIZIZ;

    @SerializedName("enable_smart_emoji")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1865830yXq) {
            return CheckNpe.checkEqual(((C1865830yXq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnReadConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1865830yXq() {
        this(0, 0, 0);
    }

    public C1865830yXq(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}

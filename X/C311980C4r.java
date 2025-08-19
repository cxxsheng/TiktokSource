package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311980C4r {

    @SerializedName("msg_id")
    public final Long LIZ;

    @SerializedName("user")
    public final IBaseUser LIZIZ;

    @SerializedName("item_id")
    public final Long LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("item_type")
    public final Long LJ;

    @SerializedName("display_text")
    public final IText LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C311980C4r)) {
            return false;
        }
        C311980C4r c311980C4r = (C311980C4r) obj;
        return Intrinsics.areEqual(this.LIZ, c311980C4r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c311980C4r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c311980C4r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c311980C4r.LIZLLL) && Intrinsics.areEqual(this.LJ, c311980C4r.LJ) && Intrinsics.areEqual(this.LJFF, c311980C4r.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        IBaseUser iBaseUser = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iBaseUser == null ? 0 : iBaseUser.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        IText iText = this.LJFF;
        return iHashCode5 + (iText != null ? iText.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoShareResponse(msgId=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", itemId=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", itemType=");
        sb.append(this.LJ);
        sb.append(", displayText=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IText LIZ() {
        return this.LJFF;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LJ;
    }

    public final Long LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final IBaseUser LJFF() {
        return this.LIZIZ;
    }

    public C311980C4r() {
        this(null, null, null, null, null, null);
    }

    public C311980C4r(Long l, IBaseUser iBaseUser, Long l2, String str, Long l3, IText iText) {
        this.LIZ = l;
        this.LIZIZ = iBaseUser;
        this.LIZJ = l2;
        this.LIZLLL = str;
        this.LJ = l3;
        this.LJFF = iText;
    }
}

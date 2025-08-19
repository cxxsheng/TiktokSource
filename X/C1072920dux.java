package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072920dux {

    @SerializedName("aweme")
    public final Aweme LIZ;

    @SerializedName("user")
    public final User LIZIZ;

    @SerializedName("type")
    public final Integer LIZJ;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public final Comment LIZLLL;

    @SerializedName("reply_status")
    public Integer LJ;

    @SerializedName("show_comment")
    public final Boolean LJFF;

    @SerializedName("ban_emoji")
    public final Boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1072920dux)) {
            return false;
        }
        C1072920dux c1072920dux = (C1072920dux) obj;
        return Intrinsics.areEqual(this.LIZ, c1072920dux.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1072920dux.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1072920dux.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1072920dux.LIZLLL) && Intrinsics.areEqual(this.LJ, c1072920dux.LJ) && Intrinsics.areEqual(this.LJFF, c1072920dux.LJFF) && Intrinsics.areEqual(this.LJI, c1072920dux.LJI) && this.LJII == c1072920dux.LJII && this.LJIIIIZZ == c1072920dux.LJIIIIZZ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        User user = this.LIZIZ;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Comment comment = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (comment == null ? 0 : comment.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        return ((((iHashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionFeedItem(aweme=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", comments=");
        sb.append(this.LIZLLL);
        sb.append(", replyStatus=");
        sb.append(this.LJ);
        sb.append(", showComment=");
        sb.append(this.LJFF);
        sb.append(", banEmoji=");
        sb.append(this.LJI);
        sb.append(", shouldShowEmoji=");
        sb.append(this.LJII);
        sb.append(", feedType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJI;
    }

    public final Comment LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final User LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        Integer num = this.LJ;
        if (num != null && num.intValue() == 0) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        Integer num = this.LIZJ;
        if (num != null && num.intValue() == 4) {
            return true;
        }
        return false;
    }

    public C1072920dux() {
        this(null, null, 1, null, 0, Boolean.TRUE, Boolean.FALSE, true, 0);
    }

    public final boolean LJIIIIZZ() {
        String cid;
        Comment commentLIZ;
        Comment commentLIZ2;
        Integer num = this.LIZJ;
        if (num != null && num.intValue() == 2) {
            Comment comment = this.LIZLLL;
            String text = null;
            if (comment != null && (commentLIZ2 = C1072850duq.LIZ(comment)) != null) {
                cid = commentLIZ2.getCid();
            } else {
                cid = null;
            }
            if (!TextUtils.isEmpty(cid)) {
                Comment comment2 = this.LIZLLL;
                if (comment2 != null && (commentLIZ = C1072850duq.LIZ(comment2)) != null) {
                    text = commentLIZ.getText();
                }
                if (!TextUtils.isEmpty(text)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIZ(Integer num) {
        this.LJ = num;
    }

    public C1072920dux(Aweme aweme, User user, Integer num, Comment comment, Integer num2, Boolean bool, Boolean bool2, boolean z, int i) {
        this.LIZ = aweme;
        this.LIZIZ = user;
        this.LIZJ = num;
        this.LIZLLL = comment;
        this.LJ = num2;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = z;
        this.LJIIIIZZ = i;
    }
}

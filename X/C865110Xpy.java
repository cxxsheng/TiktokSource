package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0Xpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865110Xpy {

    @SerializedName("deepqa_type")
    public String LIZ;

    @SerializedName("ui_config")
    public C865090Xpw LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public C863700Xnh LIZJ;

    @SerializedName("short_answer")
    public String LIZLLL;

    @SerializedName("aweme_info")
    public Aweme LJ;

    @SerializedName("comment_list")
    public List<? extends Comment> LJFF;

    public final Aweme LIZ() {
        return this.LJ;
    }

    public final List<Comment> LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final C863700Xnh LJ() {
        return this.LIZJ;
    }

    public final C865090Xpw LJFF() {
        return this.LIZIZ;
    }
}

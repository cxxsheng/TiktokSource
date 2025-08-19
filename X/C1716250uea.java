package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0uea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716250uea {

    @SerializedName("type")
    public Integer LIZ = 0;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("avatar_decoration")
    public UrlModel LIZJ;

    @SerializedName("sub_title")
    public String LIZLLL;

    @SerializedName("wish_text")
    public List<String> LJ;

    @SerializedName("wish_sticker")
    public List<? extends Emoji> LJFF;

    @SerializedName("milestone_info_icon")
    public UrlModel LJI;

    @SerializedName("milestone_info_text")
    public String LJII;

    @SerializedName("milestone_type")
    public Integer LJIIIIZZ;

    public final UrlModel LIZ() {
        return this.LIZJ;
    }

    public final UrlModel LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LIZ;
    }

    public final List<String> LJI() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type ");
        sb.append(this.LIZ);
        sb.append("  title ");
        sb.append(this.LIZIZ);
        sb.append("  subTitle ");
        sb.append(this.LIZLLL);
        sb.append(" wishTexts ");
        sb.append(this.LJ);
        sb.append(" wishEmojis ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }
}

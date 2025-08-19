package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0hLN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204620hLN {

    @SerializedName("conversation_id")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    @SerializedName("search_id")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZLLL;

    @SerializedName("message_create_time")
    public final Long LJ;

    @SerializedName("answer_exist")
    public final String LJFF;

    @SerializedName("content_source")
    public final Integer LJI;

    @SerializedName("image_info")
    public final UrlModel LJII;

    @SerializedName("video_info")
    public final UrlModel LJIIIIZZ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final UrlModel LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJ() {
        Integer num = this.LJI;
        if (num != null && num.intValue() == 8) {
            return true;
        }
        return false;
    }
}

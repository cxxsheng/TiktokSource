package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0dvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073510dvu {

    @SerializedName("aweme_info")
    public Aweme LIZ;

    @SerializedName("card_style")
    public Integer LIZIZ = -1;

    @SerializedName("parent_id")
    public String LIZJ;

    @SerializedName("parent_word")
    public String LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJ;

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }
}

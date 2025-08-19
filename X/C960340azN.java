package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0azN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960340azN {

    @SerializedName("id")
    public String LIZ = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("type")
    public Integer LIZJ;

    @SerializedName("schema")
    public String LIZLLL;

    @SerializedName("cover")
    public UrlModel LJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJFF;

    @SerializedName("status")
    public int LJI;

    public final UrlModel LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }
}

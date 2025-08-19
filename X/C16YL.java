package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.16YL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YL {

    @SerializedName("id")
    public String LIZ = "";

    @SerializedName("type")
    public Integer LIZIZ = Integer.valueOf(AnchorBusinessType.NO_TYPE.getTYPE());

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL = "";

    @SerializedName("icon")
    public final UrlModel LJ;

    public final UrlModel LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }
}

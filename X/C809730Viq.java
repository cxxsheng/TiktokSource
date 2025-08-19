package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0Viq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809730Viq {

    @SerializedName("user_infos")
    public final List<SwitchUserInfo> LIZ;

    @SerializedName("error_code")
    public final int LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZJ = "";

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final List<SwitchUserInfo> LIZJ() {
        return this.LIZ;
    }
}

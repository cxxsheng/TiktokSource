package X;

import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.13El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20019213El {

    @SerializedName("gift_buff_info")
    public IGiftBuffInfo LIZ;

    @SerializedName("log_extra")
    public Map<String, String> LIZJ;

    @SerializedName("gift_position")
    public int LJ;

    @SerializedName("tab_position")
    public int LJFF;

    @SerializedName("select_position")
    public int LIZIZ = -1;

    @SerializedName("gift_id")
    public long LIZLLL = 0;

    public final IGiftBuffInfo LIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZJ;
    }
}

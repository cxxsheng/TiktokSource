package X;

import com.bytedance.android.livesdk.gift.model.GiftPanelUserExtraInfo;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0suY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649270suY {

    @SerializedName("id_str")
    public String LIZ;

    @SerializedName("nickname")
    public String LIZIZ;

    @SerializedName("avatar_url")
    public String LIZJ;

    @SerializedName("group_extra_info")
    public GiftPanelUserExtraInfo LIZLLL;

    public final void LIZ(String str) {
        this.LIZJ = str;
    }

    public final void LIZIZ(GiftPanelUserExtraInfo giftPanelUserExtraInfo) {
        this.LIZLLL = giftPanelUserExtraInfo;
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }
}

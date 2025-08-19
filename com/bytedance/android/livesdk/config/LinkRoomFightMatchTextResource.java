package com.bytedance.android.livesdk.config;

import X.C1621630sBy;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes16.dex */
public final class LinkRoomFightMatchTextResource {

    @SerializedName("reserve")
    public String LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119fb0);

    @SerializedName("cancel_reserve")
    public String LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119faf);

    @SerializedName("match")
    public String LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f119fad);

    @SerializedName("cancel_match")
    public String LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f119fac);

    public final String getMatchBtnText() {
        return this.LIZJ;
    }

    public final String getMatchCancelBtnText() {
        return this.LIZLLL;
    }

    public final String getReserveBtnText() {
        return this.LIZ;
    }

    public final String getReserveCancelBtnText() {
        return this.LIZIZ;
    }
}

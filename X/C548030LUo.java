package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlusPanelAvailableStatus;

/* renamed from: X.0LUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548030LUo {

    @SerializedName("status")
    public final Integer LIZ;

    @SerializedName("tips")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        Integer num = this.LIZ;
        int status = PlusPanelAvailableStatus.Available.getStatus();
        if (num != null && num.intValue() == status) {
            return true;
        }
        return false;
    }
}

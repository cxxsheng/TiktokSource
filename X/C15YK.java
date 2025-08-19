package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.15YK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YK extends ECApiData {

    @SerializedName("promotion_id")
    public final String a;

    @SerializedName("popup_info")
    public final ECV2PopupInfo b;

    public final ECV2PopupInfo getPopupInfo() {
        return this.b;
    }
}

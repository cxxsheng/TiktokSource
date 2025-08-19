package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.09hG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2481909hG extends BaseLiveMessage {

    @SerializedName("new_count")
    public long a;

    @SerializedName("popup_url")
    public String b;

    public C2481909hG() {
        this.type = MessageType.DRIVE_GIFT_MESSAGE;
    }
}

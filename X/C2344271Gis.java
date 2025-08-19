package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1Gis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344271Gis {

    @SerializedName("msg_id")
    public String LIZ;

    @SerializedName("target_room_id")
    public String LIZIZ;

    @SerializedName("is_from_virtual_channel")
    public boolean LIZJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public Object LIZLLL;

    public final void LIZ(Object obj) {
        this.LIZLLL = obj;
    }

    public final void LIZIZ(boolean z) {
        this.LIZJ = z;
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }
}

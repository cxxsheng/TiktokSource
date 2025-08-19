package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.api.room.Tag")
/* renamed from: X.0AGC, reason: invalid class name */
/* loaded from: classes51.dex */
public class C0AGC {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZIZ == 2) {
            return true;
        }
        return false;
    }
}

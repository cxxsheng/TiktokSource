package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.Message")
/* renamed from: X.0A1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260270A1u {

    @SerializedName("method")
    public String LIZ;

    @SerializedName("payload")
    public byte[] LIZIZ;

    @SerializedName("msg_id")
    public long LIZJ;

    @SerializedName("msg_type")
    public int LIZLLL;

    @SerializedName("offset")
    public long LJ;

    @SerializedName("message_extra")
    public Map<String, String> LJFF;

    public final String LIZ() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }
}

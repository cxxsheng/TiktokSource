package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.Quiz")
/* renamed from: X.09bM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2445309bM {

    @SerializedName("countdown_time")
    public long LJ;

    @SerializedName("quiz_id")
    public String LIZ = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ = "";

    @SerializedName("options")
    public String LIZJ = "";

    @SerializedName("quiz_status")
    public int LIZLLL = -1;

    @SerializedName("win_option")
    public long LJFF = -1;

    @SerializedName("bet_option")
    public long LJI = -1;

    @SerializedName("gain")
    public String LJII = "";

    @SerializedName("template_id")
    public String LJIIIIZZ = "";

    @SerializedName("absolute_end_time")
    public long LJIIIZ = -1;
}

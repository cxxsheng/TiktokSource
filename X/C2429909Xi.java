package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.AllQuizInfo")
/* renamed from: X.09Xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2429909Xi {

    @SerializedName("id")
    public long LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ = "";

    @SerializedName("startTime")
    public long LIZJ;

    @SerializedName("duration")
    public long LIZLLL;

    @SerializedName("status")
    public long LJ;
}

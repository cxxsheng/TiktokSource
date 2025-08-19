package X;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.RoomActivityTag")
/* renamed from: X.0AGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263970AGa {

    @IgnoreProtoFieldCheck
    @SerializedName(alternate = {"activity_type"}, value = "type")
    public int LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("url")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZLLL;
}

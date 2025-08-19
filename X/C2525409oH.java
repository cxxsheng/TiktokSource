package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

@ProtoMessage("webcast.im.InteractOpenDevelopMessage")
/* renamed from: X.09oH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2525409oH extends BaseLiveMessage {

    @SerializedName("game_id")
    public long a;

    @SerializedName("develop")
    public int b = -1;

    @SerializedName(Constants.APP_ID)
    public String c = "";

    @SerializedName("sign")
    public String d = "";

    @SerializedName("app_kind")
    public Long e = -1L;

    public C2525409oH() {
        this.type = MessageType.INTERACT_OPEN_DEVELOP_MESSAGE;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractOpenDevelopMessage{gameId=");
        sb.append(this.a);
        sb.append(", develop=");
        sb.append(this.b);
        sb.append(", appId='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", sign='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", appKind=");
        sb.append(this.e);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

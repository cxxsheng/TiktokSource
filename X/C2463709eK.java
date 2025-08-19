package X;

import com.bytedance.android.live.base.model.message.IGameCPUserDownloadMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GameCPUserDownloadMessage")
/* renamed from: X.09eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463709eK extends BaseLiveMessage implements IGameCPUserDownloadMessage {

    @SerializedName("user_nick_name")
    public String a;

    @SerializedName("user_download_count")
    public long b;

    @SerializedName("user_download_content")
    public String c;

    @SerializedName("download_game_name")
    public String d;

    @SerializedName("type")
    public int e;

    @Override // com.bytedance.android.live.base.model.message.IGameCPUserDownloadMessage
    public final String getDownloadContent() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IGameCPUserDownloadMessage
    public final long getDownloadCount() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.IGameCPUserDownloadMessage
    public final int getFromType() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.message.IGameCPUserDownloadMessage
    public final String getGameName() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.message.IGameCPUserDownloadMessage
    public final String getUserNickName() {
        return this.a;
    }

    public C2463709eK() {
        this.type = MessageType.GAME_CP_USER_DOWNLOAD_MESSAGE;
    }
}

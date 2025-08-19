package X;

import com.bytedance.android.gamecp.host_api.model.introducecard.GamePromoteInfo;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GameCPBaseMessage")
/* renamed from: X.09g9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475009g9 extends AbstractC2572609vt {

    @SerializedName("show_info")
    public GamePromoteInfo a;

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return 6001;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public final ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_GAME_PROMOTE;
    }
}

package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BattleModeMessage")
/* renamed from: X.09ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2465309ea extends BaseLiveMessage {

    @SerializedName("mode")
    public int a;

    @SerializedName("now")
    public long b;

    public C2465309ea() {
        this.type = MessageType.BATTLE_MODE;
    }
}

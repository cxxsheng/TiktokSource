package X;

import O.O;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomChallengeMessage")
/* renamed from: X.09wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2575609wN extends BaseLiveMessage {

    @SerializedName("challenge_info")
    public String a;

    @SerializedName("toast_content")
    public String b;

    public final String LJIILLIIL() {
        return this.b;
    }

    public final String getLiveHashTagJsonStr() {
        return this.a;
    }

    public C2575609wN() {
        this.type = MessageType.ROOM_CHALLENGE_MESSAGE;
    }

    public final C300580BjZ LJIILJJIL() {
        try {
            return (C300580BjZ) GsonHelper.get().fromJson(this.a, C300580BjZ.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mes.mo.roo33", "glivhastagi", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("hash_tag_info", O.C("gson hash tag failure, json: ", this.a, ", error: ", e.toString()));
            return null;
        }
    }
}

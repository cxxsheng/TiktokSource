package X;

import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.message.model.OpenGameAudienceMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0o91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466040o91 implements InterfaceC1466170o9E<C1466130o9A>, OnMessageListener {
    public final IMessageManager a;
    public InterfaceC1466190o9G b;

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        this.a.removeMessageListener(this);
    }

    public C1466040o91(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.a = messageManager;
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.b = queue;
        this.a.addMessageListener(MessageType.OPEN_GAME_AUDIENCE_MESSAGE.getIntType(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        if ((message instanceof OpenGameAudienceMessage) && (str = ((OpenGameAudienceMessage) message).c) != null) {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
                String string = JSONObjectProtectorUtils.getString(rawSeiJsonObject, Constants.APP_ID);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                long j = JSONObjectProtectorUtils.getLong(rawSeiJsonObject, "room_id");
                long j2 = JSONObjectProtectorUtils.getLong(rawSeiJsonObject, "conn_id");
                InterfaceC1466190o9G interfaceC1466190o9G = this.b;
                if (interfaceC1466190o9G != null) {
                    interfaceC1466190o9G.LIZ(new C1466130o9A(j, string, j2, ((OpenGameAudienceMessage) message).b));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.mes.aud52", "ome", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}

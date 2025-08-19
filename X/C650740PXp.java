package X;

import com.bytedance.android.live.base.model.message.ISyncStreamInfoMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650740PXp extends AbstractC650700PXl implements IStreamMessageListener {
    public boolean b;
    public final InterfaceC1698806eF<Integer> c;

    public final void LIZIZ() {
        C0C7H.LJIIJ().LJIIIZ(this.c);
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageListener
    public final void onConsumeMessage(IStreamMessage iStreamMessage) throws JSONException {
        ISyncStreamInfoMessage iSyncStreamInfoMessage;
        String info;
        if (!this.b && (iStreamMessage instanceof ISyncStreamInfoMessage) && (iSyncStreamInfoMessage = (ISyncStreamInfoMessage) iStreamMessage) != null && (info = iSyncStreamInfoMessage.getInfo()) != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(iSyncStreamInfoMessage.getKey(), new JSONObject(info));
                LIZ(1, info, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.ut.ims21", "ocon15me", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("IMStreamInfoCatcher", "to jsonObject fail");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C650740PXp(DataCenter mDataCenter, C650710PXm processor) {
        super(processor);
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.c = new InterfaceC1698806eF() { // from class: X.0PXq
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                boolean z;
                Integer num = (Integer) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update link state: ");
                sb.append(num);
                ALogger.i("IMStreamInfoCatcher", StringBuilderCache.release(sb));
                C650740PXp c650740PXp = this.a;
                if (num != null && num.intValue() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                c650740PXp.b = z;
            }
        };
        MessageStreamManager messageStreamManager = (MessageStreamManager) mDataCenter.get("data_stream_message_manager");
        if (messageStreamManager != null) {
            messageStreamManager.addMessageListener(MessageType.STREAM_SYNC_MESSAGE.getWsMethod(), this);
        }
        C0C7H.LJIIJ().LJI(this.c);
    }
}

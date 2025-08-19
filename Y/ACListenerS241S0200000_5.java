package Y;

import X.C0C57;
import X.InterfaceC1419010mvA;
import android.content.DialogInterface;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.broadcast.widget.LiveMultiCameraServiceWidget;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContentKt;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.CameraDirectorNotifyMessage;
import com.bytedance.android.livesdkapi.depend.message.DeviceViewMessage;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ACListenerS241S0200000_5 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS241S0200000_5(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$0(ACListenerS241S0200000_5 aCListenerS241S0200000_5, DialogInterface dialogInterface, int i) {
        Long viewId;
        LiveMultiCameraServiceWidget liveMultiCameraServiceWidget = (LiveMultiCameraServiceWidget) aCListenerS241S0200000_5.l0;
        DeviceViewMessage subDeviceView = ((CameraDirectorNotifyMessage) aCListenerS241S0200000_5.l1).getSubDeviceView();
        if (subDeviceView != null) {
            viewId = subDeviceView.getViewId();
        } else {
            viewId = null;
        }
        liveMultiCameraServiceWidget.Ig(viewId);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS241S0200000_5 aCListenerS241S0200000_5, DialogInterface dialogInterface, int i) {
        final long fromRoomId;
        final String fromUserId;
        final C0C57 c0c57 = (C0C57) aCListenerS241S0200000_5.l0;
        ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) aCListenerS241S0200000_5.l1;
        c0c57.getClass();
        dialogInterface.dismiss();
        if (iLinkerMessageBridge.getLinkerConfirmUnsilenceContent() != null) {
            fromRoomId = iLinkerMessageBridge.getLinkerConfirmUnsilenceContent().getFromRoomId();
        } else {
            fromRoomId = 0;
        }
        if (iLinkerMessageBridge.getLinkerConfirmUnsilenceContent() != null) {
            fromUserId = LinkerConfirmUnsilenceContentKt.getFromUserId(iLinkerMessageBridge.getLinkerConfirmUnsilenceContent());
        } else {
            fromUserId = "";
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1419010mvA interfaceC1419010mvA = (InterfaceC1419010mvA) ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).rejectUnsilence(fromRoomId, KtExtFunsKt.parseLong(fromUserId), fromUserId).as(c0c57.autoDisposeWithTransformer());
        final String str = fromUserId;
        final long j = fromRoomId;
        interfaceC1419010mvA.LIZJ(new Consumer() { // from class: X.0AZN
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws JSONException {
                String userId = str;
                long j2 = j;
                long j3 = jCurrentTimeMillis;
                ExtraResponse response = (ExtraResponse) obj;
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                Intrinsics.checkNotNullParameter(userId, "userId");
                Intrinsics.checkNotNullParameter(response, "response");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("user_id", userId);
                jSONObject.put("room_id", j2);
                TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.RejectUnsilenceApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j3), response.logId, jSONObject);
            }
        }, new Consumer() { // from class: X.0AZO
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws JSONException {
                C0C57 c0c572 = c0c57;
                String userId = fromUserId;
                long j2 = fromRoomId;
                long j3 = jCurrentTimeMillis;
                Throwable th = (Throwable) obj;
                c0c572.getClass();
                C0C57.LJJJJZ(th);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                Intrinsics.checkNotNullParameter(userId, "userId");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("user_id", userId);
                jSONObject.put("room_id", j2);
                TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.RejectUnsilenceApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j3), th, jSONObject);
            }
        });
    }
}

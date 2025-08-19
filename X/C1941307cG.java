package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.message.model.IProjectDModifyH5Message;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import org.json.JSONObject;

/* renamed from: X.07cG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1941307cG extends WidgetPresenter<InterfaceC1941507cI> implements OnMessageListener {
    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1941507cI interfaceC1941507cI) {
        super.attachView((C1941307cG) interfaceC1941507cI);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.DOUYIN_OFFICIAL_TASK_INFO.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.D_H5_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (getViewInterface() != 0 && iMessage != null) {
            if (iMessage instanceof C1941407cH) {
                C1941407cH c1941407cH = (C1941407cH) iMessage;
                ((InterfaceC1941507cI) getViewInterface()).RN(c1941407cH.b);
                if (!TextUtils.isEmpty(c1941407cH.a)) {
                    C1440650nU4 c1440650nU4 = new C1440650nU4(c1941407cH.a);
                    c1440650nU4.LIZIZ("award_type", 0);
                    c1440650nU4.LIZLLL("count", null);
                    c1440650nU4.LIZLLL("fallback_context", c1941407cH.c);
                    c1440650nU4.LIZJ("task_id", 0L);
                    ((InterfaceC1941507cI) getViewInterface()).oH(c1440650nU4.LJ());
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIILL(jSONObject, "dtask_info", FastJSONObject.anyToJSONObject(GsonHelper.get(), c1941407cH));
                    C936910aNa.LJIIIIZZ("ttlive_dtask_info_receive", 1, jSONObject);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.off4.tas31.dou40", "ome", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            if (iMessage instanceof IProjectDModifyH5Message) {
                ((InterfaceC1941507cI) getViewInterface()).dx0(((IProjectDModifyH5Message) iMessage).getMTopLeftUrl());
            }
        }
    }
}

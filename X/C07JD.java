package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07JD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07JD extends WidgetPresenter<C07JF> implements OnMessageListener {
    public C07JC c;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        IReplayMessageManager iReplayMessageManager;
        super.detachView();
        C07JC c07jc = this.c;
        if (c07jc != null) {
            IMessageManager iMessageManager = this.mMessageManager;
            if ((iMessageManager instanceof IReplayMessageManager) && (iReplayMessageManager = (IReplayMessageManager) iMessageManager) != null) {
                iReplayMessageManager.removeReplayMessageListener(c07jc);
            }
            this.c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0638, X.07JC] */
    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C07JF c07jf) {
        IReplayMessageManager iReplayMessageManager;
        super.attachView((C07JD) c07jf);
        final HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(MessageType.COMMON_POPUP_MESSAGE.getIntType()));
        final HashSet hashSet2 = new HashSet();
        final C1916907Wa c1916907Wa = new C1916907Wa(0);
        ?? r3 = new AnonymousClass0638(hashSet, hashSet2, c1916907Wa) { // from class: X.07JC
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) throws JSONException {
                this.d.onMessage(iMessage);
            }
        };
        this.c = r3;
        IMessageManager iMessageManager = this.mMessageManager;
        if ((iMessageManager instanceof IReplayMessageManager) && (iReplayMessageManager = (IReplayMessageManager) iMessageManager) != 0) {
            iReplayMessageManager.LJI(r3);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        boolean zBooleanValue;
        if (getViewInterface() != 0 && iMessage != null && (iMessage instanceof C2463209eF)) {
            C2463209eF c2463209eF = (C2463209eF) iMessage;
            boolean z = c2463209eF.b;
            DataCenter dataCenter = this.mDataCenter;
            if (dataCenter != null) {
                zBooleanValue = ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (!TextUtils.isEmpty(c2463209eF.a) && getViewInterface() != 0) {
                if (!z && zBooleanValue) {
                    return;
                }
                C936910aNa.LJIIIIZZ("ttlive_show_common_dialog", 0, new JSONObject());
                ((C07JF) getViewInterface()).u3(c2463209eF.a);
                try {
                    ALogger.d("COMMON_POPUP_DIALOG_SHOW", c2463209eF.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.com378.com379", "ome", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}

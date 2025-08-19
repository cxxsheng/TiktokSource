package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.ChannelInfo;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.push.frontier.FrontierPushAdapter;
import com.bytedance.push.frontier.FrontierStrategy;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* renamed from: X.0Hd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449430Hd4 implements OnMessageReceiveListener {
    public static volatile C449430Hd4 LJFF;
    public final AtomicReference<InterfaceC449160Hcd> LIZ = new AtomicReference<>();
    public final Context LIZIZ;
    public FrontierStrategy LIZJ;
    public String LIZLLL;
    public boolean LJ;

    @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
    public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
    }

    public C449430Hd4(Context context) {
        this.LIZIZ = context;
        new AtomicBoolean(false);
        this.LJ = false;
        this.LIZLLL = "";
    }

    public static C449430Hd4 LIZ(Context context) {
        if (LJFF == null) {
            synchronized (C449430Hd4.class) {
                if (LJFF == null) {
                    LJFF = new C449430Hd4(context);
                }
            }
        }
        return LJFF;
    }

    public final void LIZIZ(String str) {
        ChannelInfo channelInfoLIZJ;
        if (!TextUtils.equals(this.LIZLLL, str)) {
            this.LIZLLL = str;
            if (this.LIZ.get() != null && (this.LIZ.get() instanceof C449470Hd8)) {
                C449470Hd8 c449470Hd8 = (C449470Hd8) this.LIZ.get();
                if (!TextUtils.equals(c449470Hd8.LIZLLL, str)) {
                    c449470Hd8.LIZLLL = str;
                    if (c449470Hd8.LIZJ != null && (channelInfoLIZJ = c449470Hd8.LIZJ(c449470Hd8.LIZ)) != null) {
                        c449470Hd8.LIZJ.onParamChanged(channelInfoLIZJ);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
    public final void onReceiveMsg(WsChannelMsg wsChannelMsg) {
        if (wsChannelMsg != null && this.LJ) {
            if ((this.LIZJ == FrontierStrategy.STRATEGY_USE_HOST || wsChannelMsg.getChannelId() == 10006) && 1777 == wsChannelMsg.getService() && 1777 == wsChannelMsg.getMethod()) {
                try {
                    String str = new String(wsChannelMsg.getPayload());
                    C0HZA.LJI("", "received message:".concat(str));
                    ((PushMsgHandler) C0HZ3.LJIJ()).LIZLLL(FrontierPushAdapter.getFrontierPush(), str, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.fro.FrontierPush", "orec1ms", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}

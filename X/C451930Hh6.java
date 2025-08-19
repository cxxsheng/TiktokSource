package X;

import android.content.Context;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.sync.SyncSDK;
import com.bytedance.sync.interfaze.ISyncClient;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0Hh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451930Hh6 implements OnMessageReceiveListener {
    public static C451930Hh6 LIZLLL;
    public ISyncClient LIZ;
    public final Context LIZIZ;
    public volatile AtomicBoolean LIZJ = new AtomicBoolean(false);

    @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
    public final void onReceiveMsg(WsChannelMsg wsChannelMsg) {
        SyncSDK.onReceiveWsEvent(wsChannelMsg);
    }

    public C451930Hh6(Context context) {
        new AtomicBoolean(false);
        this.LIZIZ = context;
    }

    public static C451930Hh6 LIZ(Context context) {
        if (LIZLLL == null) {
            synchronized (C451930Hh6.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C451930Hh6(context);
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
    public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
        boolean z;
        AtomicBoolean atomicBoolean = this.LIZJ;
        if (connectEvent.connectionState == ConnectionState.CONNECTED) {
            z = true;
        } else {
            z = false;
        }
        atomicBoolean.set(z);
        throw null;
    }
}

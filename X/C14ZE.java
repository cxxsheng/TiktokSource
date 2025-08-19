package X;

import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.interfaze.IWsStatusChangedListener;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.14ZE, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14ZE implements IWsStatusChangedListener, C14T1 {
    public final List<C14ZF> a = new ArrayList();
    public final Configuration b;
    public ConnectEvent c;

    public C14ZE() {
        Configuration configurationConfig = ((C14TW) C0HKM.LIZ(C14TW.class)).config();
        this.b = configurationConfig;
        configurationConfig.LIZJ.registerOnWsStatusChangedListener(this);
    }

    @Override // X.C14T1
    public final boolean isConnect() {
        ConnectEvent connectEvent = this.c;
        if (connectEvent != null && connectEvent.connectionState == ConnectionState.CONNECTED) {
            return true;
        }
        return this.b.LIZJ.isConnect();
    }

    @Override // X.C14T1
    public final void LJLIL(C14ZF c14zf) {
        synchronized (this) {
            ((ArrayList) this.a).add(c14zf);
        }
    }

    @Override // X.C14T1
    public final void LJLJI(C14ZF c14zf) {
        synchronized (this) {
            ((ArrayList) this.a).remove(c14zf);
        }
    }

    @Override // com.bytedance.sync.interfaze.IWsStatusChangedListener
    public void onReceiveConnectEvent(ConnectEvent connectEvent) {
        boolean z;
        if (connectEvent != null && connectEvent.mChannelId == this.b.LJ) {
            ConnectEvent connectEvent2 = this.c;
            boolean z2 = true;
            if (connectEvent2 != null && connectEvent2.connectionState == ConnectionState.CONNECTED) {
                z = true;
            } else {
                z = false;
            }
            if (connectEvent.connectionState != ConnectionState.CONNECTED) {
                z2 = false;
            }
            this.c = connectEvent;
            if (z != z2) {
                synchronized (this) {
                    int size = ((ArrayList) this.a).size();
                    C14ZF[] c14zfArr = new C14ZF[size];
                    ((ArrayList) this.a).toArray(c14zfArr);
                    for (int i = 0; i < size; i++) {
                        c14zfArr[i].LJJIIZI(z2);
                    }
                }
            }
        }
    }
}

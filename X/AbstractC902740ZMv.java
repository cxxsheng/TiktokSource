package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0ZMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC902740ZMv extends AbstractC903970ZRo implements OnMessageListener, Observer<KVData> {
    public final DataCenter c;
    public IMessageManager d;

    public List<String> LJI() {
        return null;
    }

    public abstract List<Integer> LJII();

    public abstract void LJIIIIZZ(IMessage iMessage);

    @Override // X.C0ZS3, X.C0ZS4
    public final void reset() {
        super.reset();
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        super.startObserve();
        DataCenter dataCenter = this.c;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.d = iMessageManager;
        if (iMessageManager != null) {
            LJIIIZ(iMessageManager);
            return;
        }
        DataCenter dataCenter2 = this.c;
        if (dataCenter2 == null) {
            return;
        }
        dataCenter2.observe("data_message_manager", this);
    }

    public AbstractC902740ZMv(DataCenter dataCenter) {
        this.c = dataCenter;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null) {
            LJIIIIZZ(iMessage);
        }
    }

    public final void LJIIIZ(IMessageManager iMessageManager) {
        Iterator<T> it = LJII().iterator();
        while (it.hasNext()) {
            iMessageManager.addMessageListener(((Number) it.next()).intValue(), this);
        }
        List<String> listLJI = LJI();
        if (listLJI != null) {
            Iterator<T> it2 = listLJI.iterator();
            while (it2.hasNext()) {
                iMessageManager.addMessageListener((String) it2.next(), this);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IMessageManager iMessageManager;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1434292000 && key.equals("data_message_manager") && (iMessageManager = (IMessageManager) kVData.getData()) != null) {
            this.d = iMessageManager;
            LJIIIZ(iMessageManager);
        }
    }
}

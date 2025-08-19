package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ry3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1613000ry3 implements InterfaceC1613160ryJ<C1613040ry7>, OnMessageListener, Observer<KVData> {
    public final C1627510sLS a;
    public final DataCenter b;
    public final IRoom c;
    public InterfaceC1613050ry8<C1613040ry7> d;
    public final CompositeDisposable e;
    public IMessageManager f;
    public List<String> g;

    public void LIZLLL(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public void LJI() {
        this.g = null;
    }

    public List<String> LIZJ() {
        return this.g;
    }

    @Override // X.InterfaceC1613160ryJ
    public void reset() {
        this.d = null;
        this.e.clear();
        IMessageManager iMessageManager = this.f;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.b.removeObserver(this);
        LJI();
    }

    @Override // X.InterfaceC1613160ryJ
    public void LIZ() {
        DataCenter dataCenter = this.b;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.f = iMessageManager;
        if (iMessageManager != null) {
            List<String> listLIZJ = LIZJ();
            if (listLIZJ != null) {
                for (String str : listLIZJ) {
                    IMessageManager iMessageManager2 = this.f;
                    if (iMessageManager2 != null) {
                        iMessageManager2.addMessageListener(str, this);
                    }
                }
                return;
            }
            return;
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_message_manager", this);
        }
    }

    @Override // X.InterfaceC1613160ryJ
    public final void LIZIZ(C1613060ry9 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = callback;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null) {
            LIZLLL(iMessage);
        }
    }

    public final void LJ(C1613040ry7 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1613050ry8<C1613040ry7> interfaceC1613050ry8 = this.d;
        if (interfaceC1613050ry8 != null) {
            interfaceC1613050ry8.onChange(data);
        }
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public void onChanged(KVData kVData) {
        String key;
        IMessageManager iMessageManager;
        if (kVData == null || (key = kVData.getKey()) == null || key.hashCode() != -1434292000 || !key.equals("data_message_manager") || (iMessageManager = (IMessageManager) kVData.getData()) == null) {
            return;
        }
        this.f = iMessageManager;
        List<String> listLIZJ = LIZJ();
        if (listLIZJ != null) {
            for (String str : listLIZJ) {
                IMessageManager iMessageManager2 = this.f;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(str, this);
                }
            }
        }
    }

    public AbstractC1613000ry3(C1627510sLS c1627510sLS, DataCenter dataCenter, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = c1627510sLS;
        this.b = dataCenter;
        this.c = iRoom;
        this.e = new CompositeDisposable();
    }
}

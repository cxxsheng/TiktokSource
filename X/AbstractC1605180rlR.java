package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1605180rlR implements InterfaceC1604990rl8<C1605120rlL>, OnMessageListener, Observer<KVData> {
    public final DataCenter a;
    public final IRoom b;
    public final Context c;
    public InterfaceC1605130rlM<C1605120rlL> d;
    public final CompositeDisposable e;
    public IMessageManager f;
    public boolean g;

    public abstract List<String> LIZLLL();

    public abstract void LJ(IMessage iMessage);

    @Override // X.InterfaceC1604990rl8
    public final void reset() {
        this.d = null;
        this.e.clear();
        IMessageManager iMessageManager = this.f;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.InterfaceC1604990rl8
    public void LIZ() {
        DataCenter dataCenter = this.a;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        this.f = iMessageManager;
        if (iMessageManager != null) {
            for (String str : LIZLLL()) {
                IMessageManager iMessageManager2 = this.f;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(str, this);
                }
            }
            return;
        }
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_message_manager", this);
        }
    }

    @Override // X.InterfaceC1604990rl8
    public final void LIZIZ(C1605110rlK callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = callback;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null) {
            LJ(iMessage);
        }
    }

    public final void LIZJ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.e.add(disposable);
    }

    public final void LJFF(C1605120rlL data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1605130rlM<C1605120rlL> interfaceC1605130rlM = this.d;
        if (interfaceC1605130rlM != null) {
            interfaceC1605130rlM.onChange(data);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IMessageManager iMessageManager;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1434292000 && key.equals("data_message_manager") && (iMessageManager = (IMessageManager) kVData.getData()) != null) {
            this.f = iMessageManager;
            for (String str : LIZLLL()) {
                IMessageManager iMessageManager2 = this.f;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(str, this);
                }
            }
        }
    }

    public AbstractC1605180rlR(Context context, IRoom iRoom, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = iRoom;
        this.c = context;
        this.e = new CompositeDisposable();
    }
}

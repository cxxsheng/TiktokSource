package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0G8J, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C0G8J<T> implements InterfaceC20669015nZ, WeakHandler.IHandler {
    public final WeakHandler a;
    public T b;
    public List<InterfaceC410620Fwf> c;

    @Override // X.InterfaceC20669015nZ
    public final void onDestroy() {
        List<InterfaceC410620Fwf> list = this.c;
        if (list != null) {
            ((LinkedList) list).clear();
        }
    }

    public C0G8J() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseModel_<init>_mHandler");
        this.a = weakHandler;
    }

    public final void LIZ(InterfaceC410620Fwf interfaceC410620Fwf) {
        if (interfaceC410620Fwf != null) {
            if (this.c == null) {
                this.c = new LinkedList();
            }
            this.c.add(interfaceC410620Fwf);
            return;
        }
        throw new NullPointerException("INotifyListener could not be null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        T t2 = (T) message.obj;
        if (t2 instanceof Exception) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) t2);
            List<InterfaceC410620Fwf> list = this.c;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed((Exception) message.obj);
                }
                return;
            }
            return;
        }
        this.b = t2;
        List<InterfaceC410620Fwf> list2 = this.c;
        if (list2 != null) {
            Iterator<InterfaceC410620Fwf> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().onSuccess();
            }
        }
    }
}

package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0G80, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C0G80<T> implements WeakHandler.IHandler {
    public T mData;
    public WeakHandler mHandler;
    public boolean mIsLoading;
    public List<InterfaceC410620Fwf> mNotifyListeners;

    public abstract boolean checkParams(Object... objArr);

    public boolean needInterceptHandleData() {
        return false;
    }

    public void onUnbind() {
    }

    public T getData() {
        return this.mData;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public C0G80() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseModel_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    public void handleData(T t2) {
        this.mData = t2;
    }

    public void resetLoadingStatus(Message message) {
        this.mIsLoading = false;
    }

    public void clearNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        List<InterfaceC410620Fwf> list;
        if (interfaceC410620Fwf != null && (list = this.mNotifyListeners) != null) {
            list.remove(interfaceC410620Fwf);
        }
    }

    public boolean sendRequest(Object... objArr) {
        if (checkParams(objArr)) {
            this.mIsLoading = true;
            return true;
        }
        return false;
    }

    public void addNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        if (interfaceC410620Fwf != null) {
            if (this.mNotifyListeners == null) {
                this.mNotifyListeners = new LinkedList();
            }
            this.mNotifyListeners.add(interfaceC410620Fwf);
            return;
        }
        throw new NullPointerException("INotifyListener could not be null");
    }

    public void handleException(Throwable th) {
        resetLoadingStatus(null);
        if (th instanceof Exception) {
            Exception exc = (Exception) th;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed(exc);
                }
            }
        }
    }

    public void handleResponse(T t2) {
        resetLoadingStatus(null);
        if (!needInterceptHandleData()) {
            handleData(t2);
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        resetLoadingStatus(message);
        Object obj = message.obj;
        if (obj instanceof Exception) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed((Exception) message.obj);
                }
                return;
            }
            return;
        }
        if (!needInterceptHandleData()) {
            handleData(message.obj);
            List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
            if (list2 != null) {
                Iterator<InterfaceC410620Fwf> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().onSuccess();
                }
            }
        }
    }
}

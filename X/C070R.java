package X;

import android.os.Message;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.070R, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C070R extends C06GX<C070Q> implements WeakHandler.IHandler {
    public InterfaceC18338070b b;
    public boolean c;

    public C070R() {
        QmiHandler.setName2(new WeakHandler(this), "ReplayLiveProfilePresenter_<init>_mHandler");
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message.what != 0 || getViewInterface() == null) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof Exception) {
            getViewInterface().onUserQueryFailed((Throwable) message.obj);
        } else if (obj instanceof IBaseUser) {
            getViewInterface().onUserQuerySuccess((IBaseUser) message.obj, false);
        } else {
            getViewInterface().onUserQueryFailed(new Exception("unknown msg.what"));
        }
    }
}

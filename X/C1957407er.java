package X;

import android.os.Message;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;

/* renamed from: X.07er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1957407er extends C06GX<InterfaceC1957507es> implements WeakHandler.IHandler {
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

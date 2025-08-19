package X;

import android.content.DialogInterface;
import android.os.Message;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.05qM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class DialogInterfaceOnCancelListenerC1519105qM implements WeakHandler.IHandler, DialogInterface.OnCancelListener {
    public boolean a;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        QmiHandler.removeCallbacksAndMessages2(null, null);
        if (!this.a && !((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            throw null;
        }
    }
}

package com.bytedance.android.livesdk;

import android.content.DialogInterface;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IMiddleWareWindowDegradeManager;

/* loaded from: classes25.dex */
public final class ProxyDialogDismissListener implements DialogInterface.OnDismissListener {
    public final String a;
    public final DialogInterface.OnDismissListener b;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        IMiddleWareWindowDegradeManager iMiddleWareWindowDegradeManager;
        DialogInterface.OnDismissListener onDismissListener = this.b;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        String str = this.a;
        if (str != null && (iMiddleWareWindowDegradeManager = (IMiddleWareWindowDegradeManager) ServiceManager.getService(IMiddleWareWindowDegradeManager.class)) != null) {
            iMiddleWareWindowDegradeManager.checkRecoverForHybrid(str, "dismiss");
        }
    }

    public ProxyDialogDismissListener(String str, DialogInterface.OnDismissListener onDismissListener) {
        this.a = str;
        this.b = onDismissListener;
    }
}

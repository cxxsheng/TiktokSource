package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import com.bytedance.android.anniex.ability.service.IAnnieXActivityResult;
import com.bytedance.android.anniex.ability.service.IAnnieXActivityResultListener;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.container.listeners.IBdpActivityResultListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JN2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JN2 implements IAnnieXActivityResult, IBdpActivityResultListener {
    public IAnnieXActivityResultListener LIZ;

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXActivityResult
    public final void setAnnieXActivityResultListener(IAnnieXActivityResultListener listener, Context context) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        while (context != null) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity != null) {
                    ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).setActivityResultListener(activity, this);
                    return;
                }
                return;
            }
            if (!(context instanceof ContextWrapper)) {
                return;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
    }

    @Override // com.tt.miniapp.container.listeners.IBdpActivityResultListener
    public final boolean onBdpActivityResult(int i, int i2, Intent intent) {
        IAnnieXActivityResultListener iAnnieXActivityResultListener = this.LIZ;
        if (iAnnieXActivityResultListener != null) {
            return iAnnieXActivityResultListener.onAnnieXActivityResult(i, i2, intent);
        }
        return false;
    }
}

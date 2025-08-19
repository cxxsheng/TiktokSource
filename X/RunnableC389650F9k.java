package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0F9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class RunnableC389650F9k implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        if (commonSubscribePanelTask != null) {
            CommonSubscribePanelTaskManager.LIZ(commonSubscribePanelTask.LIZ, new C389590F9e(-2004, "面板任务超时", Integer.valueOf(commonSubscribePanelTask.hashCode()), true, null, 16));
        }
    }
}

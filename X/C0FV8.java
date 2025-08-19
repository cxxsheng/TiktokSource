package X;

import android.os.Handler;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeDemotionConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTaskManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FV8, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FV8 extends SimpleCustomPopViewTask {
    public C0FVB a;
    public C0FVD b;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0FVB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0FVD, java.lang.Runnable] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C0FV4.LIZIZ("CommonSubscribePanelPopViewTrigger", "showPopView");
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        if (commonSubscribePanelTask != null && !commonSubscribePanelTask.LIZIZ()) {
            ?? r2 = new InterfaceC395110FUk() { // from class: X.0FVB
                @Override // X.InterfaceC395110FUk
                public final void onCancel(String popId) {
                    Intrinsics.checkNotNullParameter(popId, "popId");
                    wrapper.LIZIZ();
                    C0FV4.LIZIZ("CommonSubscribePanelPopViewTrigger", "dismissPopView: task cancel");
                    C0FVB c0fvb = this.a;
                    if (c0fvb != null) {
                        CommonSubscribePanelTaskManager.LIZJ(c0fvb);
                    }
                    C0FVD c0fvd = this.b;
                    if (c0fvd != null) {
                        CommonSubscribePanelTask commonSubscribePanelTask2 = CommonSubscribePanelTaskManager.LIZ;
                        QmiHandler.removeCallbacks2((Handler) CommonSubscribePanelTaskManager.LIZLLL.getValue(), c0fvd);
                    }
                }
            };
            this.a = r2;
            Iterator it = ((CopyOnWriteArrayList) CommonSubscribePanelTaskManager.LIZIZ.getValue()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (it.hasNext()) {
                    SoftReference softReference = (SoftReference) it.next();
                    if (softReference != null) {
                        obj = softReference.get();
                    } else {
                        obj = null;
                    }
                    if (Intrinsics.areEqual(obj, (Object) r2)) {
                        break;
                    }
                } else {
                    ((CopyOnWriteArrayList) CommonSubscribePanelTaskManager.LIZIZ.getValue()).add(new SoftReference(r2));
                    break;
                }
            }
            int iLIZIZ = ((C0EQU) CommonSubscribeDemotionConfig.LIZIZ.getValue()).LIZIZ();
            if (iLIZIZ > 0) {
                ?? r3 = new Runnable() { // from class: X.0FVD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        wrapper.LIZIZ();
                        C0FV4.LIZIZ("CommonSubscribePanelPopViewTrigger", "dismissPopView: alter timeout");
                        C0FVB c0fvb = this.a;
                        if (c0fvb != null) {
                            CommonSubscribePanelTaskManager.LIZJ(c0fvb);
                        }
                    }
                };
                this.b = r3;
                long j = iLIZIZ * 1000;
                CommonSubscribePanelTask commonSubscribePanelTask2 = CommonSubscribePanelTaskManager.LIZ;
                ((Handler) CommonSubscribePanelTaskManager.LIZLLL.getValue()).postDelayed(r3, j);
                return;
            }
            return;
        }
        wrapper.LIZIZ();
        C0FV4.LIZIZ("CommonSubscribePanelPopViewTrigger", "dismissPopView: no task running");
    }
}

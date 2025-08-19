package X;

import Y.AObjectS299S0100000_8;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeDemotionConfig;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* renamed from: X.0FV9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FV9 extends SimpleCustomPopViewTask {
    public C0FVA a;
    public Deferred b;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0FVC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0FVA, java.lang.Object] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C0F81.LIZ("CommonSubscribePanelPopViewTrigger", "showPopView", false);
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        if (commonSubscribePanelTask != null && !commonSubscribePanelTask.LIZIZ()) {
            ?? r3 = new InterfaceC389720F9r() { // from class: X.0FVA
                @Override // X.InterfaceC389720F9r
                public final void onCancel(String popId) {
                    Intrinsics.checkNotNullParameter(popId, "popId");
                    wrapper.LIZIZ();
                    C0F81.LIZ("CommonSubscribePanelPopViewTrigger", "dismissPopView: task cancel", false);
                    C0FVA c0fva = this.a;
                    if (c0fva != null) {
                        CommonSubscribePanelTask commonSubscribePanelTask2 = CommonSubscribePanelTaskManager.LIZ;
                        CollectionsKt__MutableCollectionsKt.removeAll((List) CommonSubscribePanelTaskManager.LIZJ.getValue(), (Function1) new AObjectS299S0100000_8(c0fva, 18));
                    }
                    Deferred deferred = this.b;
                    if (deferred != null) {
                        Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
                    }
                    this.b = null;
                }
            };
            this.a = r3;
            Iterator it = ((ArrayList) CommonSubscribePanelTaskManager.LIZJ.getValue()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (Intrinsics.areEqual(next, (Object) r3)) {
                        break;
                    }
                } else {
                    ((ArrayList) CommonSubscribePanelTaskManager.LIZJ.getValue()).add(r3);
                    break;
                }
            }
            if (((CommonSubscribeDemotionConfig.Config) CommonSubscribeDemotionConfig.LIZIZ.getValue()).LIZ > 0) {
                Deferred deferred = this.b;
                if (deferred != null) {
                    Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
                }
                this.b = null;
                this.b = CommonSubscribePanelTaskManager.LIZJ(r3 * 1000, new Runnable() { // from class: X.0FVC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        wrapper.LIZIZ();
                        C0F81.LIZ("CommonSubscribePanelPopViewTrigger", "dismissPopView: alter timeout", false);
                        C0FVA c0fva = this.a;
                        if (c0fva != null) {
                            CommonSubscribePanelTask commonSubscribePanelTask2 = CommonSubscribePanelTaskManager.LIZ;
                            CollectionsKt__MutableCollectionsKt.removeAll((List) CommonSubscribePanelTaskManager.LIZJ.getValue(), (Function1) new AObjectS299S0100000_8(c0fva, 18));
                        }
                    }
                });
                return;
            }
            return;
        }
        wrapper.LIZIZ();
        C0F81.LIZ("CommonSubscribePanelPopViewTrigger", "dismissPopView: no task running", false);
    }
}

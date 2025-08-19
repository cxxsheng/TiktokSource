package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeChangeObserverManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePop;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0F9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC389560F9b extends C388510F5a {
    public final C389600F9f b;

    public AbstractC389560F9b(C389600F9f panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.b = panelParams;
    }

    public final void al1(String exitMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        InterfaceC389780F9x interfaceC389780F9x = this.b.LJIIJ;
        if (interfaceC389780F9x != null) {
            interfaceC389780F9x.dismiss(exitMethod);
        }
    }

    public final void Zk1(SubscribeSetRequest subscribeSetRequest) {
        ServiceAccount serviceAccount;
        String str;
        C389610F9g c389610F9g;
        String str2;
        C389610F9g c389610F9g2;
        C389600F9f c389600F9f = this.b;
        c389600F9f.LJIIIZ = subscribeSetRequest;
        Integer numValueOf = null;
        if (subscribeSetRequest == null) {
            CommonSubscribePanelTask commonSubscribePanelTask = c389600F9f.LIZJ;
            if (commonSubscribePanelTask != null && (c389610F9g2 = commonSubscribePanelTask.LIZIZ) != null) {
                c389610F9g2.LIZ(-2004, "点击确认按钮但无订阅状态变更");
            }
            CoroutineScope coroutineScope = C0F81.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task confirm, popId: ");
            CommonSubscribePanelTask commonSubscribePanelTask2 = this.b.LIZJ;
            if (commonSubscribePanelTask2 != null) {
                str2 = commonSubscribePanelTask2.LIZ;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(", task: ");
            CommonSubscribePanelTask commonSubscribePanelTask3 = this.b.LIZJ;
            if (commonSubscribePanelTask3 != null) {
                numValueOf = Integer.valueOf(commonSubscribePanelTask3.hashCode());
            }
            sb.append(numValueOf);
            sb.append(", code: -2004, msg: 点击确认按钮但无订阅状态变更");
            C0F81.LIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb), false);
            return;
        }
        CommonSubscribeChangeObserverManager.LIZ.getClass();
        C0F9S changeInfo = CommonSubscribeChangeObserverManager.LIZIZ(subscribeSetRequest);
        C389600F9f c389600F9f2 = this.b;
        SubscribePop subscribePop = c389600F9f2.LIZ;
        if (subscribePop != null) {
            serviceAccount = subscribePop.LIZ;
        } else {
            serviceAccount = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask4 = c389600F9f2.LIZJ;
        if (commonSubscribePanelTask4 != null && (c389610F9g = commonSubscribePanelTask4.LIZIZ) != null) {
            boolean zLJ = C389380F8j.LJ(serviceAccount);
            boolean zLJIIIIZZ = C389380F8j.LJIIIIZZ(serviceAccount);
            Intrinsics.checkNotNullParameter(changeInfo, "changeInfo");
            InterfaceC389710F9q interfaceC389710F9q = c389610F9g.LJ;
            if (interfaceC389710F9q != null) {
                interfaceC389710F9q.LIZ(changeInfo, zLJ, zLJIIIIZZ);
            }
            c389610F9g.LJ = null;
        }
        CoroutineScope coroutineScope2 = C0F81.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("task confirm, popId: ");
        CommonSubscribePanelTask commonSubscribePanelTask5 = this.b.LIZJ;
        if (commonSubscribePanelTask5 != null) {
            str = commonSubscribePanelTask5.LIZ;
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(", task: ");
        CommonSubscribePanelTask commonSubscribePanelTask6 = this.b.LIZJ;
        if (commonSubscribePanelTask6 != null) {
            numValueOf = Integer.valueOf(commonSubscribePanelTask6.hashCode());
        }
        sb2.append(numValueOf);
        sb2.append(", code: 1, msg: success");
        C0F81.LIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb2), false);
    }
}

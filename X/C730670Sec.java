package X;

import android.util.Log;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferChain;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferNode;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.OperationTransferScene;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730670Sec extends LogicComponent<InterfaceC764380Trt> implements InterfaceC764380Trt, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final Map<OperationTransferScene, CopyOnWriteArraySet<InterfaceC730680Sed>> b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    public C730670Sec(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = Collections.synchronizedMap(new HashMap());
        this.c = "ModeChangeComponent";
    }

    @Override // X.InterfaceC764380Trt
    public final void F70(OperationTransferChain chain, String str, String str2) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        OperationTransferNode operationTransferNode = (OperationTransferNode) CollectionsKt___CollectionsKt.firstOrNull((List) chain.LIZJ);
        if (operationTransferNode != null) {
            operationTransferNode.LIZIZ(str, str2);
        }
    }

    @Override // X.InterfaceC764380Trt
    public final void lP0(OperationTransferChain chain, String str, String str2) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        CopyOnWriteArraySet<InterfaceC730680Sed> copyOnWriteArraySet = this.b.get(chain.LIZ);
        if (copyOnWriteArraySet != null) {
            Iterator<InterfaceC730680Sed> it = copyOnWriteArraySet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC730680Sed next = it.next();
                Intrinsics.checkNotNull(next);
                chain.LIZLLL(next);
            }
        }
        CopyOnWriteArraySet<InterfaceC730680Sed> copyOnWriteArraySet2 = this.b.get(OperationTransferScene.Any.LIZIZ);
        if (copyOnWriteArraySet2 != null) {
            Iterator<InterfaceC730680Sed> it2 = copyOnWriteArraySet2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                InterfaceC730680Sed next2 = it2.next();
                Intrinsics.checkNotNull(next2);
                chain.LIZLLL(next2);
            }
        }
        C730690See c730690See = C730690See.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(chain);
        sb.append(".build");
        C1G59.LJIILIIL(c730690See, StringBuilderCache.release(sb));
        chain.LJ = true;
        Iterator<OperationTransferNode> it3 = chain.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        OperationTransferNode operationTransferNode = null;
        while (it3.hasNext()) {
            OperationTransferNode next3 = it3.next();
            if (operationTransferNode != null) {
                operationTransferNode.LIZLLL = next3;
            }
            operationTransferNode = next3;
        }
        if (operationTransferNode != null) {
            operationTransferNode.LIZLLL = null;
        }
        OperationTransferNode operationTransferNode2 = (OperationTransferNode) CollectionsKt___CollectionsKt.firstOrNull((List) chain.LIZJ);
        if (operationTransferNode2 != null && operationTransferNode2.LIZLLL != null) {
            OperationTransferNode operationTransferNode3 = operationTransferNode2.LIZLLL;
            while (!Intrinsics.areEqual(operationTransferNode2, operationTransferNode3)) {
                if (operationTransferNode3 != null && operationTransferNode3.LIZLLL != null) {
                    if (operationTransferNode2 != null) {
                        operationTransferNode2 = operationTransferNode2.LIZLLL;
                    } else {
                        operationTransferNode2 = null;
                    }
                    OperationTransferNode operationTransferNode4 = operationTransferNode3.LIZLLL;
                    if (operationTransferNode4 != null) {
                        operationTransferNode3 = operationTransferNode4.LIZLLL;
                    } else {
                        operationTransferNode3 = null;
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(chain);
            sb2.append(".checkChainCycle | 链表成环");
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(chain);
        sb4.append(" 链内容:");
        sb3.append(StringBuilderCache.release(sb4));
        sb3.append('\n');
        for (OperationTransferNode operationTransferNode5 = (OperationTransferNode) CollectionsKt___CollectionsKt.firstOrNull((List) chain.LIZJ); operationTransferNode5 != null; operationTransferNode5 = operationTransferNode5.LIZLLL) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("     ---> ");
            sb5.append(operationTransferNode5);
            sb3.append(StringBuilderCache.release(sb5));
            sb3.append('\n');
        }
        C1G59.LJIILIIL(C730690See.LIZIZ, sb3.toString());
        Iterator<InterfaceC730680Sed> it4 = chain.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            try {
                it4.next().LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.tra.OperationTransferChain", "fireOnBuildCallback", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C730690See.LIZIZ, Log.getStackTraceString(e));
            }
        }
        OperationTransferNode operationTransferNode6 = (OperationTransferNode) CollectionsKt___CollectionsKt.firstOrNull((List) chain.LIZJ);
        if (operationTransferNode6 != null) {
            operationTransferNode6.LIZ(str, str2);
        }
    }
}

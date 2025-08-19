package X;

import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714560ubr extends AbstractC1714570ubs<ChatListHandlerContext, C1714780ucD> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1714560ubr(List<InterfaceC1714580ubt<?>> steps) {
        super(steps);
        Intrinsics.checkNotNullParameter(steps, "steps");
    }

    public final void LIZIZ(C1714720uc7 pipelineContext, AbstractC1714260ubN pipelineHandler) {
        C1714780ucD c1714780ucD;
        Integer numValueOf;
        String str;
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        Intrinsics.checkNotNullParameter(pipelineHandler, "pipelineHandler");
        if (pipelineContext instanceof C1714780ucD) {
            c1714780ucD = (C1714780ucD) pipelineContext;
        } else {
            c1714780ucD = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start execute pipeline, type = ");
        if (c1714780ucD != null) {
            numValueOf = Integer.valueOf(c1714780ucD.LIZIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", from = ");
        if (c1714780ucD != null) {
            str = c1714780ucD.LIZJ;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1714590ubu c1714590ubu = this.LIZJ;
        if (c1714590ubu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pipelineInfo");
            c1714590ubu = null;
        }
        TraceLog traceLog = c1714590ubu.LIZ;
        C1714590ubu c1714590ubu2 = this.LIZJ;
        if (c1714590ubu2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pipelineInfo");
            c1714590ubu2 = null;
        }
        c1714590ubu2.LIZIZ = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1714560ubr.class);
        sb2.append("-pipeline_begin");
        traceLog.LIZIZ(StringBuilderCache.release(sb2), false);
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1714580ubt) it.next()).LIZ(this.LIZIZ);
        }
        List<InterfaceC1714580ubt<?>> list = this.LIZ;
        List<C1714590ubu> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZIZ);
        CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        TraceLog traceLog2 = new TraceLog(System.currentTimeMillis());
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            InterfaceC1714580ubt interfaceC1714580ubt = (InterfaceC1714580ubt) it2.next();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(interfaceC1714580ubt.getClass());
            sb3.append("-step_begin");
            traceLog2.LIZIZ(StringBuilderCache.release(sb3), false);
            interfaceC1714580ubt.LIZJ(copyOnWriteArrayList, pipelineHandler, pipelineContext, mutableList);
            boolean zLJ = interfaceC1714580ubt.LJ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(interfaceC1714580ubt.getClass());
            sb4.append("-step_end");
            traceLog2.LIZIZ(StringBuilderCache.release(sb4), false);
            if (zLJ) {
                break;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(C1714560ubr.class);
        sb5.append("-pipeline_begin");
        traceLog.LIZIZ(StringBuilderCache.release(sb5), false);
        C1714590ubu c1714590ubu3 = this.LIZJ;
        if (c1714590ubu3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pipelineInfo");
            c1714590ubu3 = null;
        }
        c1714590ubu3.LIZJ = System.currentTimeMillis();
        IMModuleTag iMModuleTag2 = IMModuleTag.REFRESH;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("end execute pipeline, cost = ");
        C1714590ubu c1714590ubu4 = this.LIZJ;
        if (c1714590ubu4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pipelineInfo");
            c1714590ubu4 = null;
        }
        long j = c1714590ubu4.LIZJ;
        C1714590ubu c1714590ubu5 = this.LIZJ;
        if (c1714590ubu5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pipelineInfo");
            c1714590ubu5 = null;
        }
        sb6.append(j - c1714590ubu5.LIZIZ);
        sb6.append(", pipeline = ");
        sb6.append(C1714560ubr.class.getSimpleName());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb6), null);
        Iterator<T> it3 = this.LIZ.iterator();
        while (it3.hasNext()) {
            ((InterfaceC1714580ubt) it3.next()).LIZLLL();
        }
        this.LIZ.clear();
    }
}

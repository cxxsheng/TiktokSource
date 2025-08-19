package com.bytedance.android.live.broadcastgame.xplay;

import X.AbstractC1484310ocU;
import X.C1484270ocQ;
import X.C1484290ocS;
import X.C1484330ocW;
import X.C1484350ocY;
import X.C1484360ocZ;
import X.InterfaceC1467590oBW;
import X.InterfaceC1467600oBX;
import Y.AConsumerS117S0100000_30;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class XplayCompositeTask implements InterfaceC1467600oBX {
    public final List<InterfaceC1467600oBX> LIZ;
    public final Function2<InterfaceC1467590oBW, AbstractC1484310ocU, Unit> LIZIZ;

    public abstract Completable LIZIZ(Collection<? extends InterfaceC1467590oBW> collection);

    public final class TaskInstanceImpl implements InterfaceC1467590oBW {
        public final XplayCompositeTask LIZ;
        public AbstractC1484310ocU LIZIZ = C1484350ocY.LIZ;
        public final Completable LIZJ;
        public final Collection<InterfaceC1467590oBW> LIZLLL;

        @Override // X.InterfaceC1467590oBW
        public final Completable LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC1467590oBW
        public final InterfaceC1467600oBX getTask() {
            return this.LIZ;
        }

        public TaskInstanceImpl() {
            this.LIZ = XplayCompositeTask.this;
            List<InterfaceC1467600oBX> list = XplayCompositeTask.this.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1467600oBX) it.next()).LIZ());
            }
            this.LIZLLL = arrayList;
            LIZIZ(C1484350ocY.LIZ);
            Completable completableDoOnEvent = XplayCompositeTask.this.LIZIZ(arrayList).doOnSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 698), 321)).doOnEvent(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 699), 321));
            Intrinsics.checkNotNullExpressionValue(completableDoOnEvent, "doOnEvent(...)");
            this.LIZJ = completableDoOnEvent;
        }

        public final void LIZIZ(AbstractC1484310ocU value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZIZ = value;
            if (!(value instanceof C1484350ocY)) {
                if (value instanceof C1484360ocZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("composite task '");
                    sb.append(XplayCompositeTask.this.getName());
                    sb.append("' skipped");
                    XplayLog.LIZJ("XplayTask", StringBuilderCache.release(sb));
                } else if (value instanceof C1484330ocW) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("composite task '");
                    sb2.append(XplayCompositeTask.this.getName());
                    sb2.append("' started");
                    XplayLog.LIZJ("XplayTask", StringBuilderCache.release(sb2));
                } else if (value instanceof C1484290ocS) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("composite task '");
                    sb3.append(XplayCompositeTask.this.getName());
                    sb3.append("' completed in ");
                    sb3.append(((C1484290ocS) value).LIZ().longValue());
                    sb3.append("ms");
                    XplayLog.LIZJ("XplayTask", StringBuilderCache.release(sb3));
                } else if (value instanceof C1484270ocQ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("composite task '");
                    sb4.append(XplayCompositeTask.this.getName());
                    sb4.append("' failed in ");
                    C1484270ocQ c1484270ocQ = (C1484270ocQ) value;
                    sb4.append(Long.valueOf(Long.valueOf(c1484270ocQ.LIZIZ).longValue() - Long.valueOf(c1484270ocQ.LIZ).longValue()).longValue());
                    sb4.append("ms: ");
                    sb4.append(c1484270ocQ.LIZJ);
                    XplayLog.LIZIZ("XplayTask", StringBuilderCache.release(sb4));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            Function2<InterfaceC1467590oBW, AbstractC1484310ocU, Unit> function2 = XplayCompositeTask.this.LIZIZ;
            if (function2 != null) {
                function2.invoke(this, value);
            }
        }
    }

    @Override // X.InterfaceC1467600oBX
    public final InterfaceC1467590oBW LIZ() {
        return new TaskInstanceImpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XplayCompositeTask(List<? extends InterfaceC1467600oBX> tasks, Function2<? super InterfaceC1467590oBW, ? super AbstractC1484310ocU, Unit> function2) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.LIZ = tasks;
        this.LIZIZ = function2;
    }
}

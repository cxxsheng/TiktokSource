package com.bytedance.android.live.xplay.basic;

import X.AbstractC1484320ocV;
import X.C1478280oSl;
import X.C1484280ocR;
import X.C1484300ocT;
import X.C1484340ocX;
import X.C1484370oca;
import X.C1484380ocb;
import X.InterfaceC1477950oSE;
import X.InterfaceC1477970oSG;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.xplay.basic.log.XplayLog;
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
public abstract class XplayCompositeTask implements InterfaceC1477970oSG {
    public final List<InterfaceC1477970oSG> LIZ;
    public final Function2<InterfaceC1477950oSE, AbstractC1484320ocV, Unit> LIZIZ;

    public final class TaskInstanceImpl implements InterfaceC1477950oSE {
        public final XplayCompositeTask LIZ;
        public AbstractC1484320ocV LIZIZ = C1484370oca.LIZ;
        public final Completable LIZJ;
        public final Collection<InterfaceC1477950oSE> LIZLLL;

        @Override // X.InterfaceC1477950oSE
        public final Completable LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC1477950oSE
        public final InterfaceC1477970oSG getTask() {
            return this.LIZ;
        }

        public TaskInstanceImpl() {
            this.LIZ = XplayCompositeTask.this;
            List<InterfaceC1477970oSG> list = XplayCompositeTask.this.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1477970oSG) it.next()).LIZ());
            }
            this.LIZLLL = arrayList;
            LIZIZ(C1484370oca.LIZ);
            XplayCompositeTask.this.getClass();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((InterfaceC1477950oSE) it2.next()).LIZ());
            }
            Completable completableConcat = Completable.concat(arrayList2);
            Intrinsics.checkNotNullExpressionValue(completableConcat, "concat(...)");
            Completable completableDoOnEvent = completableConcat.doOnSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1018), 447)).doOnEvent(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1019), 447));
            Intrinsics.checkNotNullExpressionValue(completableDoOnEvent, "doOnEvent(...)");
            this.LIZJ = completableDoOnEvent;
        }

        public final void LIZIZ(AbstractC1484320ocV value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZIZ = value;
            if (!(value instanceof C1484370oca)) {
                if (value instanceof C1484380ocb) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("composite task '");
                    sb.append(((C1478280oSl) XplayCompositeTask.this).LIZJ);
                    sb.append("' skipped");
                    XplayLog.LIZ("XplayTask", StringBuilderCache.release(sb));
                } else if (value instanceof C1484340ocX) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("composite task '");
                    sb2.append(((C1478280oSl) XplayCompositeTask.this).LIZJ);
                    sb2.append("' started");
                    XplayLog.LIZ("XplayTask", StringBuilderCache.release(sb2));
                } else if (value instanceof C1484300ocT) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("composite task '");
                    sb3.append(((C1478280oSl) XplayCompositeTask.this).LIZJ);
                    sb3.append("' completed in ");
                    sb3.append(((C1484300ocT) value).LIZ().longValue());
                    sb3.append("ms");
                    XplayLog.LIZJ("XplayTask", StringBuilderCache.release(sb3));
                } else if (value instanceof C1484280ocR) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("composite task '");
                    sb4.append(((C1478280oSl) XplayCompositeTask.this).LIZJ);
                    sb4.append("' failed in ");
                    C1484280ocR c1484280ocR = (C1484280ocR) value;
                    sb4.append(Long.valueOf(Long.valueOf(c1484280ocR.LIZIZ).longValue() - Long.valueOf(c1484280ocR.LIZ).longValue()).longValue());
                    sb4.append("ms: ");
                    sb4.append(c1484280ocR.LIZJ);
                    XplayLog.LIZIZ("XplayTask", StringBuilderCache.release(sb4));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            Function2<InterfaceC1477950oSE, AbstractC1484320ocV, Unit> function2 = XplayCompositeTask.this.LIZIZ;
            if (function2 != null) {
                function2.invoke(this, value);
            }
        }
    }

    @Override // X.InterfaceC1477970oSG
    public final InterfaceC1477950oSE LIZ() {
        return new TaskInstanceImpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XplayCompositeTask(List<? extends InterfaceC1477970oSG> tasks, Function2<? super InterfaceC1477950oSE, ? super AbstractC1484320ocV, Unit> function2) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.LIZ = tasks;
        this.LIZIZ = function2;
    }
}

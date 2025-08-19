package com.bytedance.android.live.xplay.basic;

import X.AbstractC1484320ocV;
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
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplaySimpleTask implements InterfaceC1477970oSG {
    public final Function0<Completable> LIZ;
    public final String LIZIZ;
    public final Function2<InterfaceC1477950oSE, AbstractC1484320ocV, Unit> LIZJ;

    public final class TaskInstanceImpl implements InterfaceC1477950oSE {
        public final XplaySimpleTask LIZ;
        public AbstractC1484320ocV LIZIZ;
        public final Completable LIZJ;

        @Override // X.InterfaceC1477950oSE
        public final Completable LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC1477950oSE
        public final InterfaceC1477970oSG getTask() {
            return this.LIZ;
        }

        public TaskInstanceImpl() {
            this.LIZ = XplaySimpleTask.this;
            C1484370oca c1484370oca = C1484370oca.LIZ;
            this.LIZIZ = c1484370oca;
            Completable completableInvoke = XplaySimpleTask.this.LIZ.invoke();
            if (completableInvoke == null) {
                LIZIZ(C1484380ocb.LIZ);
                Completable completableComplete = Completable.complete();
                Intrinsics.checkNotNullExpressionValue(completableComplete, "complete(...)");
                this.LIZJ = completableComplete;
                return;
            }
            LIZIZ(c1484370oca);
            Completable completableDoOnEvent = completableInvoke.doOnSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1021), 447)).doOnEvent(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1022), 447));
            Intrinsics.checkNotNullExpressionValue(completableDoOnEvent, "doOnEvent(...)");
            this.LIZJ = completableDoOnEvent;
        }

        public final void LIZIZ(AbstractC1484320ocV value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZIZ = value;
            if (!(value instanceof C1484370oca)) {
                if (value instanceof C1484380ocb) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("task '");
                    sb.append(XplaySimpleTask.this.LIZIZ);
                    sb.append("' skipped");
                    XplayLog.LIZ("XplayTask", StringBuilderCache.release(sb));
                } else if (value instanceof C1484340ocX) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("task '");
                    sb2.append(XplaySimpleTask.this.LIZIZ);
                    sb2.append("' started");
                    XplayLog.LIZ("XplayTask", StringBuilderCache.release(sb2));
                } else if (value instanceof C1484300ocT) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("task '");
                    sb3.append(XplaySimpleTask.this.LIZIZ);
                    sb3.append("' completed in ");
                    sb3.append(((C1484300ocT) value).LIZ().longValue());
                    sb3.append("ms");
                    XplayLog.LIZJ("XplayTask", StringBuilderCache.release(sb3));
                } else if (value instanceof C1484280ocR) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("task '");
                    sb4.append(XplaySimpleTask.this.LIZIZ);
                    sb4.append("' failed in ");
                    C1484280ocR c1484280ocR = (C1484280ocR) value;
                    sb4.append(Long.valueOf(Long.valueOf(c1484280ocR.LIZIZ).longValue() - Long.valueOf(c1484280ocR.LIZ).longValue()).longValue());
                    sb4.append("ms: ");
                    Throwable th = c1484280ocR.LIZJ;
                    Intrinsics.checkNotNullParameter(th, "<this>");
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    String string = stringWriter.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb4.append(string);
                    XplayLog.LIZIZ("XplayTask", StringBuilderCache.release(sb4));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            Function2<InterfaceC1477950oSE, AbstractC1484320ocV, Unit> function2 = XplaySimpleTask.this.LIZJ;
            if (function2 != null) {
                function2.invoke(this, value);
            }
        }
    }

    @Override // X.InterfaceC1477970oSG
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1477970oSG
    public final InterfaceC1477950oSE LIZ() {
        return new TaskInstanceImpl();
    }

    public XplaySimpleTask(String name, Function0 actionProvider, Function2 function2) {
        Intrinsics.checkNotNullParameter(actionProvider, "actionProvider");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = actionProvider;
        this.LIZIZ = name;
        this.LIZJ = function2;
    }
}

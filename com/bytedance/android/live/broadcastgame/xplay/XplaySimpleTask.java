package com.bytedance.android.live.broadcastgame.xplay;

import X.AbstractC1484310ocU;
import X.C1467060oAf;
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
import io.reactivex.subjects.PublishSubject;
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
public final class XplaySimpleTask implements InterfaceC1467600oBX {
    public final Function0<Completable> LIZ;
    public final String LIZIZ;
    public final Function2<InterfaceC1467590oBW, AbstractC1484310ocU, Unit> LIZJ;

    public final class TaskInstanceImpl implements InterfaceC1467590oBW {
        public final XplaySimpleTask LIZ;
        public AbstractC1484310ocU LIZIZ;
        public final Completable LIZJ;

        @Override // X.InterfaceC1467590oBW
        public final Completable LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC1467590oBW
        public final InterfaceC1467600oBX getTask() {
            return this.LIZ;
        }

        public TaskInstanceImpl() {
            this.LIZ = XplaySimpleTask.this;
            C1484350ocY c1484350ocY = C1484350ocY.LIZ;
            this.LIZIZ = c1484350ocY;
            Completable completableInvoke = XplaySimpleTask.this.LIZ.invoke();
            if (completableInvoke == null) {
                LIZIZ(C1484360ocZ.LIZ);
                Completable completableComplete = Completable.complete();
                Intrinsics.checkNotNullExpressionValue(completableComplete, "complete(...)");
                this.LIZJ = completableComplete;
                return;
            }
            LIZIZ(c1484350ocY);
            Completable completableDoOnEvent = completableInvoke.doOnSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 728), 321)).doOnEvent(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 729), 321));
            Intrinsics.checkNotNullExpressionValue(completableDoOnEvent, "doOnEvent(...)");
            this.LIZJ = completableDoOnEvent;
        }

        public final void LIZIZ(AbstractC1484310ocU value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZIZ = value;
            if (!(value instanceof C1484350ocY)) {
                if (value instanceof C1484360ocZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("task '");
                    sb.append(XplaySimpleTask.this.LIZIZ);
                    sb.append("' skipped");
                    XplayLog.LIZJ("XplayTask", StringBuilderCache.release(sb));
                } else if (value instanceof C1484330ocW) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("task '");
                    sb2.append(XplaySimpleTask.this.LIZIZ);
                    sb2.append("' started");
                    XplayLog.LIZJ("XplayTask", StringBuilderCache.release(sb2));
                } else if (value instanceof C1484290ocS) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("task '");
                    sb3.append(XplaySimpleTask.this.LIZIZ);
                    sb3.append("' completed in ");
                    sb3.append(((C1484290ocS) value).LIZ().longValue());
                    sb3.append("ms");
                    XplayLog.LIZJ("XplayTask", StringBuilderCache.release(sb3));
                } else if (value instanceof C1484270ocQ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("task '");
                    sb4.append(XplaySimpleTask.this.LIZIZ);
                    sb4.append("' failed in ");
                    C1484270ocQ c1484270ocQ = (C1484270ocQ) value;
                    sb4.append(Long.valueOf(Long.valueOf(c1484270ocQ.LIZIZ).longValue() - Long.valueOf(c1484270ocQ.LIZ).longValue()).longValue());
                    sb4.append("ms: ");
                    Throwable th = c1484270ocQ.LIZJ;
                    PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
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
            Function2<InterfaceC1467590oBW, AbstractC1484310ocU, Unit> function2 = XplaySimpleTask.this.LIZJ;
            if (function2 != null) {
                function2.invoke(this, value);
            }
        }
    }

    @Override // X.InterfaceC1467600oBX
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1467600oBX
    public final InterfaceC1467590oBW LIZ() {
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

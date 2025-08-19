package com.bytedance.android.bst.impl.pipeline;

import X.AbstractC2269791Dm2;
import X.C1F2Y;
import X.C1F30;
import X.C2219781BnZ;
import X.C2269771Dm0;
import X.C2304421F1x;
import X.C2304701F2z;
import X.InterfaceC2304691F2y;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.event.EventConfig;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TimerTask;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class SampleMachine implements C1F30 {
    public boolean LIZ;
    public C2219781BnZ LIZJ;
    public long LIZLLL;
    public boolean LJIIIIZZ;
    public final Pipeline LJIIL;
    public final HashSet<C2269771Dm0> LIZIZ = new HashSet<>();
    public final ArrayList<InterfaceC2304691F2y> LJ = new ArrayList<>();
    public final HashMap<Class<?>, EventConfig> LJFF = new HashMap<>();
    public boolean LJI = true;
    public final C2304701F2z LJII = new C2304701F2z("SampleMachine");
    public final PthreadTimer LJIIIZ = new PthreadTimer("SampleMachine");
    public final C1F2Y LJIIJ = new C1F2Y(this);
    public final ArrayList<C2269771Dm0> LJIIJJI = new ArrayList<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1BnZ, java.util.TimerTask] */
    public final void LIZLLL() {
        if (!this.LJIIIIZZ && this.LIZ) {
            this.LJIIIIZZ = true;
            C2219781BnZ c2219781BnZ = this.LIZJ;
            if (c2219781BnZ != null) {
                c2219781BnZ.cancel();
            }
            ?? r2 = new TransmitTimerTask() { // from class: X.1BnZ
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        ExtKt.LIZ.post(this.b.LJIIJ);
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            };
            this.LIZJ = r2;
            try {
                this.LJIIIZ.schedule((TimerTask) r2, 0L, SettingsManager.LIZJ.LJIIIIZZ());
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bst.im.pip1.SampleMachine", "tick", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SampleMachine_");
        sb.append(this.LJIIL.LJIJJLI);
        com.bytedance.android.bst.api.ext.ExtKt.LIZJ(StringBuilderCache.release(sb), new ALambdaS137S1000000_50(str, 5));
    }

    public SampleMachine(Pipeline pipeline) {
        this.LJIIL = pipeline;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.annotation.Annotation] */
    @Override // X.C1F30
    public final void LIZ(AbstractC2269791Dm2 abstractC2269791Dm2) {
        if (this.LIZ) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r0 = this.LJFF.get(abstractC2269791Dm2.getClass());
            objectRef.element = r0;
            if (r0 == 0) {
                ?? annotation = abstractC2269791Dm2.getClass().getAnnotation(EventConfig.class);
                objectRef.element = annotation;
                if (annotation != 0) {
                    this.LJFF.put(abstractC2269791Dm2.getClass(), objectRef.element);
                }
            }
            ExtKt.LIZ(new ALambdaS575S0200000_50(abstractC2269791Dm2, objectRef, 13));
            C2304421F1x.LIZ();
            EventConfig eventConfig = (EventConfig) objectRef.element;
            if (eventConfig != null) {
                C2269771Dm0 c2269771Dm0 = new C2269771Dm0(abstractC2269791Dm2, eventConfig);
                System.currentTimeMillis();
                this.LIZIZ.add(c2269771Dm0);
                LIZLLL();
                this.LJIIJ.run();
            }
        }
    }

    public final void LIZJ(final boolean z) {
        C2269771Dm0 next;
        if (this.LIZ && !this.LIZIZ.isEmpty()) {
            final long jAbs = Math.abs(System.currentTimeMillis() - this.LIZLLL);
            try {
                this.LJIIJJI.addAll(this.LIZIZ);
                Iterator<C2269771Dm0> it = this.LJIIJJI.iterator();
                if (!it.hasNext()) {
                    next = null;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        long jCycle = next.LIZIZ.cycle();
                        do {
                            C2269771Dm0 next2 = it.next();
                            long jCycle2 = next2.LIZIZ.cycle();
                            if (jCycle > jCycle2) {
                                next = next2;
                                jCycle = jCycle2;
                            }
                        } while (it.hasNext());
                    }
                }
                C2269771Dm0 c2269771Dm0 = next;
                if (c2269771Dm0 != null) {
                    if (jAbs > c2269771Dm0.LIZIZ.cycle() * SettingsManager.LIZJ.LJIIIIZZ() || z) {
                        this.LIZLLL = System.currentTimeMillis();
                        this.LIZIZ.clear();
                        C2304701F2z c2304701F2z = this.LJII;
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.bst.impl.pipeline.SampleMachine$onLoop$$inlined$runCatching$lambda$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                Iterator<InterfaceC2304691F2y> it2 = this.this$0.LJ.iterator();
                                while (it2.hasNext()) {
                                    it2.next().onEvent(this.this$0.LJIIJJI);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        c2304701F2z.getClass();
                        System.currentTimeMillis();
                        function0.invoke();
                        if (!c2304701F2z.LIZ) {
                            C2304421F1x.LIZ();
                        }
                    }
                    this.LJIIJJI.clear();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bst.im.pip1.SampleMachine", "onLoop", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}

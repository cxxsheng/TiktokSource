package com.bytedance.android.livesdk.arch.task;

import X.AbstractC1622330sD6;
import X.AbstractC1622490sDM;
import X.AbstractC1622520sDP;
import X.AbstractC1622700sDh;
import X.C1606520rnb;
import X.C1621960sCV;
import X.C1622070sCg;
import X.C1622390sDC;
import X.C1622400sDD;
import X.C1622460sDJ;
import X.C1622470sDK;
import X.C1622480sDL;
import X.C1622550sDS;
import X.C1622560sDT;
import X.C1622590sDW;
import X.C1622600sDX;
import X.C1622610sDY;
import X.C1622620sDZ;
import X.C1622630sDa;
import X.C1622640sDb;
import X.C1622650sDc;
import X.C1622820sDt;
import X.C1622880sDz;
import X.InterfaceC1622060sCf;
import X.InterfaceC1622810sDs;
import X.InterfaceC1622870sDy;
import Y.AActionS205S0300000_32;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.livesdk.arch.lifecycle.ITbLifecycle;
import com.bytedance.android.livesdk.arch.task.RecordTask;
import com.bytedance.android.livesdk.arch.task.TaskId;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS47S0301000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class TbTaskFlower {
    public final InterfaceC1622060sCf LIZ;
    public final Lazy LIZIZ;
    public final CompositeDisposable LIZJ;

    public TbTaskFlower(InterfaceC1622060sCf ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 71));
        this.LIZJ = new CompositeDisposable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, io.reactivex.disposables.Disposable] */
    public final void LIZIZ(C1622880sDz command) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(command, "command");
        AbstractC1622330sD6 comp = command.LIZIZ;
        AbstractC1622520sDP type = command.LIZ;
        Intrinsics.checkNotNullParameter(comp, "comp");
        Intrinsics.checkNotNullParameter(type, "type");
        C1622820sDt c1622820sDt = new C1622820sDt(this.LIZ, comp, type);
        LIZLLL(c1622820sDt, C1622620sDZ.LIZIZ);
        AbstractC1622520sDP abstractC1622520sDP = command.LIZ;
        if (Intrinsics.areEqual(abstractC1622520sDP, C1622400sDD.LIZIZ)) {
            ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = c1622820sDt.LIZIZ.LIZLLL();
            final boolean zAreEqual = Intrinsics.areEqual(((C1622070sCg) c1622820sDt.LIZIZ).LJIILL(), C1621960sCV.LIZJ);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new RecordTask(RecordTask.Type.Pending));
            arrayList.add(new AbstractC1622700sDh() { // from class: X.0sDl
                {
                    TaskId taskId = TaskId.MarkOnCreate;
                }

                @Override // X.AbstractC1622700sDh
                public final void LJFF(InterfaceC1622870sDy session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    AbstractC1622330sD6 abstractC1622330sD6LJ = session.LJ();
                    ITbLifecycle.State state = abstractC1622330sD6LJ.LJFF.c;
                    ITbLifecycle.State state2 = ITbLifecycle.State.Created;
                    if (!state.isAtLeast(state2)) {
                        abstractC1622330sD6LJ.LIZ(state2);
                    }
                    AbstractC1622700sDh.LIZLLL(this);
                }
            });
            LIZ(arrayList, new AbstractC1622700sDh() { // from class: X.0sDo
                {
                    TaskId taskId = TaskId.PreloadContent;
                }

                @Override // X.AbstractC1622700sDh
                public final void LJFF(InterfaceC1622870sDy session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    AbstractC1622700sDh.LJ(session, new AbstractC1622490sDM() { // from class: X.0sDU
                    });
                    AbstractC1622700sDh.LIZLLL(this);
                }
            }, new ALambdaS863S0100000_32(toolbarMatchInterfaceLIZLLL, 70));
            arrayList.add(new CheckShowTask());
            LIZ(arrayList, new SlotPkTask(c1622820sDt.LIZIZ.LIZ.getDataCenter()), new Function0<Boolean>() { // from class: com.bytedance.android.livesdk.arch.task.TbTaskFlower$createShowTask$tasks$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    return Boolean.valueOf(zAreEqual);
                }
            });
            arrayList.add(new RecordTask(RecordTask.Type.Show));
            arrayList.add(new LogRecordTask());
            arrayList.add(new AbstractC1622700sDh() { // from class: X.0sDn
                {
                    TaskId taskId = TaskId.MarkOnStart;
                }

                @Override // X.AbstractC1622700sDh
                public final void LJFF(InterfaceC1622870sDy session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    session.LJ().LIZ(ITbLifecycle.State.Started);
                    AbstractC1622700sDh.LIZLLL(this);
                }
            });
            arrayList.add(new LoadContentTask());
            final C1622630sDa c1622630sDa = C1622630sDa.LIZIZ;
            arrayList.add(new AbstractC1622700sDh(c1622630sDa) { // from class: X.0sDp
                public final C1622510sDO LJ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(TaskId.HandleBehavior);
                    Intrinsics.checkNotNullParameter(c1622630sDa, "event");
                    this.LJ = c1622630sDa;
                }

                @Override // X.AbstractC1622700sDh
                public final void LJFF(InterfaceC1622870sDy session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    AbstractC1622700sDh.LJ(session, this.LJ);
                    AbstractC1622700sDh.LIZLLL(this);
                }
            });
            listEmptyList = arrayList;
        } else if (Intrinsics.areEqual(abstractC1622520sDP, C1622390sDC.LIZIZ)) {
            Intrinsics.areEqual(((C1622070sCg) c1622820sDt.LIZIZ).LJIILL(), C1621960sCV.LIZJ);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new RecordTask(RecordTask.Type.Dismiss));
            final C1622640sDb c1622640sDb = C1622640sDb.LIZIZ;
            arrayList2.add(new AbstractC1622700sDh(c1622640sDb) { // from class: X.0sDp
                public final C1622510sDO LJ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(TaskId.HandleBehavior);
                    Intrinsics.checkNotNullParameter(c1622640sDb, "event");
                    this.LJ = c1622640sDb;
                }

                @Override // X.AbstractC1622700sDh
                public final void LJFF(InterfaceC1622870sDy session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    AbstractC1622700sDh.LJ(session, this.LJ);
                    AbstractC1622700sDh.LIZLLL(this);
                }
            });
            LIZ(arrayList2, new AbstractC1622700sDh() { // from class: X.0sDi
                {
                    TaskId taskId = TaskId.WakeUp;
                }

                @Override // X.AbstractC1622700sDh
                public final void LJFF(InterfaceC1622870sDy session) {
                    Object objValueOf;
                    Intrinsics.checkNotNullParameter(session, "session");
                    AbstractC1622700sDh.LIZLLL(this);
                    InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0 = session.LIZJ().LX0(((C1622070sCg) session.LJ()).LJIILL());
                    Iterable iterableLLILLL = interfaceC1622720sDjLX0.LLILLL();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableLLILLL, 10));
                    Iterator it = iterableLLILLL.iterator();
                    while (true) {
                        objValueOf = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL2 = ((AbstractC1622330sD6) it.next()).LIZLLL();
                        if (toolbarMatchInterfaceLIZLLL2 != null) {
                            objValueOf = Integer.valueOf(toolbarMatchInterfaceLIZLLL2.getComponentGroupId());
                        }
                        arrayList3.add(objValueOf);
                    }
                    for (Object obj : interfaceC1622720sDjLX0.LJIIIIZZ()) {
                        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL3 = ((AbstractC1622330sD6) obj).LIZLLL();
                        if (toolbarMatchInterfaceLIZLLL3 == null || !arrayList3.contains(Integer.valueOf(toolbarMatchInterfaceLIZLLL3.getComponentGroupId()))) {
                            objValueOf = obj;
                            break;
                        }
                    }
                    AbstractC1622330sD6 abstractC1622330sD6 = (AbstractC1622330sD6) objValueOf;
                    if (abstractC1622330sD6 != null) {
                        abstractC1622330sD6.LJIILIIL();
                    }
                }
            }, new ALambdaS863S0100000_32(command, 69));
            arrayList2.add(new AbstractC1622700sDh() { // from class: X.0sDm
                {
                    TaskId taskId = TaskId.MarkOnDestroy;
                }

                @Override // X.AbstractC1622700sDh
                public final void LJFF(InterfaceC1622870sDy session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    session.LJ().LIZ(ITbLifecycle.State.Destroyed);
                    AbstractC1622700sDh.LIZLLL(this);
                }
            });
            arrayList2.add(new LogRecordTask());
            listEmptyList = arrayList2;
        } else if (Intrinsics.areEqual(abstractC1622520sDP, C1622560sDT.LIZIZ)) {
            AbstractC1622330sD6 abstractC1622330sD6 = c1622820sDt.LIZIZ;
            ArrayList arrayList3 = new ArrayList();
            Object obj = command.LIZJ;
            listEmptyList = arrayList3;
            if (obj instanceof ToolbarMatchInterface) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface");
                abstractC1622330sD6.LJIILJJIL((ToolbarMatchInterface) obj);
                final C1622650sDc c1622650sDc = C1622650sDc.LIZIZ;
                arrayList3.add(new AbstractC1622700sDh(c1622650sDc) { // from class: X.0sDp
                    public final C1622510sDO LJ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(TaskId.HandleBehavior);
                        Intrinsics.checkNotNullParameter(c1622650sDc, "event");
                        this.LJ = c1622650sDc;
                    }

                    @Override // X.AbstractC1622700sDh
                    public final void LJFF(InterfaceC1622870sDy session) {
                        Intrinsics.checkNotNullParameter(session, "session");
                        AbstractC1622700sDh.LJ(session, this.LJ);
                        AbstractC1622700sDh.LIZLLL(this);
                    }
                });
                listEmptyList = arrayList3;
            }
        } else if (Intrinsics.areEqual(abstractC1622520sDP, C1622550sDS.LIZIZ)) {
            ArrayList arrayList4 = new ArrayList();
            final C1622640sDb c1622640sDb2 = C1622640sDb.LIZIZ;
            arrayList4.add(new AbstractC1622700sDh(c1622640sDb2) { // from class: X.0sDp
                public final C1622510sDO LJ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(TaskId.HandleBehavior);
                    Intrinsics.checkNotNullParameter(c1622640sDb2, "event");
                    this.LJ = c1622640sDb2;
                }

                @Override // X.AbstractC1622700sDh
                public final void LJFF(InterfaceC1622870sDy session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    AbstractC1622700sDh.LJ(session, this.LJ);
                    AbstractC1622700sDh.LIZLLL(this);
                }
            });
            arrayList4.add(new RecordTask(RecordTask.Type.Wait));
            arrayList4.add(new LogRecordTask());
            listEmptyList = arrayList4;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            LIZLLL(c1622820sDt, C1622610sDY.LIZIZ);
            return;
        }
        Observable<TaskResult> observableLIZ = ((InterfaceC1622810sDs) CollectionsKt___CollectionsKt.first(listEmptyList)).LIZ(c1622820sDt);
        int size = listEmptyList.size();
        for (int i = 1; i < size; i++) {
            observableLIZ = observableLIZ.doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS47S0301000_32(this, (TbTaskFlower) c1622820sDt, (InterfaceC1622870sDy) listEmptyList, (List<? extends InterfaceC1622810sDs>) i, 0), 105)).flatMap(new AFunctionS464S0100000_32((Function1) new ALambdaS47S0301000_32(listEmptyList, (List<? extends InterfaceC1622810sDs>) i, (int) listEmptyList.get(i), (InterfaceC1622810sDs) c1622820sDt, (InterfaceC1622870sDy) 1), 10));
            Intrinsics.checkNotNullExpressionValue(observableLIZ, "flatMap(...)");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Subscribe = observableLIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS255S0300000_32(this, (TbTaskFlower) c1622820sDt, (InterfaceC1622870sDy) listEmptyList, (List<? extends InterfaceC1622810sDs>) 10), 105), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, c1622820sDt, 39), 105), new AActionS205S0300000_32(this, c1622820sDt, objectRef, 1));
        objectRef.element = Subscribe;
        if (Subscribe != 0 && (!Subscribe.isDisposed())) {
            this.LIZJ.add(Subscribe);
        }
    }

    public final void LIZLLL(InterfaceC1622870sDy interfaceC1622870sDy, AbstractC1622490sDM event) {
        C1606520rnb c1606520rnb = (C1606520rnb) this.LIZIZ.getValue();
        if (c1606520rnb != null) {
            AbstractC1622330sD6 comp = interfaceC1622870sDy.LJ();
            AbstractC1622520sDP commandType = interfaceC1622870sDy.LIZ();
            Intrinsics.checkNotNullParameter(comp, "comp");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(commandType, "commandType");
            c1606520rnb.LIZJ(new C1622460sDJ(comp, event, commandType));
        }
    }

    public static void LIZ(List list, AbstractC1622700sDh task, Function0 predicate) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (((Boolean) predicate.invoke()).booleanValue()) {
            ((ArrayList) list).add(task);
        }
    }

    public final void LIZJ(TaskResult taskResult, InterfaceC1622870sDy interfaceC1622870sDy, InterfaceC1622810sDs interfaceC1622810sDs) throws TaskFailureException {
        if (taskResult instanceof C1622590sDW) {
            C1622590sDW c1622590sDW = (C1622590sDW) taskResult;
            LIZLLL(interfaceC1622870sDy, new C1622470sDK(c1622590sDW));
            if (interfaceC1622810sDs.isComplete()) {
                throw c1622590sDW.LIZLLL;
            }
        } else if (taskResult instanceof C1622600sDX) {
            LIZLLL(interfaceC1622870sDy, new C1622480sDL((C1622600sDX) taskResult));
        }
        if (interfaceC1622810sDs.isComplete()) {
            final TaskId id = interfaceC1622810sDs.getId();
            LIZLLL(interfaceC1622870sDy, new AbstractC1622490sDM(id) { // from class: X.0sDV
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(id.name());
                    Intrinsics.checkNotNullParameter(id, "taskId");
                }
            });
        }
    }
}

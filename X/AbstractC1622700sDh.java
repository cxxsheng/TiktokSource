package X;

import Y.AOSubscribeS372S0200000_32;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.livesdk.arch.task.TaskFailureException;
import com.bytedance.android.livesdk.arch.task.TaskId;
import com.bytedance.android.livesdk.arch.task.TaskResult;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1622700sDh implements InterfaceC1622810sDs {
    public final TaskId LIZ;
    public boolean LIZIZ;
    public InterfaceC1622870sDy LIZJ;
    public ObservableEmitter<TaskResult> LIZLLL;

    public abstract void LJFF(InterfaceC1622870sDy interfaceC1622870sDy);

    @Override // X.InterfaceC1622810sDs
    public final TaskId getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1622810sDs
    public final boolean isComplete() {
        return this.LIZIZ;
    }

    public AbstractC1622700sDh(TaskId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
    }

    public boolean LJI(InterfaceC1622870sDy interfaceC1622870sDy) {
        boolean z = false;
        if (interfaceC1622870sDy != null && !interfaceC1622870sDy.LIZIZ()) {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC1622810sDs
    public final Observable<TaskResult> LIZ(InterfaceC1622870sDy session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZJ = session;
        Observable<TaskResult> observableCreate = Observable.create(new AOSubscribeS372S0200000_32(this, session, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static void LIZLLL(AbstractC1622700sDh abstractC1622700sDh) {
        abstractC1622700sDh.LIZIZ = abstractC1622700sDh.LJI(abstractC1622700sDh.LIZJ);
        ObservableEmitter<TaskResult> observableEmitter = abstractC1622700sDh.LIZLLL;
        if (observableEmitter != null) {
            final TaskId taskId = abstractC1622700sDh.LIZ;
            observableEmitter.onNext(new TaskResult(taskId) { // from class: X.0sDX
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(taskId);
                    Intrinsics.checkNotNullParameter(taskId, "taskId");
                }
            });
        }
        if (abstractC1622700sDh.LIZIZ) {
            ObservableEmitter<TaskResult> observableEmitter2 = abstractC1622700sDh.LIZLLL;
            if (observableEmitter2 != null) {
                observableEmitter2.onComplete();
            }
            abstractC1622700sDh.LIZLLL = null;
        }
    }

    public static void LJ(InterfaceC1622870sDy interfaceC1622870sDy, AbstractC1622490sDM taskEvent) {
        Intrinsics.checkNotNullParameter(interfaceC1622870sDy, "<this>");
        Intrinsics.checkNotNullParameter(taskEvent, "taskEvent");
        C1606520rnb c1606520rnbLIZIZ = interfaceC1622870sDy.LIZJ().Ud().LIZIZ();
        if ((c1606520rnbLIZIZ instanceof C1606520rnb) && c1606520rnbLIZIZ != null) {
            AbstractC1622330sD6 comp = interfaceC1622870sDy.LJ();
            AbstractC1622520sDP commandType = interfaceC1622870sDy.LIZ();
            Intrinsics.checkNotNullParameter(comp, "comp");
            Intrinsics.checkNotNullParameter(commandType, "commandType");
            c1606520rnbLIZIZ.LIZJ(new C1622460sDJ(comp, taskEvent, commandType));
        }
    }

    public static void LJII(String msg, Map map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1621890sCO.LIZ.getClass();
        InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
        if (interfaceC1621890sCOLIZ != null) {
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZJ(msg);
            if (map != null && (!map.isEmpty())) {
                for (Map.Entry entry : map.entrySet()) {
                    simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                }
            }
            interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
            C1622230sCw c1622230sCw = new C1622230sCw(msg);
            if (map != null && (!map.isEmpty())) {
                for (Map.Entry entry2 : map.entrySet()) {
                    c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                }
            }
            interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
        }
    }

    public final void LIZIZ(String str, Map map, Throwable th) {
        this.LIZIZ = LJI(this.LIZJ);
        ObservableEmitter<TaskResult> observableEmitter = this.LIZLLL;
        if (observableEmitter != null) {
            C1622590sDW c1622590sDW = new C1622590sDW(this.LIZ, new TaskFailureException(str, th));
            if (map != null) {
                ((Map) c1622590sDW.LIZIZ.getValue()).putAll(map);
            }
            observableEmitter.onNext(c1622590sDW);
        }
        if (this.LIZIZ) {
            ObservableEmitter<TaskResult> observableEmitter2 = this.LIZLLL;
            if (observableEmitter2 != null) {
                observableEmitter2.onComplete();
            }
            this.LIZLLL = null;
        }
    }
}

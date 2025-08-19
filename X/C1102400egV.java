package X;

import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0egV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102400egV {
    public static final Map<String, C1102390egU> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("exclude", new InterfaceC1102460egb() { // from class: X.0egU
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v3, types: [com.ss.android.ugc.aweme.task.core.api.ITask] */
        @Override // X.InterfaceC1102460egb
        public final void LIZ(final InterfaceC1102410egW newVideoTask) {
            ITask next;
            ITaskService iTaskServiceLJJII;
            List<ITask> listLIZIZ;
            Intrinsics.checkNotNullParameter(newVideoTask, "newVideoTask");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String strLJIIIZ = newVideoTask.LJII().LJIIIZ();
            if (strLJIIIZ == null) {
                strLJIIIZ = "watch_video";
            }
            ITaskService iTaskServiceLJJII2 = TaskServiceImpl.LJJII();
            if (iTaskServiceLJJII2 != null && (listLIZIZ = iTaskServiceLJJII2.LIZIZ(strLJIIIZ)) != null) {
                Iterator<ITask> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if ((next instanceof InterfaceC1102410egW) && (next.LJFF() == ITask.State.RUNNING || next.LJFF() == ITask.State.PAUSE || next.LJFF() == ITask.State.START)) {
                        if (next.LIZ() == ITask.Lifecycle.ACTIVE) {
                            break;
                        }
                    }
                }
                next = 0;
            } else {
                next = 0;
            }
            objectRef.element = next;
            Integer numLJIIJ = newVideoTask.LIZLLL().LJIIJ();
            if (numLJIIJ != null && numLJIIJ.intValue() == 1) {
                T t2 = objectRef.element;
                if (t2 != 0) {
                    ITask iTask = (ITask) t2;
                    ITaskService iTaskServiceLJJII3 = TaskServiceImpl.LJJII();
                    if (iTaskServiceLJJII3 != null) {
                        iTaskServiceLJJII3.LJIIIIZZ(iTask);
                    }
                }
            } else {
                objectRef.element = null;
            }
            ITaskService iTaskServiceLJJII4 = TaskServiceImpl.LJJII();
            if (iTaskServiceLJJII4 != null) {
                iTaskServiceLJJII4.LIZ(newVideoTask);
            }
            T t3 = objectRef.element;
            if (t3 != 0 && !Intrinsics.areEqual(((ITask) t3).getTaskKey(), newVideoTask.getTaskKey()) && (iTaskServiceLJJII = TaskServiceImpl.LJJII()) != null) {
                iTaskServiceLJJII.LJIIJJI(newVideoTask, new InterfaceC784100Uib() { // from class: X.0eg0
                    @Override // X.InterfaceC784100Uib
                    public final void LIZ(ITask.State originState, ITask.State destState) {
                        Intrinsics.checkNotNullParameter(originState, "originState");
                        Intrinsics.checkNotNullParameter(destState, "destState");
                        if (destState == ITask.State.FINISH) {
                            InterfaceC1102410egW interfaceC1102410egW = objectRef.element;
                            if (interfaceC1102410egW != null) {
                                InterfaceC1102410egW interfaceC1102410egW2 = interfaceC1102410egW;
                                getClass();
                                ITaskService iTaskServiceLJJII5 = TaskServiceImpl.LJJII();
                                if (iTaskServiceLJJII5 != null) {
                                    iTaskServiceLJJII5.LIZ(interfaceC1102410egW2);
                                }
                            }
                            ITaskService iTaskServiceLJJII6 = TaskServiceImpl.LJJII();
                            if (iTaskServiceLJJII6 != null) {
                                iTaskServiceLJJII6.LJIJI(newVideoTask, this);
                            }
                        }
                    }
                });
            }
        }
    }));

    public static InterfaceC1102460egb LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ.get(key);
    }
}

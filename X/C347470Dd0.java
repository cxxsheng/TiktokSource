package X;

import com.bytedance.android.ec.opt.asynctask.IDispatcher;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.ec.opt.asynctask.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347470Dd0 implements IDispatcher {
    public final List<InterfaceC347480Dd1> LIZIZ;

    public C347470Dd0() {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        arrayList.add(new InterfaceC347480Dd1() { // from class: X.0Hy3
            @Override // X.InterfaceC347480Dd1
            public final String name() {
                return "Django_startup";
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().getCommonExecutor().execute(task);
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().getCommonExecutor().remove(task);
            }
        });
        arrayList.add(new InterfaceC347480Dd1() { // from class: X.0Hxz
            @Override // X.InterfaceC347480Dd1
            public final String name() {
                return "Django_background";
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().LIZ.execute(task);
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().LIZ.remove(task);
            }
        });
        arrayList.add(new InterfaceC347480Dd1() { // from class: X.0Hy1
            @Override // X.InterfaceC347480Dd1
            public final String name() {
                return "Django_timeliness_heavy";
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().LIZJ.execute(task);
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().LIZJ.remove(task);
            }
        });
        arrayList.add(new InterfaceC347480Dd1() { // from class: X.0Hy0
            @Override // X.InterfaceC347480Dd1
            public final String name() {
                return "Django_nonTimeliness_mustBeExecuted_heavy";
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().LIZJ.execute(task);
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().LIZJ.remove(task);
            }
        });
        arrayList.add(new InterfaceC347480Dd1() { // from class: X.0Hy2
            @Override // X.InterfaceC347480Dd1
            public final String name() {
                return "Django_nonTimeliness";
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().getCommonExecutor().execute(task);
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                TaskExecutor.Companion.get().getCommonExecutor().remove(task);
            }
        });
        arrayList.add(new InterfaceC347490Dd2() { // from class: X.0Hy4
            public String LIZ = "";

            @Override // X.InterfaceC347480Dd1
            public final String name() {
                return "Django_nonTimeliness_mustBeExecuted_highFreq";
            }

            @Override // X.InterfaceC347490Dd2
            public final void setKey(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.LIZ = str;
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                if (this.LIZ.length() > 0) {
                    TaskExecutor.Companion.get().LIZ(this.LIZ, task);
                }
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                if (this.LIZ.length() > 0) {
                    TaskExecutor.Companion.get().LIZIZ(this.LIZ, task);
                }
            }
        });
        arrayList.add(new InterfaceC347490Dd2() { // from class: X.0Hy5
            public String LIZ = "";

            @Override // X.InterfaceC347480Dd1
            public final String name() {
                return "Django_timeliness_highFreq";
            }

            @Override // X.InterfaceC347490Dd2
            public final void setKey(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.LIZ = str;
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                if (this.LIZ.length() > 0) {
                    TaskExecutor.Companion.get().LIZ(this.LIZ, task);
                }
            }

            @Override // X.InterfaceC347480Dd1
            public final void LIZIZ(Task task) {
                Intrinsics.checkNotNullParameter(task, "task");
                if (this.LIZ.length() > 0) {
                    TaskExecutor.Companion.get().LIZIZ(this.LIZ, task);
                }
            }
        });
    }

    public final void LIZ(InterfaceC347460Dcz policy, Task task, int i) {
        String string;
        Intrinsics.checkNotNullParameter(policy, "policy");
        Intrinsics.checkNotNullParameter(task, "task");
        StringBuilder sb = new StringBuilder();
        while (true) {
            AbstractC347450Dcy abstractC347450DcyLIZ = policy.LIZ();
            sb.append(policy.name());
            if ((policy instanceof IReady) && Intrinsics.areEqual(policy, abstractC347450DcyLIZ)) {
                break;
            }
            sb.append("_");
            policy = abstractC347450DcyLIZ;
        }
        if (policy instanceof AbstractC347440Dcx) {
            string = ((AbstractC347440Dcx) policy).LIZIZ.toString();
        } else {
            string = "";
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC347480Dd1 interfaceC347480Dd1 = (InterfaceC347480Dd1) it.next();
            if (Intrinsics.areEqual(interfaceC347480Dd1.name(), string2)) {
                if (interfaceC347480Dd1 instanceof InterfaceC347490Dd2) {
                    ((InterfaceC347490Dd2) interfaceC347480Dd1).setKey(string);
                }
                if (i != 0) {
                    if (i == 1) {
                        interfaceC347480Dd1.LIZIZ(task);
                        return;
                    }
                    return;
                }
                interfaceC347480Dd1.LIZ(task);
                return;
            }
        }
    }
}

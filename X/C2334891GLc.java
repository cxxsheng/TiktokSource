package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.scheduler.fluency.FluencyTaskType;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMGapTaskScheduler;
import com.ss.android.ugc.aweme.im.scheduler.fluency.TaskNode;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2334891GLc implements InterfaceC2334911GLe {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final ConcurrentHashMap<String, Object> LIZLLL;
    public final ConcurrentHashMap<String, TaskNode> LJ;
    public final List<InterfaceC2334881GLb> LJFF;

    @Override // X.InterfaceC2334911GLe
    public final void LIZ(TaskNode taskNode) {
        Intrinsics.checkNotNullParameter(taskNode, "taskNode");
        this.LJ.remove(taskNode.getKey());
    }

    @Override // X.InterfaceC2334911GLe
    public final void LIZLLL(TaskNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.doPause();
    }

    @Override // X.InterfaceC2334911GLe
    public final void LIZIZ(TaskNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator<InterfaceC2334881GLb> it = this.LJFF.iterator();
        while (it.hasNext() && !it.next().LIZIZ(node)) {
        }
    }

    public C2334891GLc(String scenes) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        this.LIZ = scenes;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC2334881GLb(this) { // from class: X.1GLg
            public int a;

            @Override // X.InterfaceC2334881GLb
            public final void LIZ(int i) {
                this.a = i;
            }

            @Override // X.InterfaceC2334881GLb
            public final void LIZJ(Map<String, ? extends Object> env) {
                Intrinsics.checkNotNullParameter(env, "env");
            }

            {
                Intrinsics.checkNotNullParameter(this, "taskPool");
            }

            @Override // X.InterfaceC2334881GLb
            public final boolean LIZIZ(final TaskNode node) {
                Intrinsics.checkNotNullParameter(node, "node");
                if (node.getScheduleType() != FluencyTaskType.DEFAULT || this.a != 0) {
                    return false;
                }
                node.LIZJ = true;
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    node.LIZIZ();
                    return true;
                }
                C580930Mjg.LIZIZ(new Runnable() { // from class: X.1GLi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        node.LIZIZ();
                    }
                });
                return true;
            }
        });
        arrayList.add(new C2334941GLh(this));
        arrayList.add(new IMGapTaskScheduler(this));
        this.LJFF = arrayList;
        LJ(0);
    }

    @Override // X.InterfaceC1745960vQV
    public final void LIZJ(InterfaceC2334901GLd task) {
        TaskNode taskNodePut;
        Intrinsics.checkNotNullParameter(task, "task");
        IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commitTask, scenes: ");
        sb.append(this.LIZ);
        sb.append(", task: ");
        sb.append(task.getKey());
        sb.append(", mode: ");
        sb.append(this.LIZIZ);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        TaskNode taskNode = new TaskNode(task, this);
        if (taskNode.LIZ() && (taskNodePut = this.LJ.put(taskNode.getKey(), taskNode)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancelTask, scenes: ");
            sb2.append(this.LIZ);
            sb2.append(", task: ");
            sb2.append(taskNodePut.getKey());
            sb2.append(", mode: ");
            sb2.append(this.LIZIZ);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
            taskNodePut.LIZLLL = true;
        }
        LIZIZ(taskNode);
    }

    public final void LJ(int i) {
        if (i == this.LIZIZ) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeMode, scenes: ");
        sb.append(this.LIZ);
        sb.append(", mode: ");
        sb.append(i);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (i == 2) {
            this.LIZJ = this.LIZIZ;
        }
        this.LIZIZ = i;
        Iterator<InterfaceC2334881GLb> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i);
        }
    }
}

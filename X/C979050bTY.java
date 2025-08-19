package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.mob.AtomicTaskMob;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979050bTY extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public C979040bTX a;
    public C979100bTd b;
    public C781260Ue1 c;
    public final C979000bTT d = new C979000bTT(this);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        String str;
        super.onCleared();
        C979100bTd c979100bTd = this.b;
        if (c979100bTd != null) {
            C979110bTe c979110bTe = c979100bTd.b;
            c979110bTe.LIZ.clear();
            c979110bTe.LIZJ.clear();
        }
        C979040bTX c979040bTX = this.a;
        if (c979040bTX != null && (str = c979040bTX.LIZ) != null) {
            C979170bTk.LIZ.remove(str);
        }
    }

    public final C977820bRZ Yk1(AbstractC978980bTR task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C977820bRZ c977820bRZ = new C977820bRZ(this.b);
        ((ArrayList) c977820bRZ.LIZIZ).add(task);
        return c977820bRZ;
    }

    public final void bl1(String dsl) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(dsl, "dsl");
        if (this.a != null && dsl.length() != 0) {
            C979000bTT c979000bTT = this.d;
            C979040bTX context = this.a;
            Object objLIZ = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            c979000bTT.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                objLIZ = C021T.LIZ(dsl, AtomicTaskConfig.class);
                objCreateFailure = (AtomicTaskConfig) objLIZ;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.ta.ato3", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1873isSuccessimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                String msg = String.valueOf(thM1869exceptionOrNullimpl.getMessage());
                Intrinsics.checkNotNullParameter(msg, "msg");
                AtomicTaskMob.LIZJ("groupon_receive_task_msg", new C396701Zi("", 101, msg).LIZ());
            }
            CrashlyticsWrapper.log(4, "AtomicTask", "AtomicTaskManager parse: dsl ");
            al1((AtomicTaskConfig) objLIZ);
        }
    }

    public final void Zk1(C979070bTa config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = new C979040bTX(config.LIZ, config.LIZIZ, config.LIZJ, config.LIZLLL);
        C979040bTX c979040bTX = this.a;
        C979040bTX c979040bTX2 = null;
        if (c979040bTX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            c979040bTX = null;
        }
        this.b = new C979100bTd(c979040bTX);
        new Object() { // from class: X.0bTc
        };
        String str = config.LIZIZ;
        if (str != null) {
            C979170bTk.LIZ.put(str, this);
        }
        final C781260Ue1 c781260Ue1 = config.LJ;
        if (c781260Ue1 == null) {
            c781260Ue1 = new C781260Ue1();
        }
        this.c = c781260Ue1;
        C979040bTX commonContext = this.a;
        if (commonContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            commonContext = null;
        }
        Intrinsics.checkNotNullParameter(commonContext, "commonContext");
        for (final String str2 : c781260Ue1.LJFF().LIZIZ()) {
            InterfaceC979030bTW interfaceC979030bTW = new InterfaceC979030bTW(str2, c781260Ue1) { // from class: X.0bTb
                public final String LIZ;
                public final /* synthetic */ String LIZIZ;
                public final /* synthetic */ C781260Ue1 LIZJ;

                @Override // X.InterfaceC979030bTW
                public final String LIZ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC979030bTW
                public final String LIZIZ() {
                    if (this.LIZJ.LJI(this.LIZIZ)) {
                        return ProfileManager.VERSION;
                    }
                    return "0";
                }

                {
                    this.LIZIZ = str2;
                    this.LIZJ = c781260Ue1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("is_");
                    sb.append(str2);
                    sb.append("_show");
                    this.LIZ = StringBuilderCache.release(sb);
                }
            };
            commonContext.getClass();
            Map<String, InterfaceC979030bTW> map = commonContext.LJ;
            if (map != null) {
                map.put(interfaceC979030bTW.LIZ(), interfaceC979030bTW);
            }
        }
        C979040bTX c979040bTX3 = this.a;
        if (c979040bTX3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            c979040bTX2 = c979040bTX3;
        }
        c979040bTX2.LIZLLL = this.c;
    }

    public final void al1(AtomicTaskConfig atomicTaskConfig) {
        List<? extends InterfaceC979120bTf<?>> listFilterNotNull;
        C979100bTd c979100bTd;
        if (atomicTaskConfig != null) {
            List<String> blackTaskList = atomicTaskConfig.getBlackTaskList();
            if (blackTaskList != null && !blackTaskList.isEmpty() && (c979100bTd = this.b) != null) {
                C979110bTe c979110bTe = c979100bTd.b;
                c979110bTe.getClass();
                blackTaskList.isEmpty();
                Set<Map.Entry<String, PriorityBlockingQueue<InterfaceC979120bTf<?>>>> setEntrySet = c979110bTe.LIZ.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((PriorityBlockingQueue) ((Map.Entry) it.next()).getValue()).iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        if (blackTaskList.contains(((InterfaceC979120bTf) it2.next()).getUniqueKey())) {
                            it2.remove();
                        }
                    }
                }
            }
            C979000bTT c979000bTT = this.d;
            C979040bTX context = this.a;
            ArrayList arrayList = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            c979000bTT.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            List<AtomicTaskStruct> tasks = atomicTaskConfig.getTasks();
            if (tasks != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tasks, 10));
                Iterator<T> it3 = tasks.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(C979000bTT.LIZ(context, (AtomicTaskStruct) it3.next()));
                }
                listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
            } else {
                listFilterNotNull = null;
            }
            StringBuilder sb = new StringBuilder("AtomicTaskManager parse: config ");
            if (listFilterNotNull != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                Iterator<T> it4 = listFilterNotNull.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((AbstractC978980bTR) it4.next()).getId());
                }
            }
            sb.append(arrayList);
            sb.append(" blackTaskList: ");
            sb.append(atomicTaskConfig.getBlackTaskList());
            CrashlyticsWrapper.log(4, "AtomicTask", sb.toString());
            if (listFilterNotNull != null) {
                Iterator it5 = listFilterNotNull.iterator();
                while (it5.hasNext()) {
                    AtomicTaskMob.LIZ(((AbstractC978980bTR) it5.next()).getId());
                }
                C979100bTd c979100bTd2 = this.b;
                if (c979100bTd2 != null) {
                    c979100bTd2.LIZ(listFilterNotNull);
                }
            }
        }
    }

    public final void cl1(InterfaceC978700bSz<?> trigger, C979280bTv c979280bTv) {
        String str;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomicTaskManager trigger: ");
        sb.append(trigger.triggerType().getTrigger());
        sb.append(' ');
        C979040bTX c979040bTX = null;
        if (c979280bTv != null) {
            str = c979280bTv.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log(4, "AtomicTask", StringBuilderCache.release(sb));
        C979040bTX c979040bTX2 = this.a;
        if (c979040bTX2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            c979040bTX = c979040bTX2;
        }
        c979040bTX.getClass();
        C979100bTd c979100bTd = this.b;
        if (c979100bTd != null) {
            c979100bTd.LIZJ(trigger.triggerType(), c979280bTv);
        }
    }
}

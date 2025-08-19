package X;

import com.bytedance.android.live.initialize.IWTORepeatableTask;
import com.bytedance.android.live.initialize.IWTOSingleTask;
import com.bytedance.android.live.initialize.IWTOTask;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.state.WTOTaskStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14W7, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14W7 {
    public final List<IWTOTask> LIZ;
    public final ConcurrentHashMap<Integer, IWTOTask> LIZIZ;
    public final CopyOnWriteArrayList<IWTOTask> LIZJ;
    public final ConcurrentHashMap<WTOExecutePeriod, CopyOnWriteArrayList<IWTOTask>> LIZLLL;
    public final Map<WTOExecutePeriod, C0LV3> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C14W7(List<? extends IWTOTask> mInitTaskList) {
        Intrinsics.checkNotNullParameter(mInitTaskList, "mInitTaskList");
        this.LIZ = mInitTaskList;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new CopyOnWriteArrayList<>();
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new LinkedHashMap();
        for (IWTOTask iWTOTask : mInitTaskList) {
            if (this.LIZLLL.get(iWTOTask.taskExecutePeriod()) == null) {
                this.LIZLLL.put(iWTOTask.taskExecutePeriod(), new CopyOnWriteArrayList<>());
            }
            CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList = this.LIZLLL.get(iWTOTask.taskExecutePeriod());
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.add(iWTOTask);
            }
            this.LIZIZ.put(Integer.valueOf(iWTOTask.taskID()), iWTOTask);
        }
        for (Map.Entry<WTOExecutePeriod, CopyOnWriteArrayList<IWTOTask>> entry : this.LIZLLL.entrySet()) {
            this.LJ.put(entry.getKey(), new C0LV3(entry.getValue()));
        }
    }

    public final List<IWTOTask> LIZ(WTOExecutePeriod period) {
        WTOTaskStatus wTOTaskStatus;
        Intrinsics.checkNotNullParameter(period, "period");
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList = this.LIZLLL.get(period);
        if (copyOnWriteArrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<IWTOTask> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                IWTOTask next = it.next();
                IWTOTask iWTOTask = next;
                Intrinsics.checkNotNull(iWTOTask);
                if (C14SF.LIZ(iWTOTask).LIZIZ == WTOTaskStatus.IDLE) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                IWTOTask iWTOTask2 = (IWTOTask) it2.next();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("taskBusiness", iWTOTask2.taskBusinessInfo());
                C20324614Xx.LIZ("getExecutableTask Filter First Time", linkedHashMap.toString());
            }
            arrayList = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                IWTOTask iWTOTask3 = (IWTOTask) next2;
                if (!(iWTOTask3 instanceof IWTORepeatableTask)) {
                    if (iWTOTask3 instanceof IWTOSingleTask) {
                        IWTOSingleTask iWTOSingleTask = (IWTOSingleTask) iWTOTask3;
                        List<Integer> listTaskDependencies = iWTOSingleTask.taskDependencies();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listTaskDependencies) {
                            IWTOTask iWTOTask4 = this.LIZIZ.get(Integer.valueOf(((Number) obj).intValue()));
                            if (iWTOTask4 != null) {
                                wTOTaskStatus = C14SF.LIZ(iWTOTask4).LIZIZ;
                            } else {
                                wTOTaskStatus = null;
                            }
                            if (wTOTaskStatus == WTOTaskStatus.FINISHED) {
                                arrayList3.add(obj);
                            }
                        }
                        if (arrayList3.size() == iWTOSingleTask.taskDependencies().size()) {
                        }
                    }
                }
                arrayList.add(next2);
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                IWTOTask iWTOTask5 = (IWTOTask) it4.next();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("taskBusiness", iWTOTask5.taskBusinessInfo());
                C20324614Xx.LIZ("getExecutableTask Filter Second Time", linkedHashMap2.toString());
            }
        }
        return arrayList;
    }
}

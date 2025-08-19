package com.bytedance.android.live.core.launch;

import X.C14Y3;
import X.C14Y4;
import X.C14YB;
import X.C931440aEl;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.init.ILiveInitTaskController;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class SDKLauncher implements ILiveInitTaskController {
    public final ConcurrentHashMap<Integer, AbsTask> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Integer> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Integer> LIZJ = new ConcurrentHashMap<>();
    public int[][] LIZLLL;
    public AbsTask LJ;
    public Thread LJFF;
    public volatile boolean LJI;
    public C14Y3 LJII;

    public SDKLauncher() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SDKLauncher_<init>_mMainHandler");
    }

    public final synchronized void LIZJ() {
        if (this.LJ != null && ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            AbsTask next = this.LJ;
            while (true) {
                boolean z = true;
                if (next != null) {
                    Iterator<Integer> it = next.preTasks().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Integer next2 = it.next();
                        if (next2.intValue() != next.getTaskId() && !this.LIZ.get(next2).isFinished()) {
                            z = false;
                            break;
                        }
                    }
                    String taskBusinessInfo = next.getTaskBusinessInfo();
                    if (z && next.isIDLE()) {
                        C14Y4 c14y4 = new C14Y4(taskBusinessInfo);
                        C14Y3 c14y3 = this.LJII;
                        if (c14y3 != null) {
                            c14y3.LJFF(c14y4);
                        }
                        next.start();
                        C14Y3 c14y32 = this.LJII;
                        if (c14y32 != null) {
                            c14y32.LIZIZ(c14y4);
                        }
                    }
                    next = next.next();
                } else {
                    this.LJI = true;
                    return;
                }
            }
        }
    }

    public final synchronized void LIZLLL() {
        if (this.LJ != null && ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.LJFF = ThreadMethodProxy.currentThread();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            for (AbsTask next = this.LJ; next != null; next = next.next()) {
                C14Y4 c14y4 = new C14Y4(next.getTaskBusinessInfo());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C14Y3 c14y3 = this.LJII;
                if (c14y3 != null) {
                    c14y3.LJFF(c14y4);
                }
                next.start();
                C14Y3 c14y32 = this.LJII;
                if (c14y32 != null) {
                    c14y32.LIZIZ(c14y4);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                arrayList.add(next.getClass().getCanonicalName());
                map.put(next.getClass().getCanonicalName(), Long.valueOf(jCurrentTimeMillis3));
            }
            C931440aEl.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, arrayList, map);
            this.LJFF = null;
            this.LJI = true;
        }
    }

    public final AbsTask LIZ() {
        this.LIZLLL = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, this.LIZIZ.size(), this.LIZIZ.size());
        int[] iArr = new int[this.LIZIZ.size()];
        for (Map.Entry<Integer, Integer> entry : this.LIZIZ.entrySet()) {
            List<Integer> preTasks = this.LIZ.get(entry.getKey()).getPreTasks();
            if (preTasks != null) {
                for (Integer num : preTasks) {
                    if (num != entry.getKey()) {
                        this.LIZLLL[this.LIZIZ.get(num).intValue()][this.LIZIZ.get(entry.getKey()).intValue()] = 1;
                    }
                }
            }
        }
        Stack stack = new Stack();
        int size = this.LIZIZ.size();
        for (int i = 0; i < size; i++) {
            iArr[i] = 0;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (iArr[i2] == 0 && !LJFF(i2, iArr, stack)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.get(Integer.valueOf(i2)).getClass().getCanonicalName());
                sb.append("在环上，重新review task依赖");
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        int i3 = -1;
        AbsTask absTask = null;
        while (!stack.empty()) {
            int iIntValue = this.LIZJ.get(stack.pop()).intValue();
            if (this.LIZ.containsKey(Integer.valueOf(i3))) {
                this.LIZ.get(Integer.valueOf(i3)).append(this.LIZ.get(Integer.valueOf(iIntValue)));
            } else {
                absTask = this.LIZ.get(Integer.valueOf(iIntValue));
            }
            i3 = iIntValue;
        }
        return absTask;
    }

    @Override // com.bytedance.android.livesdkapi.init.ILiveInitTaskController
    public final void setInitTaskListener(C14Y3 c14y3) {
        this.LJII = c14y3;
    }

    public final AbsTask LIZIZ(int i) {
        return this.LIZ.get(Integer.valueOf(i));
    }

    public synchronized void launch(boolean z) {
        C14Y3 c14y3;
        C14Y3 c14y32;
        if (this.LJI) {
            return;
        }
        if (z && (c14y32 = this.LJII) != null) {
            c14y32.LIZ(new C14YB("sdk_launcher_task"));
        }
        if (this.LJ == null) {
            this.LJ = LIZ();
        }
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZJ();
        } else if (this.LJFF != null) {
            return;
        } else {
            LIZLLL();
        }
        if (z && (c14y3 = this.LJII) != null) {
            c14y3.LIZLLL(new C14YB("sdk_launcher_task"));
            this.LJII.LJ();
        }
    }

    public final void LJ(int i, AbsTask absTask) {
        if (!this.LIZ.containsKey(Integer.valueOf(i))) {
            this.LIZ.put(Integer.valueOf(i), absTask);
            int size = this.LIZIZ.size();
            this.LIZIZ.put(Integer.valueOf(i), Integer.valueOf(size));
            this.LIZJ.put(Integer.valueOf(size), Integer.valueOf(i));
        }
    }

    public final boolean LJFF(int i, int[] iArr, Stack stack) {
        iArr[i] = -1;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (this.LIZLLL[i][i2] == 1) {
                int i3 = iArr[i2];
                if (i3 < 0) {
                    return false;
                }
                if (i3 != 1 && !LJFF(i2, iArr, stack)) {
                    return false;
                }
            }
        }
        iArr[i] = 1;
        stack.push(Integer.valueOf(i));
        return true;
    }
}

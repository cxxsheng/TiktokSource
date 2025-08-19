package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor;
import java.util.Iterator;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.14zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20486514zE {
    public static final C20486514zE LIZJ = new C20486514zE();
    public static final Stack<Integer> LIZ = new Stack<>();
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);

    public final synchronized void LIZIZ(int i) {
        if (i != 1) {
            if (i == 2) {
                C20484914yy.B.getClass();
                Iterator<T> it = C20484914yy.f4153m.iterator();
                while (it.hasNext()) {
                    ((NormalTimerTaskExecutor) ((AbstractC20487214zL) it.next())).LJIIJJI();
                }
            }
        } else {
            LuckyDogPendantManager.p.LIZLLL();
        }
    }

    public final synchronized void LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hidePendant task: ");
        sb.append(i);
        sb.append(" hide");
        LuckyDogLogger.d("PendantShowConflictHandler", StringBuilderCache.release(sb));
        LIZIZ.compareAndSet(i, 0);
    }

    public final synchronized void LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPendant task: ");
        sb.append(i);
        sb.append(" show");
        LuckyDogLogger.d("PendantShowConflictHandler", StringBuilderCache.release(sb));
        LIZIZ.set(i);
    }

    public final synchronized void LJ(int i) {
        Stack<Integer> stack = LIZ;
        if (stack.contains(Integer.valueOf(i))) {
            stack.remove(Integer.valueOf(i));
        }
        stack.push(Integer.valueOf(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startExecutor tag: ");
        sb.append(i);
        LuckyDogLogger.i("PendantShowConflictHandler", StringBuilderCache.release(sb));
    }

    public final synchronized void LJFF(int i) {
        Stack<Integer> stack = LIZ;
        if (!stack.contains(Integer.valueOf(i))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopExecutor task: ");
            sb.append(i);
            sb.append(" is not exist");
            LuckyDogLogger.d("PendantShowConflictHandler", StringBuilderCache.release(sb));
            return;
        }
        stack.remove(Integer.valueOf(i));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopExecutor tag: ");
        sb2.append(i);
        LuckyDogLogger.i("PendantShowConflictHandler", StringBuilderCache.release(sb2));
    }

    public final boolean LIZ(int i) {
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        Integer numPeek;
        synchronized (this) {
            AtomicInteger atomicInteger = LIZIZ;
            if (!atomicInteger.compareAndSet(0, i)) {
                i2 = atomicInteger.get();
            } else {
                i2 = i;
            }
        }
        if (i2 != i) {
            Stack<Integer> stack = LIZ;
            if (stack.size() == 0 || ((numPeek = stack.peek()) != null && numPeek.intValue() == i)) {
                StringBuilder sb = StringBuilderCache.get();
                if (i == 1) {
                    str3 = "导量";
                } else {
                    str3 = "通用计时";
                }
                sb.append(str3);
                sb.append(" 任务为后触发的新任务，展示挂件的时候隐藏了先触发的 ");
                if (i2 == 1) {
                    str4 = "导量";
                } else {
                    str4 = "通用计时";
                }
                sb.append(str4);
                sb.append(" 任务");
                LuckyDogLogger.i("PendantShowConflictHandler", StringBuilderCache.release(sb));
                LIZIZ(i2);
                return true;
            }
        }
        if (i2 == i) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        if (i2 == 1) {
            str = "导量";
        } else {
            str = "通用计时";
        }
        sb2.append(str);
        sb2.append(" 任务为先触发的老任务，后触发 ");
        if (i == 1) {
            str2 = "导量";
        } else {
            str2 = "通用计时";
        }
        sb2.append(str2);
        sb2.append(" 任务挂件已将展示，该任务的挂件无法展示");
        LuckyDogLogger.i("PendantShowConflictHandler", StringBuilderCache.release(sb2));
        return false;
    }
}

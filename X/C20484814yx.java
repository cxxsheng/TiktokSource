package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20484814yx {
    public static PthreadTimer LIZ;
    public static C471260ITh LIZIZ;
    public static InterfaceC471270ITi LIZJ;
    public static boolean LJ;
    public static final C20484814yx LJFF = new C20484814yx();
    public static final ConcurrentHashMap<String, Integer> LIZLLL = new ConcurrentHashMap<>();

    public final synchronized void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopTimerWithScene(), sceneId = ");
        sb.append(str);
        LuckyDogLogger.d("LuckyTaskTimer", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = LIZLLL;
        concurrentHashMap.remove(str);
        if (concurrentHashMap.isEmpty()) {
            PthreadTimer pthreadTimer = LIZ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            LIZ = null;
            C471260ITh c471260ITh = LIZIZ;
            if (c471260ITh != null) {
                c471260ITh.cancel();
            }
            LIZIZ = null;
            LJ = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0ITh] */
    public final synchronized void LIZ(int i, String str) {
        C20484914yy.B.getClass();
        if (C20484914yy.f4153m.size() <= 0 && !C20484914yy.j.get()) {
            LuckyDogLogger.d("LuckyTaskTimer", "startTimerWithScene(), task null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimerWithScene(), sceneId = ");
        sb.append(str);
        sb.append(", duration = ");
        sb.append(i);
        LuckyDogLogger.d("LuckyTaskTimer", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        LIZLLL.put(str, Integer.valueOf(i));
        if (LJ) {
            return;
        }
        if (LIZIZ == null) {
            LIZIZ = new TransmitTimerTask() { // from class: X.0ITh
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public static void LIZ() {
                    InterfaceC471270ITi interfaceC471270ITi = C20484814yx.LIZJ;
                    if (interfaceC471270ITi != null) {
                        Set<String> setKeySet = C20484814yx.LIZLLL.keySet();
                        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "mSceneMap.keys");
                        interfaceC471270ITi.LIZ(setKeySet);
                    }
                    for (Map.Entry<String, Integer> entry : C20484814yx.LIZLLL.entrySet()) {
                        String key = entry.getKey();
                        int iIntValue = entry.getValue().intValue();
                        if (iIntValue > 1) {
                            C20484814yx.LIZLLL.put(key, Integer.valueOf(iIntValue - 1));
                        } else if (iIntValue > 0) {
                            C20484814yx.LIZLLL.remove(key);
                        }
                    }
                }
            };
        }
        if (LIZ == null) {
            LIZ = new PthreadTimer("LuckyTaskTimer");
        }
        PthreadTimer pthreadTimer = LIZ;
        if (pthreadTimer == null) {
            Intrinsics.throwNpe();
        }
        pthreadTimer.schedule(LIZIZ, 1000L, 1000L);
        LJ = true;
    }
}

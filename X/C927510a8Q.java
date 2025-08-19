package X;

import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.setting.LiveSearchSlideJerkOptAB;
import com.ss.android.ugc.aweme.feed.utils.task.LiveExternalState;
import com.ss.android.ugc.aweme.feed.utils.task.LiveExternalTaskScene;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a8Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927510a8Q {
    public static boolean LIZ;
    public static final CopyOnWriteArrayList<C927520a8R> LIZIZ = new CopyOnWriteArrayList<>();
    public static LiveExternalState LIZJ = LiveExternalState.IDLE;

    public static void LIZJ() {
        if (!LIZ) {
            return;
        }
        LIZ = false;
        LIZJ = LiveExternalState.IDLE;
        LIZIZ.clear();
        C1EWD.LIZJ(4, "LiveExternalTaskManager", "onDestroy success");
    }

    public static void LIZIZ() {
        int iLIZJ;
        CopyOnWriteArrayList<C927520a8R> copyOnWriteArrayList = LIZIZ;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        if (C0UIL.LIZ[LIZJ.ordinal()] == 1) {
            Iterator<C927520a8R> it = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C927520a8R next = it.next();
                C927530a8S c927530a8S = (C927530a8S) LiveSearchSlideJerkOptAB.LIZIZ.getValue();
                if (c927530a8S != null) {
                    iLIZJ = c927530a8S.LIZJ();
                } else {
                    iLIZJ = 0;
                }
                if (iLIZJ == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("runTask idlePost:");
                    sb.append(next.LIZ);
                    C1EWD.LIZJ(4, "LiveExternalTaskManager", StringBuilderCache.release(sb));
                    Runnable runnable = next.LIZIZ;
                    if (runnable != null) {
                        GlobalHandler.LIZIZ().postDelayed(runnable, 0L);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("runTask idle:");
                    sb2.append(next.LIZ);
                    C1EWD.LIZJ(4, "LiveExternalTaskManager", StringBuilderCache.release(sb2));
                    next.LIZIZ.run();
                }
                LIZIZ.remove(next);
            }
        }
    }

    public static void LIZLLL(int i) {
        if (!LIZ) {
            return;
        }
        if (i == 0) {
            LIZJ = LiveExternalState.IDLE;
        } else {
            LIZJ = LiveExternalState.BUSY;
        }
        LIZIZ();
    }

    public static void LIZ(LiveExternalTaskScene name, Runnable slideTask) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(slideTask, "slideTask");
        if (!LIZ) {
            slideTask.run();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("runTask origin:");
            sb.append(name);
            C1EWD.LIZJ(4, "LiveExternalTaskManager", StringBuilderCache.release(sb));
            return;
        }
        LIZIZ.add(new C927520a8R(name, slideTask));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("runTask store:");
        sb2.append(name);
        C1EWD.LIZJ(4, "LiveExternalTaskManager", StringBuilderCache.release(sb2));
        LIZIZ();
    }
}

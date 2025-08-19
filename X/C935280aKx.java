package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task.AtlasLiveScene;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task.AtlasSceneState;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.performance.task.AtlasSlideScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935280aKx {
    public static boolean LIZIZ;
    public static final C935280aKx LIZ = new C935280aKx();
    public static final LinkedBlockingQueue<C935620aLV> LIZJ = new LinkedBlockingQueue<>();
    public static AtlasSceneState LIZLLL = AtlasSceneState.IDLE;
    public static AtlasLiveScene LJ = AtlasLiveScene.DEFAULT;
    public static AtlasSlideScene LJFF = AtlasSlideScene.IDLE;

    public static void LIZJ() {
        if (!LIZIZ) {
            return;
        }
        LIZIZ = false;
        LJFF = AtlasSlideScene.IDLE;
        LJ = AtlasLiveScene.DEFAULT;
        LIZLLL = AtlasSceneState.IDLE;
        LIZJ.clear();
        ALogger.i("AtlasAsyncExecutor", "onDestroy success");
    }

    public static void LIZIZ() throws InterruptedException {
        if (LIZJ.isEmpty()) {
            return;
        }
        if (C0UIG.LIZ[LIZLLL.ordinal()] != 1) {
            return;
        }
        while (true) {
            LinkedBlockingQueue<C935620aLV> linkedBlockingQueue = LIZJ;
            if (!linkedBlockingQueue.isEmpty()) {
                try {
                    C935620aLV c935620aLVTake = linkedBlockingQueue.take();
                    Intrinsics.checkNotNullExpressionValue(c935620aLVTake, "take(...)");
                    C935620aLV c935620aLV = c935620aLVTake;
                    TTExecutors.getNormalExecutor().submit(c935620aLV.LIZIZ);
                    new StringBuilder();
                    ALogger.d("AtlasAsyncExecutor", O.C("runTask submit ", c935620aLV.LIZ));
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv4.mo.c.b.a.li.pe.ta.AtlasAsyncExecutor", "runTasks", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ALogger.e("AtlasAsyncExecutor", O.C("runTask error:", e.getMessage()));
                }
            } else {
                return;
            }
        }
    }

    public static void LIZLLL(AtlasLiveScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LIZIZ) {
            return;
        }
        LJ = scene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLiveSceneChanged ");
        sb.append(scene);
        ALogger.d("AtlasAsyncExecutor", StringBuilderCache.release(sb));
        if (LJ != AtlasLiveScene.ENTER_FEED && LJ != AtlasLiveScene.ENTER && LJFF != AtlasSlideScene.SETTLING) {
            LIZLLL = AtlasSceneState.IDLE;
        } else {
            LIZLLL = AtlasSceneState.BUSY;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onStateChanged ");
        sb2.append(LIZLLL);
        ALogger.d("AtlasAsyncExecutor", StringBuilderCache.release(sb2));
        LIZIZ();
    }

    public static void LIZ(Runnable asyncTask, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(asyncTask, "asyncTask");
        if (!LIZIZ) {
            TTExecutors.getNormalExecutor().submit(asyncTask);
            ALogger.i("AtlasAsyncExecutor", "runTask origin:".concat(name));
            return;
        }
        C935620aLV c935620aLV = new C935620aLV(name, asyncTask);
        try {
            LIZJ.put(c935620aLV);
            ALogger.i("AtlasAsyncExecutor", "runTask store:".concat(name));
            LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.mo.c.b.a.li.pe.ta.AtlasAsyncExecutor", "executeLiveTask", "java/lang/Exception", ProfileManager.VERSION);
            c935620aLV.LIZIZ.run();
            ALogger.e("AtlasAsyncExecutor", "runTask error:" + name + ' ' + e.getMessage());
        }
    }
}

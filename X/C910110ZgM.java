package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910110ZgM implements IRoomLifecycleObserverAdapter, WeakHandler.IHandler {
    public static final C910110ZgM a = new C910110ZgM();
    public static final WeakHandler b;
    public static boolean c;
    public static Room d;
    public static final RunnableC910120ZgN e;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomBackground() {
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZgN] */
    static {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), a);
        QmiHandler.setName2(weakHandler, "AiResolutionInRoomLifecycleObserver_<clinit>_mHandle");
        b = weakHandler;
        e = new Runnable() { // from class: X.0ZgN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinkedList<Long> roomListNotToPredictResolution;
                IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                C907840Zch c907840Zch = C907840Zch.LIZ;
                long jLIZJ = c907840Zch.getValue().LIZJ() * 1000;
                Room room = C910110ZgM.d;
                if (room == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room = null;
                }
                if (!c907840Zch.getValue().LIZIZ()) {
                    if (iAiService == null || (roomListNotToPredictResolution = iAiService.getRoomListNotToPredictResolution()) == null || roomListNotToPredictResolution.contains(Long.valueOf(room.getId()))) {
                        QmiHandler.removeCallbacksAndMessages2(C910110ZgM.b, null);
                        return;
                    }
                } else {
                    if (iAiService != null) {
                    }
                    C910110ZgM.b.postDelayed(this, jLIZJ);
                }
                iAiService.setResolutionStrategyInput(room, 1);
                iAiService.triggerResolutionPredict();
                C910110ZgM.b.postDelayed(this, jLIZJ);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(com.bytedance.android.livesdkapi.depend.model.live.IRoom r10) {
        /*
            r9 = this;
            java.lang.String r0 = "room"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r8 = r10
            com.bytedance.android.livesdkapi.depend.model.live.Room r8 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r8
            X.C910110ZgM.d = r8
            boolean r0 = com.bytedance.android.live.uikit.base.LiveFlavorUtils.isDouyin
            if (r0 == 0) goto L69
            java.lang.Class<com.bytedance.android.live.ai.api.IAiService> r0 = com.bytedance.android.live.ai.api.IAiService.class
            com.bytedance.android.live.base.IService r7 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.ai.api.IAiService r7 = (com.bytedance.android.live.ai.api.IAiService) r7
            X.0Zch r4 = X.C907840Zch.LIZ
            java.lang.Object r0 = r4.getValue()
            X.0Zcj r0 = (X.C907860Zcj) r0
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r4.getValue()
            X.0Zcj r0 = (X.C907860Zcj) r0
            int r0 = r0.LIZJ()
            long r2 = (long) r0
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            java.lang.Object r0 = r4.getValue()
            X.0Zcj r0 = (X.C907860Zcj) r0
            boolean r0 = r0.LIZIZ()
            r6 = 1
            r5 = 0
            if (r0 != 0) goto L6a
            if (r7 == 0) goto L69
            java.util.LinkedList r4 = r7.getRoomListNotToPredictResolution()
            if (r4 == 0) goto L69
            long r0 = r8.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r4.contains(r0)
            if (r0 != 0) goto L69
        L56:
            r7.setResolutionStrategyInput(r10, r5)
            r7.triggerResolutionPredict()
        L5c:
            boolean r0 = X.C910110ZgM.c
            if (r0 != 0) goto L69
            com.bytedance.common.utility.collection.WeakHandler r1 = X.C910110ZgM.b
            X.0ZgN r0 = X.C910110ZgM.e
            r1.postDelayed(r0, r2)
            X.C910110ZgM.c = r6
        L69:
            return
        L6a:
            if (r7 == 0) goto L5c
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C910110ZgM.LJL(com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomExit(long j, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (c) {
            QmiHandler.removeCallbacksAndMessages2(b, null);
            c = false;
        }
    }
}

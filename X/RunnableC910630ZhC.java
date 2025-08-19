package X;

import android.os.Bundle;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC910630ZhC implements Runnable {
    public static final RunnableC910630ZhC a = new RunnableC910630ZhC();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Long l;
        ILiveService liveService;
        ILiveRoomService iLiveRoomServiceRoomService;
        IPullStreamService iPullStreamService;
        InterfaceC912590ZkM featureManager;
        ILivePlayerClient livePlayerClient;
        long jCurrentTimeMillis = System.currentTimeMillis() - C910620ZhB.g;
        C910640ZhD c910640ZhD = C910620ZhB.b;
        if (jCurrentTimeMillis >= c910640ZhD.LJIIL()) {
            if (C910620ZhB.f != null && C910620ZhB.p != null) {
                C910620ZhB c910620ZhB = C910620ZhB.a;
                Long l2 = C910620ZhB.f;
                Intrinsics.checkNotNull(l2);
                long jLongValue = l2.longValue();
                c910620ZhB.getClass();
                boolean z = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start pre pull stream, roomBundle is ");
                sb.append(C910620ZhB.p);
                C911390ZiQ.LIZ("LAI-SkylightPreloadPredictManager", StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(C910620ZhB.s, Boolean.TRUE)) {
                    c910620ZhB.LJ("preload");
                }
                IPullStreamService iPullStreamService2 = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
                if (iPullStreamService2 != null && (livePlayerClient = iPullStreamService2.getLivePlayerClient(jLongValue, C910620ZhB.p)) != null && livePlayerClient.isPlaying()) {
                    return;
                }
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null && Intrinsics.areEqual(featureManager.getFeature("enter_from_merge", ""), "homepage_follow") && Intrinsics.areEqual(featureManager.getFeature("preview_room_id", ""), String.valueOf(jLongValue))) {
                    return;
                }
                Bundle bundle = C910620ZhB.p;
                if (bundle != null) {
                    bundle.putInt("livesdk_live_ai_pre_play", 3);
                }
                if (c910640ZhD.LJ() && (iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class)) != null) {
                    iPullStreamService.preCreateSurface(C1606010rmm.LIZIZ.appContext().context(), jLongValue, C910620ZhB.p);
                }
                IPullStreamService iPullStreamService3 = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
                if (iPullStreamService3 != null) {
                    iPullStreamService3.prePullStream(jLongValue, C910620ZhB.p);
                }
                if (c910640ZhD.LJFF() && (liveService = TTLiveService.getLiveService()) != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
                    iLiveRoomServiceRoomService.preEnterRoom(jLongValue, C910620ZhB.p);
                }
                C910620ZhB.g = System.currentTimeMillis();
                C910620ZhB.l = true;
                RunnableC910660ZhF runnableC910660ZhF = C910620ZhB.v;
                if (runnableC910660ZhF == null || (l = C910620ZhB.h) == null) {
                    return;
                }
                GlobalHandler.LIZIZ().postDelayed(runnableC910660ZhF, l.longValue());
                return;
            }
            C910620ZhB.a.LJ("other");
            return;
        }
        C910620ZhB.a.LJ("wait");
    }
}

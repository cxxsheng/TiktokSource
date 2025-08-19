package X;

import android.os.Bundle;
import com.bytedance.android.live.ai.impl.services.liveHeadPreload.LiveHeadPreloadPredictManager;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Zgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC910350Zgk implements Runnable {
    public static final RunnableC910350Zgk a = new RunnableC910350Zgk();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        String strJoinToString$default;
        Set<String> setKeySet;
        LiveHeadPreloadPredictManager liveHeadPreloadPredictManager = LiveHeadPreloadPredictManager.a;
        Room room = LiveHeadPreloadPredictManager.g;
        liveHeadPreloadPredictManager.getClass();
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start pre pull stream, roomBundle is ");
        Bundle bundle = LiveHeadPreloadPredictManager.e;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setKeySet, null, null, null, 0, null, null, 63, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        C911390ZiQ.LIZ("LAI-LiveHeadPreloadPredictManager", StringBuilderCache.release(sb));
        if (room == null) {
            liveHeadPreloadPredictManager.LJIIJ("room is null when preload");
            C911390ZiQ.LIZIZ("LAI-LiveHeadPreloadPredictManager", "room is null when preload");
            liveHeadPreloadPredictManager.LJIIIIZZ("room is null when preload");
            return;
        }
        if (liveHeadPreloadPredictManager.LJII()) {
            liveHeadPreloadPredictManager.LJIIJ("is in limit time when preload");
            C911390ZiQ.LIZLLL("LAI-LiveHeadPreloadPredictManager", "is in limit time when preload");
            liveHeadPreloadPredictManager.LJIIIIZZ("limit when preload");
            return;
        }
        IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
        if (iPullStreamService != null && iPullStreamService.prePullStream(room.getId(), LiveHeadPreloadPredictManager.e)) {
            C911390ZiQ.LIZLLL("LAI-LiveHeadPreloadPredictManager", "preload success");
            liveHeadPreloadPredictManager.LJIIIIZZ("preload");
            liveHeadPreloadPredictManager.LJIIJ("preload");
            LiveHeadPreloadPredictManager.j = System.currentTimeMillis();
            GlobalHandler.LIZIZ().postDelayed(LiveHeadPreloadPredictManager.f5558m, LiveHeadPreloadPredictManager.i);
            return;
        }
        C911390ZiQ.LIZIZ("LAI-LiveHeadPreloadPredictManager", "stream error when preload");
        liveHeadPreloadPredictManager.LJIIIIZZ("stream error when preload");
        liveHeadPreloadPredictManager.LJIIJ("stream error");
    }
}

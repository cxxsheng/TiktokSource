package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.EpisodeIdPreloadRequest;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930800aDj extends AbstractC930810aDk<C930820aDl, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        InterfaceC2266921DhP interfaceC2266921DhPLJI;
        C073D c073dLIZIZ;
        C2306971FBs c2306971FBsLJI;
        C930820aDl params = (C930820aDl) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC930830aDm interfaceC930830aDmLJIIIIZZ = C1756906nc.LJIIIIZZ();
        if (interfaceC930830aDmLJIIIIZZ != null && interfaceC930830aDmLJIIIIZZ.LIZIZ()) {
            try {
                Episode episode = (Episode) GsonHelper.get().fromJson(params.LIZ(), Episode.class);
                if (episode != null && episode.getPlayVideoModel() != null && (interfaceC2266921DhPLJI = C1756906nc.LJI()) != null && (c073dLIZIZ = interfaceC2266921DhPLJI.LIZIZ()) != null && (c2306971FBsLJI = c073dLIZIZ.LJI()) != null) {
                    long idExt = episode.getIdExt();
                    ReplayVideoPositionInfo.Companion.getClass();
                    c2306971FBsLJI.preLoad(new EpisodeIdPreloadRequest(idExt, new ReplayVideoPositionInfo(-1000L, -1000L, false, true), "preload_jsb"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.pre182", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke parse error: ");
                sb.append(e);
                ALogger.e("PreloadReplayMethod", StringBuilderCache.release(sb));
            }
        }
    }
}

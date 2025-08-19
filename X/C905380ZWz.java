package X;

import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.LivePlayerAdapter;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.android.livesdkapi.player.preload.model.PlayerPreloadRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.strategy.LiveStrategyManager;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905380ZWz implements InterfaceC282940AwD {
    public static C0ZX1 LIZIZ;
    public static final C905380ZWz LIZ = new C905380ZWz();
    public static final PlayerFeatureConfig LIZJ = (PlayerFeatureConfig) LivePlayer.playerService().getConfig(PlayerFeatureConfig.class);

    @Override // X.InterfaceC282940AwD
    public final void LIZ(final PlayerPreloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enqueueConnect, request: ");
            sb.append(request);
            C0ZZ2.LIZJ("LivePlayerPreConnectManager", StringBuilderCache.release(sb));
            C906950ZbG c906950ZbGLJI = C906950ZbG.LJI();
            Runnable runnable = new Runnable() { // from class: X.0ZWy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    new Callable<Boolean>(request) { // from class: X.0ZWx
                        public final PlayerPreloadRequest a;

                        @Override // java.util.concurrent.Callable
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final Boolean call() throws JSONException {
                            if (this.a.LIZJ.length() == 0) {
                                return Boolean.FALSE;
                            }
                            Integer num = C905350ZWw.LJI;
                            String str = "";
                            if (num != null && num.intValue() == 1) {
                                LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
                                PlayerPreloadRequest playerPreloadRequest = this.a;
                                String streamData = playerPreloadRequest.LIZJ;
                                String str2 = playerPreloadRequest.LIZLLL;
                                if (str2 != null) {
                                    str = str2;
                                }
                                Intrinsics.checkNotNullParameter(streamData, "streamData");
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("PreRedirectEnable", C905350ZWw.LJII);
                                jSONObject.put("PreBackSourceEnable", C905350ZWw.LJIIIIZZ);
                                LiveStrategyManager.inst().PreProcessor(streamData, str, jSONObject);
                            } else {
                                JSONObject jSONObject2 = new JSONObject();
                                String str3 = this.a.LIZLLL;
                                if (str3 != null) {
                                    str = str3;
                                }
                                jSONObject2.put("resolution", str);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("{\"stream_info\":");
                                sb2.append(this.a.LIZJ);
                                sb2.append(",\"extra_info\":");
                                sb2.append(jSONObject2);
                                sb2.append('}');
                                String streamData2 = StringBuilderCache.release(sb2);
                                LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
                                Intrinsics.checkNotNullParameter(streamData2, "streamData");
                                LiveStrategyManager.inst().setRoomInfo(streamData2, 50, 0L);
                            }
                            C0ZZ2.LJII("LivePlayerPreConnectManager", "call pre-connect succeed! reqeust:" + this.a);
                            return Boolean.TRUE;
                        }

                        {
                            Intrinsics.checkNotNullParameter(request, "request");
                            this.a = request;
                        }
                    }.call();
                }
            };
            long j = request.LIZ;
            c906950ZbGLJI.getClass();
            TransmitHandler transmitHandler = C905980ZZh.LIZ().LIZ;
            if (transmitHandler != null) {
                transmitHandler.postDelayed(runnable, j);
            }
        }
    }
}

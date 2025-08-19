package com.bytedance.android.live.ai.impl.services.dynamicsr;

import X.AbstractC911030Zhq;
import X.C0ZP4;
import X.C908210ZdI;
import X.C910190ZgU;
import X.C910540Zh3;
import X.C911390ZiQ;
import X.InterfaceC910580Zh7;
import X.InterfaceC911610Zim;
import X.RunnableC910550Zh4;
import X.RunnableC910570Zh6;
import Y.AObjectS160S0100000_22;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class DsrStrategyManager implements InterfaceC911610Zim {
    public static long b;
    public static boolean c;
    public static C910540Zh3 f;
    public static final DsrStrategyManager a = new DsrStrategyManager();
    public static int d = -1;
    public static final LimitedQueue<WeakReference<InterfaceC910580Zh7>> e = new LimitedQueue<>(3);
    public static final RunnableC910570Zh6 g = RunnableC910570Zh6.a;
    public static final RunnableC910550Zh4 h = RunnableC910550Zh4.a;
    public static final DsrStrategyManager$playerEventObserver$1 i = new ILivePlayerEventObserver() { // from class: com.bytedance.android.live.ai.impl.services.dynamicsr.DsrStrategyManager$playerEventObserver$1
        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void onRelease() {
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void onStallEnd() {
            ILivePlayerEventObserver.DefaultImpls.onStallEnd(this);
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void onStallStart() {
            ILivePlayerEventObserver.DefaultImpls.onStallStart(this);
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
            ILivePlayerEventObserver.DefaultImpls.onStreamTrafficOverUsed(this, iLivePlayerClient);
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void LIZIZ(State curState) {
            Intrinsics.checkNotNullParameter(curState, "curState");
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void LIZLLL(LivePlayerClient player) {
            Intrinsics.checkNotNullParameter(player, "player");
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void LIZJ(ILivePlayerClient player) {
            Intrinsics.checkNotNullParameter(player, "player");
            if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                DsrStrategyManager.a.LJ(player);
            } else {
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS853S0100000_22(player, 270));
            }
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void LJ(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject) {
            ILivePlayerEventObserver.DefaultImpls.LIZIZ(iLivePlayerClient, jSONObject);
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
            ILivePlayerEventObserver.DefaultImpls.onStreamPreparePlay(this, iLivePlayerClient, liveRequest);
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
        public final void LIZ(State state, String str, C0ZP4 c0zp4) {
            ILivePlayerEventObserver.DefaultImpls.LIZ(state, str, c0zp4);
        }
    };

    public static Pair LIZLLL() {
        if (C908210ZdI.LIZ.getValue().LIZIZ().size() >= 2) {
            return new Pair(Long.valueOf(((Number) CollectionsKt___CollectionsKt.first((List) r4)).intValue() * 1000), Long.valueOf(((Number) CollectionsKt___CollectionsKt.last((List) r4)).intValue() * 1000));
        }
        return new Pair(0L, 0L);
    }

    public final void LIZJ() {
        JSONArray jsonArray;
        C910540Zh3 c910540Zh3 = f;
        if (c910540Zh3 == null || !c910540Zh3.LIZ.isPlaying()) {
            return;
        }
        if (c910540Zh3.LIZLLL.LJI(c910540Zh3.LJFF().getFirst())) {
            LIZIZ(DsrReason.AI_SKIP);
            return;
        }
        if (d > 0 && C908210ZdI.LIZ.getValue().LJFF()) {
            LIZIZ(DsrReason.CACHE);
            d--;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - b;
        C908210ZdI c908210ZdI = C908210ZdI.LIZ;
        if (jCurrentTimeMillis < c908210ZdI.getValue().LIZ() * 1000) {
            if (c908210ZdI.getValue().LJFF()) {
                LIZIZ(DsrReason.TIME_LIMIT);
                return;
            }
            return;
        }
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start dsr predict, record= ");
        sb.append(c910540Zh3);
        C911390ZiQ.LIZ("LAI-DSRStrategyManager", StringBuilderCache.release(sb));
        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
        final String strLJ = c910540Zh3.LJ();
        JSONObject jSONObject = new JSONObject();
        synchronized (DsrHelper.class) {
            jsonArray = DsrHelper.LIZ.jsonArray();
        }
        final JSONObject jSONObjectPutOpt = jSONObject.putOpt("performances", jsonArray).putOpt("sr_status", Boolean.valueOf(c910540Zh3.LIZ.isSrUsed())).putOpt("create_scene", c910540Zh3.LJFF().getFirst()).putOpt("use_scene", c910540Zh3.LJFF().getSecond()).putOpt("index", c910540Zh3.LJ());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt, "putOpt(...)");
        AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(strLJ, jSONObjectPutOpt, this) { // from class: X.0Zh5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strLJ, this, "client_super_resolution", jSONObjectPutOpt, false);
                Intrinsics.checkNotNullParameter(strLJ, "token");
                Intrinsics.checkNotNullParameter(jSONObjectPutOpt, "params");
                Intrinsics.checkNotNullParameter(this, "callback");
            }
        });
    }

    public final void LJ(ILivePlayerClient iLivePlayerClient) {
        LifecycleOwner lifecycleOwner = iLivePlayerClient.getLifecycleOwner();
        IRoomEventHub eventHub = iLivePlayerClient.getEventHub();
        eventHub.getPlaying().observe(lifecycleOwner, new AObjectS160S0100000_22(iLivePlayerClient, 0));
        eventHub.getStopped().observe(lifecycleOwner, new AObjectS160S0100000_22(iLivePlayerClient, 1));
    }

    public static void LIZIZ(DsrReason dsrReason) {
        C910540Zh3 c910540Zh3 = f;
        if (c910540Zh3 == null) {
            return;
        }
        if (dsrReason == DsrReason.AI_ERROR || dsrReason == DsrReason.AI_SKIP) {
            c = c910540Zh3.LIZLLL();
        }
        c910540Zh3.LIZJ(dsrReason, c);
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply sr= ");
        sb.append(c910540Zh3);
        C911390ZiQ.LIZJ("LAI-DSRStrategyManager", StringBuilderCache.release(sb));
        GlobalHandler.LIZIZ().postDelayed(h, ((Number) LIZLLL().getSecond()).longValue());
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        if (inferResponse.LIZ && (inferResponse instanceof C910190ZgU)) {
            C910190ZgU c910190ZgU = (C910190ZgU) inferResponse;
            c = c910190ZgU.LJFF;
            d = c910190ZgU.LJI;
            boolean z = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dynamic sr result = ");
            sb.append(c);
            C911390ZiQ.LIZ("LAI-DSRStrategyManager", StringBuilderCache.release(sb));
            C908210ZdI c908210ZdI = C908210ZdI.LIZ;
            c908210ZdI.getValue().LIZIZ = c;
            b = System.currentTimeMillis();
            if (c908210ZdI.getValue().LJFF()) {
                LIZIZ(DsrReason.AI_SUCCESS);
                return;
            }
            return;
        }
        LIZIZ(DsrReason.AI_ERROR);
    }
}

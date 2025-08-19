package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData;
import com.ss.ugc.live.sdk.msg.unify.network.UnifyWSState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DJ2, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DJ2 implements C1DKF {
    public PthreadHandlerThreadV2 LIZ;
    public final C1DKW LIZIZ;
    public final C1DHT LIZJ;
    public final UnifyWSState LIZLLL;
    public final C1DJ4 LJ;
    public C2257891DIy LJFF;
    public final C1DJ3 LJI;
    public final C1DK5 LJII;
    public final UnifyMessageConfig LJIIIIZZ;

    @Override // X.C1DKF
    public final void onRelease() {
        C2257891DIy c2257891DIy = this.LJFF;
        if (c2257891DIy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unifyMessageProvider");
        }
        QmiHandler.removeCallbacksAndMessages2(c2257891DIy.b, null);
        QmiHandler.removeCallbacksAndMessages2(c2257891DIy.c, null);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LIZ;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
        }
    }

    @Override // X.C1DKF
    public final void onStart() {
        C2257891DIy c2257891DIy = this.LJFF;
        if (c2257891DIy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unifyMessageProvider");
        }
        Message messageObtainMessage = c2257891DIy.c.obtainMessage(101);
        if (messageObtainMessage != null) {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // X.C1DKF
    public final void onInit() {
        this.LJIIIIZZ.LIZLLL();
        this.LIZ = null;
        Looper looper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "looper");
        this.LJFF = new C2257891DIy(looper, this.LJ, this.LIZIZ, this.LIZJ, this.LJIIIIZZ, this.LIZLLL);
        QmiHandler.setName2(new TransmitHandler(looper), "UnifyMessageManager_onInit_coreHandler");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1DJ3] */
    public C1DJ2(UnifyMessageConfig unifyMessageConfig) {
        Intrinsics.checkNotNullParameter(unifyMessageConfig, "unifyMessageConfig");
        this.LJIIIIZZ = unifyMessageConfig;
        this.LIZIZ = new C1DKW(new C2257131DGa().get());
        C1DHT c1dht = new C1DHT(unifyMessageConfig.logger(), unifyMessageConfig.monitor());
        this.LIZJ = c1dht;
        this.LIZLLL = new UnifyWSState(unifyMessageConfig.LIZJ(), c1dht);
        this.LJ = new C1DJ4();
        this.LJI = new InterfaceC2257921DJb() { // from class: X.1DJ3
            @Override // X.InterfaceC2257921DJb
            public final void LIZ(C1DJ0 bridge) throws JSONException {
                Intrinsics.checkNotNullParameter(bridge, "bridge");
                C2257891DIy c2257891DIy = this.LIZ.LJFF;
                if (c2257891DIy == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("unifyMessageProvider");
                }
                c2257891DIy.getClass();
                C1DHT c1dht2 = c2257891DIy.n;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregister bridge: ");
                sb.append(bridge.LJ());
                C1618190s6Q.LIZJ(c1dht2, StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service", bridge.LJIIJ());
                jSONObject.put("method", bridge.LJIIIIZZ());
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                Iterator it = ((ArrayList) bridge.LJIIIZ()).iterator();
                while (it.hasNext()) {
                    UMGWCustomData uMGWCustomData = (UMGWCustomData) it.next();
                    jSONObject3.put(uMGWCustomData.key, uMGWCustomData.value);
                }
                C1DHT c1dht3 = c2257891DIy.n;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ttlive_im_unified_channel_biz_unregister_");
                sb2.append(bridge.LJIIIIZZ());
                c1dht3.monitor(StringBuilderCache.release(sb2), jSONObject, jSONObject2, jSONObject3);
                c2257891DIy.b.sendMessage(c2257891DIy.b.obtainMessage(112, bridge));
            }
        };
        C1DK5 c1dk5 = new C1DK5(this, c1dht);
        this.LJII = c1dk5;
        c1dk5.LIZ.LIZLLL(C1DK6.LIZ);
    }

    public final InterfaceC2257321DGt LIZ(C2257331DGu config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!Intrinsics.areEqual(this.LJII.LIZ.LIZIZ(), C1DKA.LIZ)) {
            this.LJII.LIZ.LIZLLL(C1DK8.LIZ);
        }
        C1DJ0 c1dj0 = new C1DJ0(Long.valueOf(C2258021DJl.LIZ.incrementAndGet()).longValue(), this.LIZLLL, config, this.LJ, this.LJI);
        C1DJ4 c1dj4 = this.LJ;
        c1dj4.getClass();
        c1dj4.LIZ.put(Long.valueOf(c1dj0.d), c1dj0);
        C2257891DIy c2257891DIy = this.LJFF;
        if (c2257891DIy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unifyMessageProvider");
        }
        c2257891DIy.LJIIJ();
        return c1dj0;
    }
}

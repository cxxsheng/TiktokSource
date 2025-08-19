package X;

import Y.AObjectS160S0100000_22;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0ZTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904370ZTc {
    public static final long LJIIIIZZ;
    public static final long LJIIIZ;
    public ILivePlayerClient LIZ;
    public Function1<? super Boolean, Unit> LIZIZ;
    public C0ZP4 LIZJ;
    public Long LIZLLL;
    public boolean LJ;
    public final TransmitHandler LJFF;
    public final RunnableC904390ZTe LJI;
    public final RunnableC904380ZTd LJII;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LJIIIIZZ = timeUnit.toMillis(10L);
        LJIIIZ = timeUnit.toMillis(3L);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZTe] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZTd] */
    public C904370ZTc() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StreamPrefetchService_<init>_handler");
        this.LJFF = transmitHandler;
        this.LJI = new Runnable() { // from class: X.0ZTe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ("timeout");
            }
        };
        this.LJII = new Runnable() { // from class: X.0ZTd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ("delayRelease trigger");
            }
        };
    }

    public final void LIZ(String str) {
        Function1<? super Boolean, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFailure_");
            sb.append(str);
            LIZJ(StringBuilderCache.release(sb));
        }
        this.LIZIZ = null;
    }

    @Subscribe
    public final void onEvent(C904420ZTh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Long l = event.LIZ;
        if (this.LJ && Intrinsics.areEqual(l, this.LIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releasePrefetch_");
            sb.append(l);
            LIZJ(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reset trigger by: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4 = 4
            java.lang.String r3 = "StreamPrefetchService"
            X.C1EWD.LIZJ(r4, r3, r0)
            X.0ZP4 r1 = r5.LIZJ
            r2 = 0
            if (r1 == 0) goto L70
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r5.LIZ
            if (r0 == 0) goto L6e
            X.0ZPw r0 = r0.context()
            if (r0 == 0) goto L6e
            X.0ZP4 r0 = r0.LIZJ
        L27:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L70
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "stopPlayer, scene:"
            r1.append(r0)
            X.0ZP4 r0 = r5.LIZJ
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.LIZ()
        L3e:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1EWD.LIZJ(r4, r3, r0)
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r5.LIZ
            if (r0 == 0) goto L4f
            r0.stop()
        L4f:
            r5.LIZ = r2
            r5.LIZIZ = r2
            r5.LIZJ = r2
            r5.LIZLLL = r2
            r0 = 0
            r5.LJ = r0
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r5.LJFF
            X.0ZTe r0 = r5.LJI
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r5.LJFF
            X.0ZTd r0 = r5.LJII
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.unregister(r5)
            return
        L6c:
            r0 = r2
            goto L3e
        L6e:
            r0 = r2
            goto L27
        L70:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "stopPlayer cancel, prefetchScene:"
            r1.append(r0)
            X.0ZP4 r0 = r5.LIZJ
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.LIZ()
        L81:
            r1.append(r0)
            java.lang.String r0 = ", useScene:"
            r1.append(r0)
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r5.LIZ
            if (r0 == 0) goto La6
            X.0ZPw r0 = r0.context()
            if (r0 == 0) goto La6
            X.0ZP4 r0 = r0.LIZJ
            if (r0 == 0) goto La6
            java.lang.String r0 = r0.LIZ()
        L9b:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1EWD.LIZJ(r4, r3, r0)
            goto L4f
        La6:
            r0 = r2
            goto L9b
        La8:
            r0 = r2
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C904370ZTc.LIZJ(java.lang.String):void");
    }

    public final void LIZIZ(Room room, C904400ZTf streamConfig, Function1<? super Boolean, Unit> onResult) {
        LifecycleOwner lifecycleOwner;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        Boolean boolValueOf;
        List<LiveCoreSDKData.Quality> qualityList;
        Intrinsics.checkNotNullParameter(streamConfig, "streamConfig");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (room != null && room.getId() > 0) {
            if (this.LJ) {
                onResult.invoke(Boolean.FALSE);
                return;
            }
            boolean z = true;
            this.LJ = true;
            this.LIZLLL = Long.valueOf(room.getId());
            this.LIZIZ = onResult;
            this.LIZJ = streamConfig.LIZ;
            EventBusWrapper.register(this);
            ILivePlayerClient iLivePlayerClientCreateClient = LivePlayer.playerService().createClient(new C903750ZQs(streamConfig.LIZ, String.valueOf(room.getId()), null, true, false, false, null, false, 2004));
            this.LIZ = iLivePlayerClientCreateClient;
            if (iLivePlayerClientCreateClient != null) {
                String resolution = streamConfig.LIZIZ;
                LiveRequest.Builder builder = new LiveRequest.Builder();
                String multiStreamData = room.getMultiStreamData();
                if (multiStreamData == null) {
                    multiStreamData = "";
                }
                builder.streamData(multiStreamData);
                LiveMode streamType = room.getStreamType();
                Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
                builder.LIZJ(C0ZTC.LIZ(streamType));
                builder.LJIIIIZZ = true;
                builder.LJI = true;
                builder.mute(true);
                builder.LJIILJJIL = 1;
                if (resolution != null && resolution.length() != 0) {
                    room.init();
                    StreamUrl streamUrl = room.getStreamUrl();
                    if (streamUrl != null && (qualityList = streamUrl.getQualityList()) != null) {
                        if ((qualityList instanceof Collection) && qualityList.isEmpty()) {
                            z = false;
                            boolValueOf = Boolean.valueOf(z);
                        } else {
                            Iterator<T> it = qualityList.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(resolution, ((LiveCoreSDKData.Quality) it.next()).sdkKey)) {
                                    break;
                                }
                            }
                            z = false;
                            boolValueOf = Boolean.valueOf(z);
                        }
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        Intrinsics.checkNotNullParameter(resolution, "resolution");
                        builder.LIZIZ = resolution;
                    } else {
                        builder.LIZIZ = "";
                    }
                }
                iLivePlayerClientCreateClient.stream(builder.build(), null);
            }
            ILivePlayerClient iLivePlayerClient2 = this.LIZ;
            if (iLivePlayerClient2 != null && (lifecycleOwner = iLivePlayerClient2.getLifecycleOwner()) != null && (iLivePlayerClient = this.LIZ) != null && (eventHub = iLivePlayerClient.getEventHub()) != null) {
                eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 210));
                eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 211));
                eventHub.getPlayComplete().observe(lifecycleOwner, new C507580Jof(new ALambdaS906S0100000_22(this, 341)));
                eventHub.getPlayerMediaError().observe(lifecycleOwner, new C507580Jof(new ALambdaS906S0100000_22(this, 342)));
                eventHub.getLiveEnd().observe(lifecycleOwner, new C507580Jof(new ALambdaS906S0100000_22(this, 343)));
            }
            this.LJFF.postDelayed(this.LJI, LJIIIZ);
            this.LJFF.postDelayed(this.LJII, LJIIIIZZ);
            return;
        }
        onResult.invoke(Boolean.FALSE);
    }
}

package X;

import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.digitalman.api.depend.SEIFromType;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioFormat;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0P8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644280P8t implements InterfaceC2278411Dzw {
    public Disposable LIZJ;
    public InterfaceC644260P8r LIZLLL;
    public boolean LJ;
    public final TransmitHandler LJIILJJIL;
    public C644150P8g LJIILL;
    public final C0P90 LJIILLIIL;
    public final C644310P8w LJIIZILJ;
    public final C0P99 LJIJ;
    public final CopyOnWriteArrayList<C0P98> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<C0P9E> LIZIZ = new CopyOnWriteArrayList<>();
    public final HashSet<String> LJFF = new HashSet<>();
    public final HashSet<String> LJI = new HashSet<>();
    public String LJII = "";
    public final ArrayList<String> LJIIIIZZ = new ArrayList<>();
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public final LongSparseArray<C0P9F> LJIIJJI = new LongSparseArray<>();
    public final LongSparseArray<Disposable> LJIIL = new LongSparseArray<>();
    public final CompositeDisposable LJIILIIL = new CompositeDisposable();

    @Override // X.InterfaceC2278411Dzw
    public final void LJIILIIL() {
        C644150P8g c644150P8g = this.LJIILL;
        if (c644150P8g != null) {
            String uid = this.LJIIIZ;
            Intrinsics.checkNotNullParameter(uid, "uid");
            c644150P8g.LIZJ(uid, null);
        }
    }

    @Override // X.InterfaceC2278411Dzw
    public final void stopRecord() {
        C644150P8g c644150P8g = this.LJIILL;
        if (c644150P8g != null) {
            RTCEngine rTCEngine = c644150P8g.LJ;
            if (rTCEngine != null) {
                rTCEngine.disableAudioFrameCallback(AudioFrameCallbackMethod.AUDIO_FRAME_CALLBACK_RECORD);
            }
            RTCEngine rTCEngine2 = c644150P8g.LJ;
            if (rTCEngine2 != null) {
                rTCEngine2.stopAudioCapture();
            }
        }
    }

    @Override // X.InterfaceC2278411Dzw
    public final void startRecord() {
        C644150P8g c644150P8g = this.LJIILL;
        if (c644150P8g != null) {
            RTCEngine rTCEngine = c644150P8g.LJ;
            if (rTCEngine != null) {
                rTCEngine.enableAudioFrameCallback(AudioFrameCallbackMethod.AUDIO_FRAME_CALLBACK_RECORD, new AudioFormat(AudioSampleRate.fromId(c644150P8g.LJIIJ.LIZ), AudioChannel.fromId(c644150P8g.LJIIJ.LIZIZ)));
            }
            RTCEngine rTCEngine2 = c644150P8g.LJ;
            if (rTCEngine2 != null) {
                rTCEngine2.startAudioCapture();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0P90] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0P8w] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0P99] */
    public C644280P8t() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DigitalManRtcManager_<init>_rtcHandler");
        this.LJIILJJIL = transmitHandler;
        this.LJIILLIIL = new C644220P8n() { // from class: X.0P90
            @Override // X.InterfaceC644110P8c
            public final void LIZ(final String str) {
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P93
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = str;
                        if (str2 != null) {
                            C644280P8t c644280P8t2 = c644280P8t;
                            c644280P8t2.LJIIIIZZ.add(str2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append(" onRemoteRtcUserJoined");
                            ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
                            Iterator<C0P98> it = c644280P8t2.LIZ.iterator();
                            while (it.hasNext()) {
                                it.next().onUserJoined(str2);
                            }
                        }
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void LIZIZ(final String str) {
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P91
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = str;
                        if (str2 != null) {
                            C644280P8t c644280P8t2 = c644280P8t;
                            c644280P8t2.LJIIIIZZ.remove(str2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append(" onRemoteRtcUserLeave");
                            ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
                            Iterator<C0P98> it = c644280P8t2.LIZ.iterator();
                            while (it.hasNext()) {
                                it.next().LIZIZ(str2);
                            }
                            c644280P8t2.LJFF.remove(str2);
                        }
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void LIZJ(final int i) {
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P97
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CopyOnWriteArrayList<C0P98> copyOnWriteArrayList = c644280P8t.LIZ;
                        int i2 = i;
                        Iterator<C0P98> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().LIZLLL(i2);
                        }
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void LJFF(final String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P92
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLeaveRtcRoomSuccess: ");
                        sb.append(reason);
                        ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
                        c644280P8t.getClass();
                        C644280P8t c644280P8t2 = c644280P8t;
                        c644280P8t2.LJ = false;
                        c644280P8t2.getClass();
                        c644280P8t.LJIIIIZZ.clear();
                        CopyOnWriteArrayList<C0P98> copyOnWriteArrayList = c644280P8t.LIZ;
                        String str = reason;
                        Iterator<C0P98> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().LJ(str);
                        }
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void LJ(final int i, final String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P8v
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onJoinRtcRoomFailed:");
                        sb.append(i);
                        sb.append(' ');
                        sb.append(errorMsg);
                        ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
                        Disposable disposable = c644280P8t.LIZJ;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        CopyOnWriteArrayList<C0P98> copyOnWriteArrayList = c644280P8t.LIZ;
                        int i2 = i;
                        String str = errorMsg;
                        Iterator<C0P98> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().LJII(i2, new IllegalStateException(str));
                        }
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void LJI(final Integer num, final String str) {
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P96
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual(str, c644280P8t.LJII)) {
                            CopyOnWriteArrayList<C0P98> copyOnWriteArrayList = c644280P8t.LIZ;
                            Integer num2 = num;
                            Iterator<C0P98> it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                C0P98 next = it.next();
                                if (num2 != null) {
                                    num2.intValue();
                                }
                                next.LJI();
                            }
                        }
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void onRoomMessageReceived(final String str, final String str2) {
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P95
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        if (Intrinsics.areEqual(str, c644280P8t.LJIIJ) && IsNotNullOrEmptyKt.isNotNullOrEmpty(str2)) {
                            CopyOnWriteArrayList<C0P9E> copyOnWriteArrayList = c644280P8t.LIZIZ;
                            String str4 = str2;
                            Iterator<C0P9E> it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                C0P9E next = it.next();
                                if (str4 == null) {
                                    str3 = "";
                                } else {
                                    str3 = str4;
                                }
                                next.LIZJ(str3);
                            }
                        }
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void onUserMessageReceived(final String str, final String str2) {
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P94
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        String str4;
                        if (Intrinsics.areEqual(str, c644280P8t.LJIIJ) && IsNotNullOrEmptyKt.isNotNullOrEmpty(str2)) {
                            CopyOnWriteArrayList<C0P9E> copyOnWriteArrayList = c644280P8t.LIZIZ;
                            String str5 = str2;
                            Iterator<C0P9E> it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                C0P9E next = it.next();
                                if (str5 == null) {
                                    str4 = "";
                                } else {
                                    str4 = str5;
                                }
                                next.LIZLLL(str4);
                            }
                        }
                        if (Intrinsics.areEqual(str, c644280P8t.LJIIIZ) && IsNotNullOrEmptyKt.isNotNullOrEmpty(str2)) {
                            CopyOnWriteArrayList<C0P9E> copyOnWriteArrayList2 = c644280P8t.LIZIZ;
                            String str6 = str2;
                            Iterator<C0P9E> it2 = copyOnWriteArrayList2.iterator();
                            while (it2.hasNext()) {
                                C0P9E next2 = it2.next();
                                if (str6 == null) {
                                    str3 = "";
                                } else {
                                    str3 = str6;
                                }
                                next2.LIZIZ(str3);
                            }
                        }
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void onUserMessageSendResult(final long j, final int i) {
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P8z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<C0P9E> it = c644280P8t.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ();
                        }
                        C0P9F c0p9f = c644280P8t.LJIIJJI.get(j);
                        if (c0p9f != null) {
                            int i2 = i;
                            long j2 = j;
                            if (i2 == 0) {
                                c0p9f.onSuccess(j2);
                            } else {
                                c0p9f.LIZ(i2, j2, "服务端错误");
                            }
                        }
                        c644280P8t.LJIIJJI.remove(j);
                        Disposable disposable = c644280P8t.LJIIL.get(j);
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        c644280P8t.LJIIL.remove(j);
                    }
                });
            }

            @Override // X.InterfaceC644110P8c
            public final void LIZLLL(final String rtcRoomId, final String rtcUserId) {
                Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P8u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Disposable disposable = c644280P8t.LIZJ;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        if (c644280P8t.LJ) {
                            ALogger.e("DigitalManRtcManager", "rtc start succeed when engine is stopping or stopped,ignore");
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(rtcUserId);
                        sb.append(" onJoinRtcRoomSuccess ");
                        sb.append(rtcRoomId);
                        ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
                        C644280P8t c644280P8t2 = c644280P8t;
                        c644280P8t2.LJIIIIZZ.add(c644280P8t2.LJII);
                        c644280P8t.getClass();
                        Iterator<C0P98> it = c644280P8t.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LJFF();
                        }
                    }
                });
            }
        };
        this.LJIIZILJ = new C644210P8m() { // from class: X.0P8w
            @Override // X.InterfaceC644140P8f
            public final void LIZ() {
                Iterator<C0P98> it = this.LIZ.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }

            @Override // X.InterfaceC644140P8f
            public final void LIZJ(final List<C644130P8e> speakers) {
                Intrinsics.checkNotNullParameter(speakers, "speakers");
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P8x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int size = speakers.size();
                        for (int i = 0; i < size; i++) {
                            speakers.get(i);
                        }
                        int size2 = speakers.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            int i3 = speakers.get(i2).LIZIZ;
                        }
                        int size3 = speakers.size();
                        for (int i4 = 0; i4 < size3; i4++) {
                            speakers.get(i4);
                        }
                        int size4 = speakers.size();
                        for (int i5 = 0; i5 < size4; i5++) {
                            speakers.get(i5);
                        }
                        Iterator<C0P98> it = c644280P8t.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZJ();
                        }
                    }
                });
            }

            @Override // X.InterfaceC644140P8f
            public final void onFirstRemoteAudioFrame(final String interactId) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P8y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CopyOnWriteArrayList<C0P98> copyOnWriteArrayList = c644280P8t.LIZ;
                        String str = interactId;
                        Iterator<C0P98> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().onFirstRemoteAudioFrame(str);
                        }
                    }
                });
            }

            @Override // X.InterfaceC644140P8f
            public final void LIZIZ(final RemoteStreamKey remoteStreamKey, final ByteBuffer message) {
                Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
                Intrinsics.checkNotNullParameter(message, "message");
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0ywL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual(remoteStreamKey.userId, c644280P8t.LJIIIZ)) {
                            EventBusWrapper.post(new C1881010ywK(new C1881000ywJ(SEIFromType.DHMan, message, remoteStreamKey.userId)));
                        }
                        if (Intrinsics.areEqual(remoteStreamKey.userId, c644280P8t.LJIIJ)) {
                            EventBusWrapper.post(new C1881010ywK(new C1881000ywJ(SEIFromType.Server, message, remoteStreamKey.userId)));
                        }
                    }
                });
            }
        };
        this.LJIJ = new InterfaceC644200P8l() { // from class: X.0P99
            @Override // X.InterfaceC644200P8l
            public final void LIZ(final C2179691ACe audioData) {
                Intrinsics.checkNotNullParameter(audioData, "audioData");
                final C644280P8t c644280P8t = this.LIZ;
                c644280P8t.LJIIZILJ(new Runnable() { // from class: X.0P9A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC644260P8r interfaceC644260P8r = c644280P8t.LIZLLL;
                        if (interfaceC644260P8r != null) {
                            interfaceC644260P8r.LIZ(audioData);
                        }
                    }
                });
            }
        };
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LIZIZ() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        LJIILIIL();
        C644150P8g c644150P8g = this.LJIILL;
        if (c644150P8g != null) {
            ALogger.i("DHRtcManager", "rtc leaveRoom");
            RTCRoomImpl rTCRoomImpl = c644150P8g.LJFF;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.leaveRoom();
            }
            if (c644150P8g.LJFF != null) {
                ALogger.i("DHRtcManager", "destroyRtcRoom");
                RTCRoomImpl rTCRoomImpl2 = c644150P8g.LJFF;
                Intrinsics.checkNotNull(rTCRoomImpl2);
                rTCRoomImpl2.destroy();
                c644150P8g.LJFF = null;
            }
            RTCEngine.destroyRTCEngineMulti(c644150P8g.LJ);
        }
        this.LJ = true;
        this.LJFF.clear();
        this.LJI.clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" stop rtcEngine");
        ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJI(C1E1H callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZLLL = callBack;
    }

    public final void LJIIZILJ(Runnable runnable) {
        this.LJIILJJIL.post(runnable);
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJFF(float f) {
        int i = (int) (f * 100);
        C644150P8g c644150P8g = this.LJIILL;
        if (c644150P8g != null) {
            c644150P8g.LIZIZ(this.LJIIIZ, i);
        }
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJII(float f) {
        int i = (int) (f * 100);
        C644150P8g c644150P8g = this.LJIILL;
        if (c644150P8g != null) {
            c644150P8g.LIZIZ(this.LJIIJ, i);
        }
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJIIIIZZ(C0P9E rtcListener) {
        Intrinsics.checkNotNullParameter(rtcListener, "rtcListener");
        this.LIZIZ.add(rtcListener);
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJIIJJI(C0P9E rtcListener) {
        Intrinsics.checkNotNullParameter(rtcListener, "rtcListener");
        this.LIZIZ.remove(rtcListener);
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJIIL(C1E0F rtcListener) {
        Intrinsics.checkNotNullParameter(rtcListener, "rtcListener");
        this.LIZ.add(rtcListener);
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LIZJ(C1E0F rtcListener) {
        Intrinsics.checkNotNullParameter(rtcListener, "rtcListener");
        if (this.LIZ.contains(rtcListener)) {
            this.LIZ.remove(rtcListener);
        }
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LIZLLL(FrameLayout parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        C644150P8g c644150P8g = this.LJIILL;
        if (c644150P8g != null) {
            String uid = this.LJIIIZ;
            Intrinsics.checkNotNullParameter(uid, "uid");
            if (parentView.getChildCount() == 0) {
                c644150P8g.LJIIIZ = new KeepSurfaceTextureView(c644150P8g.LIZ, null);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(parentView);
                parentView.addView(c644150P8g.LJIIIZ, layoutParams);
            } else {
                View childAt = parentView.getChildAt(0);
                if (childAt != null && (childAt instanceof KeepSurfaceTextureView)) {
                    c644150P8g.LJIIIZ = (TextureView) childAt;
                } else {
                    c644150P8g.LJIIIZ = new KeepSurfaceTextureView(c644150P8g.LIZ, null);
                    ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(parentView);
                    parentView.addView(c644150P8g.LJIIIZ, layoutParams2);
                }
            }
            c644150P8g.LIZJ(uid, c644150P8g.LJIIIZ);
        }
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJIILLIIL(this.LJIIJ, reason, z);
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJIIIZ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJIILLIIL(this.LJIIIZ, reason, z);
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJIIJ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJIILL(this.LJIIJ, reason, z);
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LJIILJJIL(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJIILL(this.LJIIIZ, reason, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // X.InterfaceC2278411Dzw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendMessage(java.lang.String r7, X.C0P9F r8) {
        /*
            r6 = this;
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0P8g r1 = r6.LJIILL
            if (r1 == 0) goto L38
            java.lang.String r2 = r6.LJIIJ
            java.lang.String r0 = "uid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.bytertc.engine.RTCRoomImpl r1 = r1.LJFF
            if (r1 == 0) goto L38
            com.ss.bytertc.engine.type.MessageConfig r0 = com.ss.bytertc.engine.type.MessageConfig.RELIABLE_ORDERED
            long r1 = r1.sendUserMessage(r2, r7, r0)
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L44
            r3 = -1
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L2f
            java.lang.String r3 = "客户端错误：RTCRoom未实例化"
        L28:
            if (r8 == 0) goto L2e
            int r0 = (int) r1
            r8.LIZ(r0, r1, r3)
        L2e:
            return
        L2f:
            r3 = -2
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L3a
            java.lang.String r3 = "客户端错误：指定接收方uid为空"
            goto L28
        L38:
            r1 = -99
        L3a:
            X.0P8g r0 = r6.LJIILL
            if (r0 != 0) goto L41
            java.lang.String r3 = "客户端错误：RTCEngine未创建"
            goto L28
        L41:
            java.lang.String r3 = "客户端错误：未知错误"
            goto L28
        L44:
            if (r8 == 0) goto L4b
            android.util.LongSparseArray<X.0P9F> r0 = r6.LJIIJJI
            r0.put(r1, r8)
        L4b:
            X.0P9C r0 = X.C0P9C.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0P9D r0 = (X.C0P9D) r0
            long r3 = r0.LIZ()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.Observable r3 = io.reactivex.Observable.timer(r3, r0)
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r5 = r3.compose(r0)
            kotlin.jvm.internal.ALambdaS43S0100100_15 r4 = new kotlin.jvm.internal.ALambdaS43S0100100_15
            r0 = 0
            r4.<init>(r6, r1, r0)
            Y.AConsumerS102S0100000_15 r3 = new Y.AConsumerS102S0100000_15
            r0 = 2
            r3.<init>(r4, r0)
            io.reactivex.disposables.Disposable r3 = r5.subscribe(r3)
            io.reactivex.disposables.CompositeDisposable r0 = r6.LJIILIIL
            r0.add(r3)
            android.util.LongSparseArray<io.reactivex.disposables.Disposable> r0 = r6.LJIIL
            r0.put(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C644280P8t.sendMessage(java.lang.String, X.0P9F):void");
    }

    public final void LJIILL(String interactId, String str, boolean z) {
        if (z) {
            if (!this.LJFF.contains(interactId)) {
                C644150P8g c644150P8g = this.LJIILL;
                if (c644150P8g != null) {
                    Intrinsics.checkNotNullParameter(interactId, "interactId");
                    RTCRoomImpl rTCRoomImpl = c644150P8g.LJFF;
                    if (rTCRoomImpl != null) {
                        rTCRoomImpl.subscribeStreamAudio(interactId, false);
                    }
                }
                this.LJFF.add(interactId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("muteRemoteAudioStream remoteUid:");
                sb.append(interactId);
                sb.append(" mute:");
                sb.append(z);
                sb.append(" reason:");
                sb.append(str);
                ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (!this.LJFF.contains(interactId)) {
            return;
        }
        C644150P8g c644150P8g2 = this.LJIILL;
        if (c644150P8g2 != null) {
            Intrinsics.checkNotNullParameter(interactId, "interactId");
            RTCRoomImpl rTCRoomImpl2 = c644150P8g2.LJFF;
            if (rTCRoomImpl2 != null) {
                rTCRoomImpl2.subscribeStreamAudio(interactId, true);
            }
        }
        this.LJFF.remove(interactId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("muteRemoteAudioStream remoteUid:");
        sb2.append(interactId);
        sb2.append(" mute:");
        sb2.append(z);
        sb2.append(" reason:");
        sb2.append(str);
        ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb2));
    }

    public final void LJIILLIIL(String interactId, String str, boolean z) {
        if (z) {
            if (!this.LJI.contains(interactId)) {
                C644150P8g c644150P8g = this.LJIILL;
                if (c644150P8g != null) {
                    Intrinsics.checkNotNullParameter(interactId, "interactId");
                    RTCRoomImpl rTCRoomImpl = c644150P8g.LJFF;
                    if (rTCRoomImpl != null) {
                        rTCRoomImpl.subscribeStreamVideo(interactId, false);
                    }
                }
                this.LJI.add(interactId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("muteRemoteVideoStream remoteUid:");
                sb.append(interactId);
                sb.append(" mute:");
                sb.append(z);
                sb.append(" reason:");
                sb.append(str);
                ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (!this.LJI.contains(interactId)) {
            return;
        }
        C644150P8g c644150P8g2 = this.LJIILL;
        if (c644150P8g2 != null) {
            Intrinsics.checkNotNullParameter(interactId, "interactId");
            RTCRoomImpl rTCRoomImpl2 = c644150P8g2.LJFF;
            if (rTCRoomImpl2 != null) {
                rTCRoomImpl2.subscribeStreamVideo(interactId, true);
            }
        }
        this.LJI.remove(interactId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("muteRemoteVideoStream remoteUid:");
        sb2.append(interactId);
        sb2.append(" mute:");
        sb2.append(z);
        sb2.append(" reason:");
        sb2.append(str);
        ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb2));
    }

    public final void LJIJ(Context context, String rtcExtInfo, String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" startEngine");
        ALogger.d("DigitalManRtcManager", StringBuilderCache.release(sb));
        this.LJIILL = new C644150P8g(context, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ);
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        if (!TextUtils.isEmpty(rtcExtInfo)) {
            try {
                C644160P8h c644160P8h = new C644160P8h();
                JSONObject jSONObject = new JSONObject(rtcExtInfo);
                c644160P8h.LIZ = jSONObject.optString(Constants.APP_ID);
                c644160P8h.LIZIZ = jSONObject.optString("token");
                c644160P8h.LIZJ = jSONObject.optString("room_id");
                String strOptString = jSONObject.optString("client_uid");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                c644160P8h.LIZLLL = strOptString;
                c644160P8h.LJFF = jSONObject.optString("extra_info");
                if (str != null) {
                    c644160P8h.LIZ = str;
                }
                C644150P8g c644150P8g = this.LJIILL;
                if (c644150P8g != null) {
                    try {
                        c644150P8g.LJI = c644160P8h;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("rtc.device_id", ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId());
                        ALogger.i("DHRtcManager", "createRTCVideo");
                        EngineConfig engineConfig = new EngineConfig();
                        engineConfig.context = c644150P8g.LIZ;
                        engineConfig.appID = c644160P8h.LIZ;
                        engineConfig.parameters = jSONObject2;
                        RTCEngine rTCEngineCreateRTCEngineMulti = RTCEngine.createRTCEngineMulti(engineConfig, c644150P8g.LJIIJJI);
                        c644150P8g.LJ = rTCEngineCreateRTCEngineMulti;
                        if (rTCEngineCreateRTCEngineMulti != null) {
                            rTCEngineCreateRTCEngineMulti.setBusinessId(c644160P8h.LJ);
                        }
                        RTCEngine rTCEngine = c644150P8g.LJ;
                        if (rTCEngine != null) {
                            rTCEngine.registerAudioFrameObserver(c644150P8g.LJIILIIL);
                        }
                        if (c644150P8g.LJ != null) {
                            if (c644150P8g.LJFF != null) {
                                ALogger.i("DHRtcManager", "destroyRtcRoom");
                                RTCRoomImpl rTCRoomImpl = c644150P8g.LJFF;
                                Intrinsics.checkNotNull(rTCRoomImpl);
                                rTCRoomImpl.destroy();
                                c644150P8g.LJFF = null;
                            }
                            ALogger.i("DHRtcManager", "createRTCRoom");
                            RTCEngine rTCEngine2 = c644150P8g.LJ;
                            Intrinsics.checkNotNull(rTCEngine2);
                            RTCRoom rTCRoomCreateRTCRoom = rTCEngine2.createRTCRoom(c644160P8h.LIZJ);
                            Intrinsics.checkNotNull(rTCRoomCreateRTCRoom, "null cannot be cast to non-null type com.ss.bytertc.engine.RTCRoomImpl");
                            RTCRoomImpl rTCRoomImpl2 = (RTCRoomImpl) rTCRoomCreateRTCRoom;
                            c644150P8g.LJFF = rTCRoomImpl2;
                            if (rTCRoomImpl2 != null) {
                                rTCRoomImpl2.setRTCRoomEventHandler(c644150P8g.LJIIL);
                            }
                            c644150P8g.LIZ();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.dig3.byt.ba.DHRtcEngine", "initAndJoin", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.i("DHRtcManager", e.getMessage());
                    }
                }
                this.LJI.add(this.LJIIIZ);
                this.LJFF.add(this.LJIIIZ);
                this.LJI.add(this.LJIIJ);
                this.LJFF.add(this.LJIIJ);
                Disposable disposable = this.LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                Observable<Long> observableTimer = Observable.timer(C0P9C.LIZ.getValue().LIZIZ(), TimeUnit.MILLISECONDS);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.LIZJ = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 1), 2));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.dig3.byt.ut.dh", "partengcon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC2278411Dzw
    public final void LIZ(final Context context, final String rtcExtInfo, final String str, String str2, String str3, String str4) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" startDigitalManRtc");
        ALogger.i("DigitalManRtcManager", StringBuilderCache.release(sb));
        if (str2 != null) {
            this.LJII = str2;
        }
        if (str3 != null) {
            this.LJIIIZ = str3;
        }
        if (str4 != null) {
            this.LJIIJ = str4;
        }
        if (C0P9C.LIZ.getValue().LIZJ()) {
            LJIIZILJ(new Runnable() { // from class: X.0P9B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.LJIJ(context, rtcExtInfo, str);
                }
            });
        } else {
            LJIJ(context, rtcExtInfo, str);
        }
    }
}

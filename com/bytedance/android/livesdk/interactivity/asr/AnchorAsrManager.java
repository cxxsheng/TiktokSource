package com.bytedance.android.livesdk.interactivity.asr;

import X.C04YG;
import X.C1447190nec;
import X.C1578820r4v;
import X.C1601400rfL;
import X.C1636900sab;
import X.C1906007Rv;
import X.C1950207dh;
import X.C1E3Z;
import X.C2271221DoL;
import X.C2279251E3c;
import X.C2279351E3m;
import X.C2279361E3n;
import X.C2279381E3p;
import X.C2359291HGy;
import X.C944720aaB;
import X.HandlerThreadC2214011BeG;
import X.InterfaceC1162204Zt;
import X.InterfaceC1578810r4u;
import X.InterfaceC1579380r5p;
import X.InterfaceC2214021BeH;
import X.InterfaceC2279481E3z;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.asr.utils.AnchorAsrUtils;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.asr.AnchorAsrManager;
import com.bytedance.android.livesdk.interactivity.asr.widget.AnchorAsrHintWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.xiaomi.push.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS173S1100000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS98S1000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class AnchorAsrManager implements InterfaceC1578810r4u, ILiveStream.IAudioFrameAvailableListener, Handler.Callback {
    public final int A;
    public final Lazy B;
    public final Lazy C;
    public C2279351E3m D;
    public final C2279361E3n a;
    public boolean b;
    public LiveCore c;
    public C2279251E3c d;
    public C1E3Z e;
    public final C2271221DoL f;
    public int g;
    public C1578820r4v h;
    public long i;
    public Disposable j;
    public final Map<String, C1636900sab> k;
    public final Queue<C1636900sab> l;

    /* renamed from: m, reason: collision with root package name */
    public int f6580m;
    public boolean n;
    public C1601400rfL o;
    public boolean p;
    public boolean q;
    public final int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6581t;
    public long u;
    public volatile int v;
    public volatile boolean w;
    public volatile HandlerThreadC2214011BeG x;
    public volatile TransmitHandler y;
    public final CopyOnWriteArrayList<InterfaceC2279481E3z> z;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJFF(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final boolean LJ() {
        C1578820r4v c1578820r4v = this.h;
        C2279251E3c c2279251E3c = this.d;
        if ((c2279251E3c == null || !c2279251E3c.LIZLLL()) && c1578820r4v != null && this.g > 0 && System.currentTimeMillis() - c1578820r4v.LIZIZ < 5000) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1578810r4u
    public final void release() {
        if (!this.b) {
            return;
        }
        C1950207dh.LIZJ("AnchorAsrManager release");
        this.b = false;
        LiveCore liveCore = this.c;
        if (liveCore != null) {
            liveCore.removeAudioFrameAvailableListener(this);
        }
        this.c = null;
        HandlerThreadC2214011BeG handlerThreadC2214011BeG = this.x;
        if (handlerThreadC2214011BeG != null) {
            handlerThreadC2214011BeG.quit();
        }
        this.x = null;
        this.y = null;
        this.w = false;
    }

    @Override // X.InterfaceC1578810r4u
    public final void LIZ(InterfaceC2279481E3z listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.z.remove(listener);
    }

    @Override // X.InterfaceC1578810r4u
    public final void LIZLLL(AnchorAsrHintWidget listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.z.add(listener);
    }

    @Override // X.InterfaceC1578810r4u
    public final void LIZIZ(C1578820r4v userAction) {
        TransmitHandler transmitHandler;
        Intrinsics.checkNotNullParameter(userAction, "userAction");
        if (this.w && (transmitHandler = this.y) != null) {
            transmitHandler.sendMessage(transmitHandler.obtainMessage(1, userAction));
        }
    }

    public final void LJI(final Function1<? super InterfaceC2279481E3z, Unit> function1) {
        Iterator<InterfaceC2279481E3z> it = this.z.iterator();
        while (it.hasNext()) {
            final InterfaceC2279481E3z next = it.next();
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.1E3q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function1<InterfaceC2279481E3z, Unit> function12 = function1;
                    InterfaceC2279481E3z interfaceC2279481E3z = next;
                    Intrinsics.checkNotNull(interfaceC2279481E3z);
                    function12.invoke(interfaceC2279481E3z);
                }
            });
        }
    }

    @Override // X.InterfaceC1578810r4u
    public final void LIZJ(LiveCore liveCore) {
        if (liveCore == null) {
            C1950207dh.LIZ("LiveCore is null");
            return;
        }
        if (this.b) {
            return;
        }
        C1950207dh.LIZJ("AnchorAsrManager init");
        this.b = true;
        this.c = liveCore;
        this.x = new HandlerThreadC2214011BeG("AnchorAsrWorker", -2, new InterfaceC2214021BeH() { // from class: X.1E3g
            @Override // X.InterfaceC2214021BeH
            public final void LIZIZ() {
                File fileLIZJ;
                Boolean boolValueOf;
                AnchorAsrManager anchorAsrManager = this.LIZ;
                anchorAsrManager.getClass();
                C1950207dh.LIZJ("AnchorAsrWorker quit");
                anchorAsrManager.f.LIZ();
                C2279251E3c c2279251E3c = anchorAsrManager.d;
                if (c2279251E3c != null && c2279251E3c.LJ) {
                    c2279251E3c.LJ(BuildConfig.BUILD_TYPE);
                    c2279251E3c.LJ = false;
                    c2279251E3c.LIZLLL.destroyEngine();
                    c2279251E3c.LIZIZ.set(0);
                }
                anchorAsrManager.d = null;
                C1E3Z c1e3z = anchorAsrManager.e;
                if (c1e3z != null && (fileLIZJ = C1E3V.LIZJ(c1e3z.LJIIJ.LIZJ)) != null) {
                    try {
                        if (fileLIZJ.exists()) {
                            boolValueOf = Boolean.valueOf(FilesKt__UtilsKt.deleteRecursively(fileLIZJ));
                        } else {
                            boolValueOf = null;
                        }
                        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                            c1e3z.LJ("delete anchor_asr_audio success");
                        } else {
                            c1e3z.LJFF("delete anchor_asr_audio failed");
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.eng.asr2", "delaufidir", "java/lang/Exception", ProfileManager.VERSION);
                        SafetyGuard.ensureNotReachHere("AnchorAsr delete anchor_asr_audio dir failed", null, e);
                    }
                }
                C1E3Z c1e3z2 = anchorAsrManager.e;
                if (c1e3z2 != null && c1e3z2.LJ) {
                    c1e3z2.LJ(BuildConfig.BUILD_TYPE);
                    c1e3z2.LJ = false;
                    c1e3z2.LIZLLL.destroyEngine();
                    c1e3z2.LIZIZ.set(0);
                }
                anchorAsrManager.e = null;
                Disposable disposable = anchorAsrManager.j;
                if (disposable != null) {
                    disposable.dispose();
                }
                anchorAsrManager.j = null;
                anchorAsrManager.h = null;
                anchorAsrManager.i = -1L;
                anchorAsrManager.g = 0;
                ((HashMap) anchorAsrManager.k).clear();
                ((LinkedList) anchorAsrManager.l).clear();
                anchorAsrManager.f6580m = 0;
                anchorAsrManager.n = false;
                anchorAsrManager.o = null;
            }

            @Override // X.InterfaceC2214021BeH
            public final void LIZJ(HandlerThreadC2214011BeG thread) {
                Intrinsics.checkNotNullParameter(thread, "thread");
                AnchorAsrManager anchorAsrManager = this.LIZ;
                if (anchorAsrManager.a.LJIILIIL() && anchorAsrManager.a.LJIILJJIL() > 0) {
                    anchorAsrManager.o = new C1601400rfL(anchorAsrManager.a.LJIILJJIL());
                }
                TransmitHandler transmitHandler = new TransmitHandler(thread.getLooper(), anchorAsrManager);
                QmiHandler.setName2(transmitHandler, "AnchorAsrManager_handleWorkerThreadStart_workerHandler");
                anchorAsrManager.y = transmitHandler;
                LiveCore liveCore2 = anchorAsrManager.c;
                if (liveCore2 != null) {
                    liveCore2.addAudioFrameAvailableListener(anchorAsrManager);
                }
                anchorAsrManager.j = C1905807Rt.LIZLLL(new ALambdaS916S0100000_32(anchorAsrManager, 502), false);
            }
        });
        HandlerThreadC2214011BeG handlerThreadC2214011BeG = this.x;
        if (handlerThreadC2214011BeG != null) {
            ThreadMethodProxy.start(handlerThreadC2214011BeG);
        }
    }

    public final void LJIIJ(String str) {
        C1636900sab c1636900sab = (C1636900sab) ((HashMap) this.k).get(str);
        if (c1636900sab != null && c1636900sab.LJ.length() <= c1636900sab.LIZ.length()) {
            C1447190nec.LJIIIIZZ++;
            C1E3Z c1e3z = this.e;
            if (c1e3z != null) {
                c1e3z.LJIIIIZZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("asr timeout1. info is ");
            sb.append(c1636900sab);
            C1950207dh.LIZ(StringBuilderCache.release(sb));
        }
    }

    public AnchorAsrManager(C2279361E3n config) {
        boolean z;
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.f = new C2271221DoL(config.LJI());
        this.i = -1L;
        this.k = new HashMap();
        this.l = new LinkedList();
        int iLJFF = config.LJFF();
        this.f6580m = iLJFF;
        if (iLJFF > 0) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        this.r = 2;
        this.z = new CopyOnWriteArrayList<>();
        this.A = config.LJII();
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 87));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 86));
    }

    public final void LJIIJJI(String str) {
        C1447190nec.LJIIIZ++;
        C1636900sab c1636900sab = (C1636900sab) ((HashMap) this.k).get(str);
        if (c1636900sab == null) {
            return;
        }
        if (c1636900sab.LIZJ == 1) {
            c1636900sab.LIZJ = 3;
        }
        C1E3Z c1e3z = this.e;
        if (c1e3z != null && c1e3z.LIZLLL()) {
            int iSendDirective = c1e3z.LIZLLL.sendDirective(1100, "");
            if (iSendDirective == 0) {
                c1e3z.LIZIZ.compareAndSet(3, 4);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("finish talking failed. ret=");
                sb.append(iSendDirective);
                c1e3z.LJFF(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("asr timeout2. info is ");
        sb2.append(c1636900sab);
        C1950207dh.LIZJ(StringBuilderCache.release(sb2));
    }

    public final void LJII(C2279381E3p c2279381E3p) {
        C1636900sab c1636900sab = (C1636900sab) ((HashMap) this.k).get(c2279381E3p.LIZ);
        if (c1636900sab != null) {
            String result = c2279381E3p.LIZIZ;
            Intrinsics.checkNotNullParameter(result, "result");
            int i = c1636900sab.LIZJ;
            if (i == 1 || i == 3) {
                if (c1636900sab.LJI == null && result.length() > 0) {
                    c1636900sab.LJI = Long.valueOf(System.currentTimeMillis() - c1636900sab.LJFF);
                }
                if (result.length() >= c1636900sab.LIZ.length()) {
                    c1636900sab.LJ = result;
                    if (this.p) {
                        LJI(new ALambdaS933S0100000_49(c2279381E3p, 120));
                        return;
                    }
                    String str = c2279381E3p.LIZIZ;
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) c1636900sab.LIZ, false, 2, (Object) null)) {
                        if (c1636900sab.LJIIIZ == 0) {
                            c1636900sab.LJIIIZ = System.currentTimeMillis() - c1636900sab.LJFF;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check keyword success. cost=");
                        sb.append(c1636900sab.LJIIIZ);
                        C1950207dh.LIZJ(StringBuilderCache.release(sb));
                        this.p = true;
                        LJI(new ALambdaS521S0200000_49(c2279381E3p, c1636900sab, 16));
                        LJI(new ALambdaS173S1100000_49(c2279381E3p, str, 4));
                        return;
                    }
                    if (str.length() < this.f6580m) {
                        return;
                    }
                    if (c1636900sab.LJIIIZ == 0) {
                        c1636900sab.LJIIIZ = System.currentTimeMillis() - c1636900sab.LJFF;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("check keyword failed. cost=");
                    sb2.append(c1636900sab.LJIIIZ);
                    sb2.append(" keyword=");
                    sb2.append(c1636900sab.LIZ);
                    sb2.append(" asrResult=");
                    sb2.append(str);
                    C1950207dh.LIZ(StringBuilderCache.release(sb2));
                    this.q = true;
                    C1E3Z c1e3z = this.e;
                    if (c1e3z == null) {
                        return;
                    }
                    c1e3z.LJIIIIZZ();
                    return;
                }
                return;
            }
            return;
        }
        C1950207dh.LIZ("handleAsrPartialResult info is null");
    }

    public final void LJIIIZ(String str) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        File fileLJIIJ;
        C1E3Z c1e3z = this.e;
        if (c1e3z != null) {
            c1e3z.LJIIL = false;
        }
        final C1636900sab c1636900sab = (C1636900sab) ((HashMap) this.k).remove(str);
        if (c1636900sab != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleAsrStop reqId=");
            sb.append(str);
            sb.append(". curState=");
            sb.append(c1636900sab.LIZIZ());
            C1950207dh.LIZJ(StringBuilderCache.release(sb));
            if (this.q) {
                C1447190nec.LJ++;
            }
            int i = c1636900sab.LIZJ;
            long jLongValue = 0;
            String path = null;
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleAsrStop unknown error. reqId=");
                        sb2.append(str);
                        C1950207dh.LIZ(StringBuilderCache.release(sb2));
                        return;
                    }
                    if (this.p) {
                        LJI(new ALambdaS933S0100000_49(c1636900sab, 122));
                    }
                } else {
                    C1E3Z c1e3z2 = this.e;
                    if (c1e3z2 != null && (fileLJIIJ = c1e3z2.LJIIJ()) != null) {
                        path = fileLJIIJ.getPath();
                    }
                    c1636900sab.LIZ(path);
                    if (this.p) {
                        LJI(new ALambdaS933S0100000_49(c1636900sab, com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE));
                    }
                }
            } else {
                c1636900sab.LIZJ = 2;
                c1636900sab.LJII = (System.currentTimeMillis() - c1636900sab.LJFF) + c1636900sab.LIZIZ;
                if (this.p) {
                    LJI(new ALambdaS98S1000000_49(str, 2));
                }
                String str2 = c1636900sab.LIZLLL;
                String result = c1636900sab.LJ;
                Intrinsics.checkNotNullParameter(result, "result");
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.AnchorAsrInterrupted, value, null);
                if (str2 == null) {
                    str2 = "";
                }
                c944720aaBLIZ.LJIIIIZZ(str2, "reqId");
                c944720aaBLIZ.LJIIIIZZ(result, "result");
                c944720aaBLIZ.LIZ().LIZ();
                MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0r4s
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1906007Rv.LIZIZ(c1636900sab.LIZ);
                    }
                });
                if (c1636900sab.LJII - c1636900sab.LIZIZ < 500) {
                    return;
                }
            }
            String str3 = c1636900sab.LIZLLL;
            String result2 = c1636900sab.LJ;
            String keyword = c1636900sab.LIZ;
            long j = c1636900sab.LIZIZ;
            long j2 = c1636900sab.LJII;
            Long l = c1636900sab.LJI;
            if (l != null) {
                jLongValue = l.longValue();
            }
            long j3 = c1636900sab.LJIIIZ;
            Intrinsics.checkNotNullParameter(result2, "result");
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            if (str3 != null) {
                HashMap map = new HashMap();
                map.put("room_id", C1906007Rv.LIZ());
                map.put("req_id", str3);
                map.put("keyword", keyword);
                map.put("traceback", String.valueOf(j));
                map.put("result", result2);
                map.put("duration", String.valueOf(j2));
                map.put("asr_first_result_delay", String.valueOf(jLongValue));
                map.put("check_keyword_duration", String.valueOf(j3));
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_asr_duration", map, new Object[0]);
                return;
            }
            return;
        }
        ((LinkedList) this.l).poll();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleAsrStop info is null. reqId=");
        sb3.append(str);
        C1950207dh.LIZ(StringBuilderCache.release(sb3));
    }

    public final void LJIIIIZZ(String str) {
        Queue<byte[]> linkedList;
        int size;
        Pair pair;
        C1E3Z c1e3z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAsrStart reqId=");
        sb.append(str);
        sb.append(" needCheckKwsResult=");
        sb.append(this.n);
        C1950207dh.LIZJ(StringBuilderCache.release(sb));
        final C1636900sab c1636900sab = (C1636900sab) ((LinkedList) this.l).poll();
        if (c1636900sab == null) {
            return;
        }
        ((HashMap) this.k).put(str, c1636900sab);
        c1636900sab.LIZLLL = str;
        C1E3Z c1e3z2 = this.e;
        if (c1e3z2 != null) {
            c1e3z2.LJIIL = true;
        }
        if (c1636900sab.LIZJ == 0) {
            c1636900sab.LIZJ = 1;
        }
        this.q = false;
        if (this.n) {
            this.p = false;
        } else {
            this.p = true;
            LJI(new ALambdaS173S1100000_49(str, c1636900sab, 5));
        }
        InterfaceC1579380r5p interfaceC1579380r5pLIZIZ = AnchorAsrUtils.LIZIZ();
        if (interfaceC1579380r5pLIZIZ != null) {
            long j = c1636900sab.LJFF;
            List<String> listLIZ = interfaceC1579380r5pLIZIZ.LIZ(j - 5000, j);
            if (listLIZ != null && (c1e3z = this.e) != null && c1e3z.LJ && (!listLIZ.isEmpty())) {
                final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                for (final String str2 : listLIZ) {
                    final double d = 50.0d;
                    arrayList.add(new Object(str2, d) { // from class: X.01yQ

                        @SerializedName("word")
                        public final String LIZ;

                        @SerializedName("scale")
                        public final double LIZIZ;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C549901yQ) {
                                return CheckNpe.checkEqual(((C549901yQ) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("HotWord:%s,%s", LIZ());
                        }

                        {
                            Intrinsics.checkNotNullParameter(str2, "word");
                            this.LIZ = str2;
                            this.LIZIZ = d;
                        }
                    });
                }
                int iSendDirective = c1e3z.LIZLLL.sendDirective(1610, GsonProtectorUtils.toJson(GsonHelper.get(), new Object(arrayList) { // from class: X.0ay5

                    @SerializedName("hotwords")
                    public final List<C549901yQ> LIZ;

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("HotWordList:%s", this.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(arrayList, "hotWords");
                        this.LIZ = arrayList;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C959540ay5)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C959540ay5) obj).LIZ}, new Object[]{this.LIZ});
                    }
                }));
                if (iSendDirective != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("set hot words failed. ret=");
                    sb2.append(iSendDirective);
                    c1e3z.LJFF(StringBuilderCache.release(sb2));
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2271221DoL c2271221DoL = this.f;
        long j2 = c1636900sab.LIZIZ;
        c2271221DoL.getClass();
        if (j2 <= 0) {
            linkedList = new LinkedList();
        } else {
            try {
                if (!c2271221DoL.LIZIZ.isEmpty()) {
                    Long l = (Long) CollectionsKt___CollectionsKt.last(c2271221DoL.LIZJ);
                    while (true) {
                        long jLongValue = l.longValue();
                        Object objFirst = CollectionsKt___CollectionsKt.first(c2271221DoL.LIZJ);
                        Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
                        if (jLongValue - ((Number) objFirst).longValue() <= j2) {
                            break;
                        }
                        ((LinkedList) c2271221DoL.LIZIZ).poll();
                        ((LinkedList) c2271221DoL.LIZJ).poll();
                    }
                }
                linkedList = c2271221DoL.LIZIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.aud15", "gaud", "java/lang/Exception", ProfileManager.VERSION);
                C1950207dh.LIZIZ("getMergedData error", e);
                linkedList = new LinkedList();
            }
        }
        int size2 = linkedList.size();
        if (size2 > 0) {
            if (this.a.LJIIIZ()) {
                C2271221DoL c2271221DoL2 = this.f;
                c2271221DoL2.getClass();
                if (linkedList.isEmpty()) {
                    pair = TuplesKt.to(new byte[0], 0);
                } else {
                    try {
                        Iterator it = linkedList.iterator();
                        int length = 0;
                        while (it.hasNext()) {
                            length += ((byte[]) it.next()).length;
                        }
                        byte[] bArr = c2271221DoL2.LIZLLL;
                        if (bArr == null || bArr.length < length) {
                            bArr = new byte[RangesKt___RangesKt.coerceAtLeast(c2271221DoL2.LIZ, length)];
                            c2271221DoL2.LIZLLL = bArr;
                        }
                        int length2 = 0;
                        for (byte[] bArr2 : linkedList) {
                            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                            length2 += bArr2.length;
                        }
                        pair = TuplesKt.to(bArr, Integer.valueOf(length));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.int.asr.aud15", "gaudv2", "java/lang/Exception", ProfileManager.VERSION);
                        SafetyGuard.ensureNotReachHere("AudioDataCollector getAudioDataV2 error", null, e2);
                        pair = TuplesKt.to(new byte[0], 0);
                    }
                }
                byte[] bArr3 = (byte[]) pair.getFirst();
                int iIntValue = ((Number) pair.getSecond()).intValue();
                C1E3Z c1e3z3 = this.e;
                if (c1e3z3 != null) {
                    c1e3z3.LIZIZ(bArr3, Integer.valueOf(iIntValue));
                }
                size = 1;
            } else {
                for (byte[] bArr4 : linkedList) {
                    C1E3Z c1e3z4 = this.e;
                    if (c1e3z4 != null) {
                        c1e3z4.LIZIZ(bArr4, null);
                    }
                }
                size = linkedList.size();
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            this.u += jCurrentTimeMillis2;
            this.f6581t++;
            this.s += size;
            C1950207dh.LIZJ("audioArrCnt=" + size2 + " feedTimes=" + size + ". cost=" + jCurrentTimeMillis2 + " asrStartCnt=" + this.f6581t + " avgDuration=" + (this.u / this.f6581t) + " avgFeedCnt=" + (this.s / this.f6581t));
        } else {
            C1950207dh.LIZ("no audio data");
        }
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0r4p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String triggerType = c1636900sab.LIZ;
                Intrinsics.checkNotNullParameter(triggerType, "triggerType");
                HashMap map = new HashMap();
                map.put("room_id", C1906007Rv.LIZ());
                map.put("trigger_type", triggerType);
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_voice_recognition_trigger", map, new Object[0]);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0416, code lost:
    
        if (r0.equals("谢谢") == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0421, code lost:
    
        if (r0.equals("感谢") == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x042c, code lost:
    
        if (r0.equals("多谢") == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x042f, code lost:
    
        r7 = com.bytedance.android.livesdk.interactivity.api.asr.UserActionType.Thanks;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0455, code lost:
    
        if (r4 != null) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03da A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.os.Message r34) {
        /*
            Method dump skipped, instructions count: 1984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.asr.AnchorAsrManager.LJFF(android.os.Message):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioFrameAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAudioFrameAvailable(java.nio.Buffer r8, int r9, int r10, int r11, long r12) {
        /*
            r7 = this;
            boolean r0 = r7.w
            if (r0 != 0) goto L5
            return
        L5:
            r7.v = r10
            boolean r0 = r8 instanceof java.nio.ByteBuffer
            r5 = 0
            if (r0 == 0) goto La4
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            if (r8 == 0) goto La4
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r4 = r7.y
            if (r4 == 0) goto L72
            boolean r0 = r7.LJ()
            if (r0 == 0) goto L1e
            r0 = 2
            r4.sendEmptyMessage(r0)
        L1e:
            X.1E3c r0 = r7.d
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L79
            boolean r0 = r0.LIZLLL()
            if (r0 != r2) goto L79
        L2a:
            int r0 = r7.A
            if (r0 <= 0) goto L84
            X.1E3m r1 = r7.D
            if (r1 == 0) goto L5e
            boolean r0 = r1.LIZ(r8)
            if (r0 == 0) goto L73
            int r0 = r1.LIZLLL
            if (r0 > 0) goto L72
            r7.D = r5
            r6 = 0
        L3f:
            kotlin.jvm.internal.ALambdaS1021S0100000_36 r5 = new kotlin.jvm.internal.ALambdaS1021S0100000_36
            r0 = 0
            r5.<init>(r4, r0)
            boolean r0 = r1.LIZIZ
            if (r0 != 0) goto L5c
            r1.LIZIZ = r2
            byte[] r4 = r1.LJ
            int r0 = r1.LIZJ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            long r0 = r1.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.invoke(r4, r2, r0)
        L5c:
            if (r6 == 0) goto L72
        L5e:
            r8.position(r3)
            int r2 = r8.remaining()
            X.1E3m r1 = new X.1E3m
            int r0 = r7.A
            int r2 = r2 * r0
            r1.<init>(r2, r12)
            r7.D = r1
            r1.LIZ(r8)
        L72:
            return
        L73:
            r7.D = r5
            r6 = 1
            if (r6 == 0) goto L5c
            goto L3f
        L79:
            X.1E3Z r0 = r7.e
            if (r0 == 0) goto La1
            boolean r0 = r0.LIZ()
            if (r0 != r2) goto La1
            goto L2a
        L84:
            r8.position(r3)
            int r2 = r8.remaining()
            byte[] r0 = new byte[r2]
            r8.get(r0, r3, r2)
            X.0xcj r1 = new X.0xcj
            r1.<init>(r0, r2, r12)
            r0 = 3
            android.os.Message r0 = r4.obtainMessage(r0, r1)
            r4.sendMessage(r0)
            r8.position(r3)
            return
        La1:
            r7.D = r5
            return
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.asr.AnchorAsrManager.onAudioFrameAvailable(java.nio.Buffer, int, int, int, long):void");
    }
}

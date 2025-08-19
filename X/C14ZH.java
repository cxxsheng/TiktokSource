package X;

import Y.ARunnableS172S0200000_41;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import android.util.LruCache;
import android.util.Pair;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringEncryptUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.ICommonParamProvider;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.v4.notify.MsgNotifierV4;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.bytedance.sync.v4.process.DataPatchServiceV4;
import com.bytedance.sync.v4.process.ProtocolProcessorV4;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.bytedance.sync.v4.protocal.Reason;
import com.google.gson.Gson;
import com.ss.android.ug.bus.IUgBusService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14ZH, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14ZH implements InterfaceC20331014a9, C14ZS {
    public final Context LIZ;
    public final Configuration LIZIZ;
    public final C14ZJ LIZJ;
    public final C20327814Zd LIZLLL;
    public final ProtocolProcessorV4 LJ;
    public final C20330014Zz LJFF;
    public final MsgNotifierV4 LJI;
    public final C14ZT LJII;
    public C20327514Za LJIIIIZZ;
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);
    public final C14T6 LJIIJ;

    @Override // X.InterfaceC20331014a9
    public final void LIZIZ() {
        if (this.LJIIIZ.get()) {
            LIZIZ(new Object[0]).post(new Runnable() { // from class: X.14Up
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C20327514Za c20327514Za = this.a.LJIIIIZZ;
                        int value = Reason.HttpPollBiz.getValue();
                        c20327514Za.getClass();
                        ((InterfaceC20315814Un) C0HKM.LIZ(InterfaceC20315814Un.class)).LJJJJLL(value, true);
                        c20327514Za.e = System.currentTimeMillis();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sy.SyncSDKImplV4$8", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC20331014a9
    public final Collection<C14ZI> LIZJ() {
        C14ZJ c14zj = this.LIZJ;
        c14zj.getClass();
        return new ArrayList(((ConcurrentHashMap) c14zj.b).values());
    }

    @Override // X.InterfaceC20331014a9
    public void onReceiveWsChannelEvent(final WsChannelMsg wsChannelMsg) {
        LIZIZ(new Object[0]).post(new Runnable() { // from class: X.14Zy
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
            
                if (r2 != null) goto L26;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 303
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20329914Zy.run():void");
            }
        });
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.14ZW] */
    @Override // X.InterfaceC20331014a9
    public final ISyncClient LJ(SyncBiz syncBiz) {
        ISyncClient iSyncClient;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SyncSDKImplV4] register business ");
        sb.append(syncBiz.LIZ);
        C20332614aP.LIZJ(StringBuilderCache.release(sb));
        if (this.LIZIZ.LJIIL && !C0H7W.LJII(this.LIZ)) {
            List<Integer> list = this.LIZIZ.LJIILJJIL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(syncBiz.LIZ);
            if (!((ArrayList) list).contains(Integer.valueOf(Integer.parseInt(StringBuilderCache.release(sb2))))) {
                return null;
            }
        }
        C14ZJ c14zj = this.LIZJ;
        synchronized (c14zj) {
            C14ZI c14zi = (C14ZI) ((ConcurrentHashMap) c14zj.b).get(Long.valueOf(syncBiz.LIZ));
            if (c14zi != null) {
                c14zi.LIZ(syncBiz.LIZJ);
                iSyncClient = ((C14ZI) ((ConcurrentHashMap) c14zj.b).get(Long.valueOf(syncBiz.LIZ))).LIZIZ;
            } else {
                C14ZV c14zv = c14zj.a;
                final Long lValueOf = Long.valueOf(syncBiz.LIZ);
                C14ZP c14zp = (C14ZP) c14zv;
                c14zp.getClass();
                final C14ZJ c14zj2 = c14zp.LIZ.LIZJ;
                ?? r4 = new ISyncClient(lValueOf, c14zj2) { // from class: X.14ZW
                    public final Long LIZ;
                    public final C14ZJ LIZIZ;
                    public boolean LIZJ = true;

                    @Override // com.bytedance.sync.interfaze.ISyncClient
                    public final void remove() {
                        C14ZJ c14zj3 = this.LIZIZ;
                        long jLongValue = this.LIZ.longValue();
                        ((ConcurrentHashMap) c14zj3.b).remove(Long.valueOf(jLongValue));
                        this.LIZJ = false;
                    }

                    {
                        this.LIZ = lValueOf;
                        this.LIZIZ = c14zj2;
                    }

                    @Override // com.bytedance.sync.interfaze.ISyncClient
                    public final C14ZY LIZ(Context context, byte[] bArr) {
                        if (!this.LIZJ) {
                            return new C14ZY(false);
                        }
                        InterfaceC20329814Zx interfaceC20329814ZxLIZIZ = C20328114Zg.LIZJ(context).LIZIZ();
                        if (bArr.length > interfaceC20329814ZxLIZIZ.LJII()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[SyncClientV4] data size is too large or null, size = ");
                            sb3.append(bArr.length);
                            sb3.append(", limit = ");
                            sb3.append(interfaceC20329814ZxLIZIZ.LJII());
                            C20332614aP.LIZIZ(StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("data size is too large. limit = ");
                            sb4.append(interfaceC20329814ZxLIZIZ.LJII());
                            sb4.append(", target size = ");
                            sb4.append(bArr.length);
                            StringBuilderCache.release(sb4);
                            return new C14ZY(false);
                        }
                        ((C14ZX) C0HKM.LIZ(C14ZZ.class)).LJJZZI(this.LIZ.longValue(), bArr);
                        return new C14ZY(true);
                    }
                };
                C14ZI c14zi2 = new C14ZI(syncBiz, r4, c14zj.c);
                c14zi2.LIZ(syncBiz.LIZJ);
                c14zi2.LIZIZ(syncBiz.LIZLLL);
                ((ConcurrentHashMap) c14zj.b).put(Long.valueOf(syncBiz.LIZ), c14zi2);
                iSyncClient = r4;
            }
        }
        return iSyncClient;
    }

    @Override // X.InterfaceC20331014a9
    public final synchronized void start(String str) {
        C14ZM c14zm = (C14ZM) C0HKM.LIZ(C14ZM.class);
        c14zm.LJJIL(str);
        if (this.LJIIIZ.compareAndSet(false, true)) {
            c14zm.LJJJLL();
            final C20311714Sy c20311714Sy = new C20311714Sy();
            c20311714Sy.a = SystemClock.elapsedRealtime();
            C14T1 c14t1 = (C14T1) C0HKM.LIZ(C14T1.class);
            if (c14t1.isConnect()) {
                c20311714Sy.LIZ(0L);
            } else {
                c14t1.LJLIL(new C20311814Sz(c20311714Sy, c14t1));
                c20311714Sy.LIZIZ(new Runnable() { // from class: X.14St
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ProcessLifecycleOwner.get().getLifecycle().addObserver(c20311714Sy);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sy.v4.mon.WsMonitor$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C20332614aP.LIZIZ("there is something wrong when add life cycle Observer,maybe someone add addObserver in work thread");
                        }
                    }
                });
            }
        }
        C20327514Za c20327514Za = this.LJIIIIZZ;
        if (c20327514Za != null) {
            if (c20327514Za.d != null) {
                ((C14ZM) C0HKM.LIZ(C14ZM.class)).LJJIJIIJIL(c20327514Za.d);
            }
            QmiHandler.removeCallbacksAndMessages2(c20327514Za.b, null);
        }
        C20327514Za c20327514Za2 = new C20327514Za(this.LIZ);
        this.LJIIIIZZ = c20327514Za2;
        c20327514Za2.LIZJ();
        ((C14ZZ) C0HKM.LIZ(C14ZZ.class)).LJLIIIL();
        LIZIZ(new Object[0]).postDelayed(new Runnable() { // from class: X.14aR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Context context = this.a.LIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    long length = context.getDatabasePath("bd_sync_sdk_v4.db").length();
                    long length2 = ((InterfaceC20333514aY) C0HKM.LIZ(InterfaceC20333514aY.class)).LJJJJJ().length();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("db_size", length / 1024.0d);
                    jSONObject.put("file_size", length2 / 1024.0d);
                    jSONObject.put("size", (length + length2) / 1024.0d);
                    C20331914aI.LIZ("sync_sdk_storage_size", null, jSONObject, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sy.SyncMonitor", "monitorStorageSize", "java/lang/Exception", ProfileManager.VERSION);
                    C20331914aI.LIZLLL(e, null);
                }
            }
        }, TimeUnit.MINUTES.toMillis(2L));
    }

    @Override // X.InterfaceC20331014a9
    public final void LIZ(C20329314Zs topic, C11IC<Void> c11ic) {
        C14ZT c14zt = this.LJII;
        C20330714a6 c20330714a6 = new C20330714a6(topic, "unsubscribe", c11ic);
        c14zt.getClass();
        Intrinsics.checkNotNullParameter(topic, "topic");
        C20332614aP.LIZ(Intrinsics.stringPlus("do unsubscribeTopic. topic = ", topic));
        C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
        String strLIZIZ = topic.LIZIZ();
        if (strLIZIZ == null || strLIZIZ.length() == 0) {
            topic.LIZLLL(deviceInfo.LIZ);
        }
        String strLIZJ = topic.LIZJ();
        if (strLIZJ == null || strLIZJ.length() == 0) {
            topic.LJ(deviceInfo.LIZIZ);
        }
        TTExecutors.getIOThreadPool().submit(new ARunnableS172S0200000_41(topic, c20330714a6, 0));
    }

    @Override // X.InterfaceC20331014a9
    public final void LIZLLL(C20329314Zs topic, C11IC<Void> c11ic) {
        C14ZT c14zt = this.LJII;
        C20330714a6 c20330714a6 = new C20330714a6(topic, "subscribe", c11ic);
        c14zt.getClass();
        Intrinsics.checkNotNullParameter(topic, "topic");
        C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
        String strLIZIZ = topic.LIZIZ();
        if (strLIZIZ == null || strLIZIZ.length() == 0) {
            topic.LIZLLL(deviceInfo.LIZ);
        }
        String strLIZJ = topic.LIZJ();
        if (strLIZJ == null || strLIZJ.length() == 0) {
            topic.LJ(deviceInfo.LIZIZ);
        }
        C20332614aP.LIZ(Intrinsics.stringPlus("do subscribeTopic. topic = ", topic));
        TTExecutors.getIOThreadPool().submit(new ARunnableS172S0200000_41(topic, c20330714a6, 1));
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.14Z8] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.14ZT] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.14T6, X.14T7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.14Zz, com.ss.android.ug.bus.IUgBusService] */
    public C14ZH(final Context context, final Configuration configuration) {
        ?? r2 = new C14T7<Handler>() { // from class: X.14T6
            @Override // X.C14T7
            public final Handler LIZ(Object[] objArr) {
                TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get());
                QmiHandler.setName2(transmitHandler, "SyncSDKImplV4$1_create");
                return transmitHandler;
            }
        };
        this.LJIIJ = r2;
        this.LIZ = context;
        this.LIZIZ = configuration;
        C14ZJ c14zj = new C14ZJ(this, new C14ZP(this));
        this.LIZJ = c14zj;
        MsgNotifierV4 msgNotifierV4 = new MsgNotifierV4(configuration, c14zj);
        this.LJI = msgNotifierV4;
        final int i = configuration.LJ;
        final int i2 = configuration.LJFF;
        ?? r9 = new C14ZB(i, i2) { // from class: X.14Zz
            public final int a;
            public final int b;

            @Override // X.C14ZB
            public final byte[] LJJIJL(BsyncProtocol bsyncProtocol) {
                if (bsyncProtocol == null) {
                    return null;
                }
                return BsyncProtocol.ADAPTER.encode(bsyncProtocol);
            }

            @Override // X.C14ZB
            public final BsyncProtocol LJJ(byte[] bArr) {
                if (bArr == null) {
                    return null;
                }
                try {
                    return BsyncProtocol.ADAPTER.decode(bArr);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sy.v4.protocal.MsgConverterV2", "convertToProtocol", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }

            {
                this.a = i;
                this.b = i2;
            }

            @Override // X.C14ZB
            public final WsChannelMsg LJIIJ(Context context2, BsyncProtocol bsyncProtocol) throws JSONException {
                String str;
                byte[] bArrCompressWithgzip;
                int iIntValue;
                byte[] bArrEncode = BsyncProtocol.ADAPTER.encode(bsyncProtocol);
                Intrinsics.checkNotNull(context2);
                if (C20328114Zg.LIZJ(context2).LIZIZ().enableCompress() && (bArrCompressWithgzip = NetworkClient.compressWithgzip(bArrEncode)) != null && bArrCompressWithgzip.length != 0) {
                    int length = bArrEncode.length;
                    int length2 = bArrCompressWithgzip.length;
                    Integer numLIZ = C20330414a3.LIZ(bsyncProtocol);
                    if (numLIZ == null) {
                        iIntValue = -1;
                    } else {
                        iIntValue = numLIZ.intValue();
                    }
                    C20331914aI.LIZJ(length, length2, iIntValue);
                    str = "gzip";
                    bArrEncode = bArrCompressWithgzip;
                } else {
                    str = "pb";
                }
                WsChannelMsg.Builder builderCreate = WsChannelMsg.Builder.create(this.a);
                builderCreate.setPayload(bArrEncode);
                builderCreate.setMethod(2);
                builderCreate.setService(this.b);
                builderCreate.setPayloadEncoding(str);
                builderCreate.setPayloadType(str);
                return builderCreate.build();
            }
        };
        this.LJFF = r9;
        ProtocolProcessorV4 protocolProcessorV4 = new ProtocolProcessorV4(context);
        this.LJ = protocolProcessorV4;
        this.LIZLLL = new C20327814Zd(context);
        final C20329014Zp c20329014Zp = new C20329014Zp(context);
        C20328314Zi c20328314Zi = new C20328314Zi(context, configuration.LIZLLL);
        C0HKM.LIZIZ(C14TW.class, new C14TW(configuration) { // from class: X.14ZQ
            public final Configuration a;

            @Override // X.C14TW
            public final Configuration config() {
                return this.a;
            }

            {
                this.a = configuration;
            }
        });
        C0HKM.LIZIZ(C14ZM.class, c20328314Zi);
        C0HKM.LIZIZ(C14T0.class, new C14T0() { // from class: X.14TC
            public final C14TD a = new C14T7<Looper>() { // from class: X.14TD
                @Override // X.C14T7
                public final Looper LIZ(Object[] objArr) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("sync-sdk-v4");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    return pthreadHandlerThreadV2.getLooper();
                }
            };

            @Override // X.C14T0
            public final Looper get() {
                return LIZIZ(new Object[0]);
            }
        });
        C0HKM.LIZIZ(C14ZB.class, r9);
        C0HKM.LIZIZ(InterfaceC20333014aT.class, new DBServiceImplV4(context));
        C0HKM.LIZIZ(C14T1.class, new C14ZE());
        final ?? r0 = new InterfaceC20312514Tg() { // from class: X.14Z8
            @Override // X.InterfaceC20312514Tg
            public final void LIZ(int i3, BsyncProtocol bsyncProtocol) {
                this.LIZ.LJ.LIZ(1, bsyncProtocol);
            }
        };
        C0HKM.LIZIZ(InterfaceC20327914Ze.class, new InterfaceC20327914Ze(context, r0) { // from class: X.14TX
            public C20311914Ta a;
            public final Context b;
            public final Configuration c = ((C14TW) C0HKM.LIZ(C14TW.class)).config();
            public final InterfaceC20312514Tg d;

            @Override // X.InterfaceC20327914Ze
            public final void LIZ() {
                C20311914Ta c20311914Ta = this.a;
                if (c20311914Ta != null) {
                    c20311914Ta.h.set(true);
                    if (c20311914Ta.h.get()) {
                        if (c20311914Ta.f != null) {
                            c20311914Ta.f.LJFF();
                        } else {
                            if (!QmiHandler.hasCallbacks2(c20311914Ta.b.LIZIZ(new Object[0]), c20311914Ta.j)) {
                                return;
                            }
                            C20332614aP.LIZJ("[CompensatorV4] reset start delay task and run right now");
                            QmiHandler.removeCallbacks2(c20311914Ta.b.LIZIZ(new Object[0]), c20311914Ta.j);
                            c20311914Ta.b.LIZIZ(new Object[0]).post(c20311914Ta.j);
                        }
                    }
                }
            }

            @Override // X.InterfaceC20327914Ze
            public final void LJJLIIIJLLLLLLLZ() {
                final C20311914Ta c20311914Ta = new C20311914Ta(this.b, this.c, this.d);
                Runnable runnable = new Runnable() { // from class: X.14Su
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ProcessLifecycleOwner.get().getLifecycle().addObserver(c20311914Ta);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sy.v4.compensate.CompensatorImplV4$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C20332614aP.LIZIZ("there is something wrong when add life cycle Observer,maybe someone add addObserver in work thread");
                        }
                    }
                };
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                    runnable.run();
                } else {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CompensatorImplV4_registerLifeCycleListener");
                    transmitHandler.post(runnable);
                }
                InterfaceC20329814Zx interfaceC20329814ZxLIZIZ = C20328114Zg.LIZJ(c20311914Ta.a).LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[CompensatorV4] start compensator. compensator will run after ");
                long jLIZLLL = 1000;
                sb.append((interfaceC20329814ZxLIZIZ.LIZLLL() * 1000) + 1000);
                sb.append("ms");
                C20332614aP.LIZJ(StringBuilderCache.release(sb));
                Handler handlerLIZIZ = c20311914Ta.b.LIZIZ(new Object[0]);
                C14TY c14ty = c20311914Ta.j;
                if (interfaceC20329814ZxLIZIZ.LIZJ()) {
                    jLIZLLL = 1000 + (interfaceC20329814ZxLIZIZ.LIZLLL() * 1000);
                }
                handlerLIZIZ.postDelayed(c14ty, jLIZLLL);
                this.a = c20311914Ta;
            }

            @Override // X.InterfaceC20327914Ze
            public final void reset() {
                final C20311914Ta c20311914Ta = this.a;
                if (c20311914Ta != null) {
                    QmiHandler.removeCallbacksAndMessages2(c20311914Ta.b.LIZIZ(new Object[0]), null);
                    C20328114Zg c20328114ZgLIZJ = C20328114Zg.LIZJ(c20311914Ta.a);
                    synchronized (c20328114ZgLIZJ.d) {
                        ((ArrayList) c20328114ZgLIZJ.d).remove(c20311914Ta);
                    }
                    Runnable runnable = new Runnable() { // from class: X.14Sv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                ProcessLifecycleOwner.get().getLifecycle().removeObserver(c20311914Ta);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.sy.v4.compensate.CompensatorImplV4$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                C20332614aP.LIZIZ("there is something wrong when add life cycle Observer,maybe someone add addObserver in work thread");
                            }
                        }
                    };
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                        runnable.run();
                    } else {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "CompensatorImplV4_unregisterLifeCycleListener");
                        transmitHandler.post(runnable);
                    }
                    if (c20311914Ta.f != null) {
                        c20311914Ta.f.destroy();
                        c20311914Ta.f = null;
                    }
                    this.a = null;
                }
            }

            @Override // X.InterfaceC20327914Ze
            public final void LIZJ(BsyncProtocol bsyncProtocol) {
                C20311914Ta c20311914Ta = this.a;
                if (c20311914Ta != null && c20311914Ta.i.get() && c20311914Ta.f != null) {
                    c20311914Ta.f.LIZJ(bsyncProtocol);
                }
            }

            {
                this.b = context;
                this.d = r0;
            }
        });
        C0HKM.LIZIZ(InterfaceC1095230eUw.class, new InterfaceC1095230eUw() { // from class: X.0eUu
            public final List<InterfaceC1095220eUv> a = new ArrayList();

            @Override // X.InterfaceC1095230eUw
            public final void LJIIL(InterfaceC1095220eUv interfaceC1095220eUv) {
                if (interfaceC1095220eUv != null) {
                    ((ArrayList) this.a).add(interfaceC1095220eUv);
                }
            }

            @Override // X.InterfaceC1095230eUw
            public void onReceiveWsEvent(WsChannelMsg wsChannelMsg) {
                Iterator it = ((ArrayList) this.a).iterator();
                while (it.hasNext()) {
                    InterfaceC1095220eUv interfaceC1095220eUv = (InterfaceC1095220eUv) it.next();
                    if (interfaceC1095220eUv != null) {
                        interfaceC1095220eUv.LJJJIL();
                    }
                }
            }
        });
        C0HKM.LIZIZ(C14ZD.class, new C14Z5(context, protocolProcessorV4));
        Intrinsics.checkNotNullParameter(context, "context");
        IUgBusService iUgBusServiceLIZ = C0HKM.LIZ(C14ZD.class);
        Intrinsics.checkNotNullExpressionValue(iUgBusServiceLIZ, "getService(IMsgSender::class.java)");
        C0HKM.LIZIZ(InterfaceC20315814Un.class, new C20336114ay(context, (C14ZD) iUgBusServiceLIZ));
        C0HKM.LIZIZ(ICommonParamProvider.class, configuration.LIZIZ);
        C0HKM.LIZIZ(InterfaceC20333514aY.class, new InterfaceC20333514aY(context) { // from class: X.14bw
            public final Context a;
            public final C20342014bv b = new LruCache<String, byte[]>() { // from class: X.14bv
                @Override // android.util.LruCache
                public final int sizeOf(String str, byte[] bArr) {
                    return bArr.length;
                }
            };
            public final Map<String, Long> c = new HashMap();

            @Override // X.InterfaceC20333514aY
            public final File LJJJJJ() {
                return this.a.getFileStreamPath("bd_sync_sdk");
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.14bv] */
            {
                this.a = context;
            }

            @Override // X.InterfaceC20333514aY
            public final void deleteFile(String str) {
                C20332614aP.LIZLLL("FileCache  delete ".concat(str));
                try {
                    remove(new File(str).getName());
                    IOUtils.deleteFile(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sy.DataFileCacheService", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            public static byte[] LJJIIZI(File file) {
                BufferedSource bufferedSourceBuffer;
                if (!file.exists()) {
                    return null;
                }
                try {
                    bufferedSourceBuffer = Okio.buffer(new GzipSource(Okio.source(file)));
                    try {
                        byte[] byteArray = bufferedSourceBuffer.readByteArray();
                        try {
                            bufferedSourceBuffer.close();
                            return byteArray;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.sy.DataFileCacheService", "reafi", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return byteArray;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.sy.DataFileCacheService", "reafi", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            C20332614aP.LIZIZ("read file throw exception : " + th);
                            if (bufferedSourceBuffer != null) {
                                try {
                                    bufferedSourceBuffer.close();
                                    return null;
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.sy.DataFileCacheService", "reafi", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    return null;
                                }
                            }
                            return null;
                        } catch (Throwable th2) {
                            if (bufferedSourceBuffer != null) {
                                try {
                                    bufferedSourceBuffer.close();
                                    throw th2;
                                } catch (IOException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.sy.DataFileCacheService", "reafi", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                    throw th2;
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedSourceBuffer = null;
                }
            }

            @Override // X.InterfaceC20333514aY
            public final byte[] LJJJJI(String str) {
                C20332614aP.LIZLLL("FileCache  readCache ".concat(str));
                File file = new File(str);
                String name = file.getName();
                byte[] bArrLJJIIZI = get(name);
                if (bArrLJJIIZI == null) {
                    C20332614aP.LIZLLL("FileCache  real readCache ".concat(str));
                    bArrLJJIIZI = LJJIIZI(file);
                }
                try {
                    if (name.endsWith("_" + StringEncryptUtils.encrypt(new String(bArrLJJIIZI, "UTF-8"), "MD5"))) {
                        return bArrLJJIIZI;
                    }
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.DataFileCacheService", "readDataV2", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    C20332614aP.LIZIZ("read data throw exception: " + th);
                    return null;
                }
            }

            @Override // X.InterfaceC20333514aY
            public final void LJJZZIII(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FileCache  deleteAllFiles ");
                sb.append(j);
                C20332614aP.LIZLLL(StringBuilderCache.release(sb));
                Iterator it = ((HashMap) this.c).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (entry.getValue() != null && ((Long) entry.getValue()).longValue() == j) {
                        it.remove();
                    }
                }
                try {
                    IOUtils.deletePath(new File(this.a.getFileStreamPath("bd_sync_sdk"), String.valueOf(j)).getAbsolutePath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sy.DataFileCacheService", "deleteAllFiles", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.InterfaceC20333514aY
            public final String readData(String str) {
                C20332614aP.LIZLLL("FileCache  readCache ".concat(str));
                File file = new File(str);
                String name = file.getName();
                byte[] bArrLJJIIZI = get(name);
                if (bArrLJJIIZI == null) {
                    C20332614aP.LIZLLL("FileCache  real readCache ".concat(str));
                    bArrLJJIIZI = LJJIIZI(file);
                }
                try {
                    String str2 = new String(bArrLJJIIZI, "UTF-8");
                    if (name.endsWith("_" + StringEncryptUtils.encrypt(str2, "MD5"))) {
                        return str2;
                    }
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.DataFileCacheService", "read", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    C20332614aP.LIZIZ("read data throw exception: " + th);
                    return null;
                }
            }

            @Override // X.InterfaceC20333514aY
            public final String LJIILIIL(long j, long j2, byte[] bArr) {
                try {
                    return LJJIIZ(j, j2, "synclog", StringEncryptUtils.encrypt(new String(bArr, "UTF-8"), "MD5"), bArr);
                } catch (UnsupportedEncodingException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sy.DataFileCacheService", "pud", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    return null;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0116 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0117 A[RETURN] */
            @Override // X.InterfaceC20333514aY
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJJIIZ(long r12, long r14, java.lang.String r16, java.lang.String r17, byte[] r18) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 295
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20342114bw.LJJIIZ(long, long, java.lang.String, java.lang.String, byte[]):java.lang.String");
            }
        });
        C0HKM.LIZIZ(C14U4.class, new DataPatchServiceV4(context, msgNotifierV4));
        C0HKM.LIZIZ(C14ZZ.class, new C20331214aB(context, configuration, c20328314Zi, c14zj));
        C0HKM.LIZIZ(InterfaceC20329514Zu.class, new InterfaceC20329514Zu() { // from class: X.14ZK
            @Override // X.InterfaceC20329514Zu
            public final void LJJJ(Set<String> pendingRetryPollSyncId) {
                Intrinsics.checkNotNullParameter(pendingRetryPollSyncId, "pendingRetryPollSyncId");
                IUgBusService iUgBusServiceLIZ2 = C0HKM.LIZ(InterfaceC20315814Un.class);
                Intrinsics.checkNotNullExpressionValue(iUgBusServiceLIZ2, "getService(ISyncMsgSenderV4::class.java)");
                ((InterfaceC20315814Un) iUgBusServiceLIZ2).LJJJJLL(0, false);
            }

            @Override // X.InterfaceC20329514Zu
            public final boolean LJJLIIIJL(String syncId) {
                Intrinsics.checkNotNullParameter(syncId, "syncId");
                ((InterfaceC20333514aY) C0HKM.LIZ(InterfaceC20333514aY.class)).LJJZZIII(Long.parseLong(syncId));
                return ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJIJJLI(syncId);
            }
        });
        C0HKM.LIZIZ(InterfaceC20329414Zt.class, new InterfaceC20329414Zt(context, c20329014Zp) { // from class: X.14Zv
            public final Context a;
            public final InterfaceC20329114Zq b;
            public final Lazy c;

            public static Uri LJJIIZI() {
                C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
                Configuration configurationConfig = ((C14TW) C0HKM.LIZ(C14TW.class)).config();
                Uri uriBuild = Uri.parse(configurationConfig.LJI).buildUpon().appendPath("v2/bytesync/api/pipeline").appendQueryParameter("device_id", deviceInfo.LIZ).appendQueryParameter("aid", configurationConfig.LIZ).appendQueryParameter("platform", "0").build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "parse(config.host).build…(\"platform\", \"0\").build()");
                return uriBuild;
            }

            @Override // X.InterfaceC20329414Zt
            public final BsyncProtocol LJLJJL(BsyncProtocol bsyncProtocol) {
                try {
                    Uri uriLJJIIZI = LJJIIZI();
                    return ((C14ZB) C0HKM.LIZ(C14ZB.class)).LJJ(Base64.decode(LJJJIL(uriLJJIIZI.toString(), bsyncProtocol, C20328114Zg.LIZJ(this.a).LIZIZ().enableCompress()), 0));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.ne.SyncNetServiceImpl", "sendPipeline", "java/lang/Throwable", ProfileManager.VERSION);
                    C20332614aP.LIZIZ(Log.getStackTraceString(th));
                    return null;
                }
            }

            @Override // X.InterfaceC20329414Zt
            public final C20330814a7 LJJII(C20329314Zs topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
                Configuration configurationConfig = ((C14TW) C0HKM.LIZ(C14TW.class)).config();
                Uri uriBuild = Uri.parse(configurationConfig.LJI).buildUpon().appendPath("v2/bytesync/api/subscribe").appendQueryParameter("device_id", deviceInfo.LIZ).appendQueryParameter("aid", configurationConfig.LIZ).appendQueryParameter("platform", "0").build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "parse(config.host).build…(\"platform\", \"0\").build()");
                String json = GsonProtectorUtils.toJson((Gson) this.c.getValue(), topic);
                String string = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(json, "json");
                byte[] bytes = json.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                return (C20330814a7) GsonProtectorUtils.fromJson((Gson) this.c.getValue(), LJLJJLL(string, bytes), C20330814a7.class);
            }

            @Override // X.InterfaceC20329414Zt
            public final C20330814a7 LJJLIIIJJIZ(C20329314Zs topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                C20328414Zj deviceInfo = ((C14ZM) C0HKM.LIZ(C14ZM.class)).getDeviceInfo();
                Configuration configurationConfig = ((C14TW) C0HKM.LIZ(C14TW.class)).config();
                Uri uriBuild = Uri.parse(configurationConfig.LJI).buildUpon().appendPath("v2/bytesync/api/unsubscribe").appendQueryParameter("device_id", deviceInfo.LIZ).appendQueryParameter("aid", configurationConfig.LIZ).appendQueryParameter("platform", "0").build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "parse(config.host).build…(\"platform\", \"0\").build()");
                String json = GsonProtectorUtils.toJson((Gson) this.c.getValue(), topic);
                String string = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(json, "json");
                byte[] bytes = json.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                return (C20330814a7) GsonProtectorUtils.fromJson((Gson) this.c.getValue(), LJLJJLL(string, bytes), C20330814a7.class);
            }

            {
                Intrinsics.checkNotNullParameter(context, "mContext");
                Intrinsics.checkNotNullParameter(c20329014Zp, "mHttpMsgProcessor");
                this.a = context;
                this.b = c20329014Zp;
                this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(30));
            }

            public static String LJLJJLL(String str, byte[] bArr) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!StringUtils.isEmpty("application/json; charset=utf-8")) {
                    linkedHashMap.put("Content-Type", "application/json; charset=utf-8");
                }
                NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                reqContext.addCommonParams = false;
                try {
                    Pair requestTagHeader = ((C14TW) C0HKM.LIZ(C14TW.class)).config().LJIILL.getRequestTagHeader(false);
                    if (requestTagHeader != null) {
                        Object first = requestTagHeader.first;
                        Intrinsics.checkNotNullExpressionValue(first, "first");
                        Object second = requestTagHeader.second;
                        Intrinsics.checkNotNullExpressionValue(second, "second");
                        linkedHashMap.put(first, second);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.ne.SyncNetServiceImpl", "po", "java/lang/Throwable", ProfileManager.VERSION);
                    C20332614aP.LIZIZ(Intrinsics.stringPlus("iRequestTagHeaderProvider err: ", th));
                }
                return NetworkClient.getDefault().post(str, bArr, linkedHashMap, reqContext);
            }

            public final String LJJJIL(String str, BsyncProtocol bsyncProtocol, boolean z) throws Throwable {
                boolean z2;
                int iIntValue;
                byte[] bArrLJJIJL = ((C14ZB) C0HKM.LIZ(C14ZB.class)).LJJIJL(bsyncProtocol);
                if (bArrLJJIJL == null) {
                    return null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (z) {
                    try {
                        byte[] bArrCompressWithgzip = NetworkClient.compressWithgzip(bArrLJJIJL);
                        if (bArrCompressWithgzip != null) {
                            if (bArrCompressWithgzip.length == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                int length = bArrLJJIJL.length;
                                int length2 = bArrCompressWithgzip.length;
                                Integer numLIZ = C20330414a3.LIZ(bsyncProtocol);
                                if (numLIZ == null) {
                                    iIntValue = -1;
                                } else {
                                    iIntValue = numLIZ.intValue();
                                }
                                C20331914aI.LIZJ(length, length2, iIntValue);
                                linkedHashMap.put("Accept-Encoding", "gzip");
                                linkedHashMap.put("Content-Encoding", "gzip");
                                bArrLJJIJL = bArrCompressWithgzip;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sy.ne.SyncNetServiceImpl", "po", "java/lang/Exception", ProfileManager.VERSION);
                        throw new CommonHttpException(0, e.getMessage());
                    }
                }
                if (!StringUtils.isEmpty("application/octet-stream")) {
                    linkedHashMap.put("Content-Type", "application/octet-stream");
                }
                NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                reqContext.addCommonParams = false;
                try {
                    Pair requestTagHeader = ((C14TW) C0HKM.LIZ(C14TW.class)).config().LJIILL.getRequestTagHeader(true);
                    if (requestTagHeader != null) {
                        Object first = requestTagHeader.first;
                        Intrinsics.checkNotNullExpressionValue(first, "first");
                        Object second = requestTagHeader.second;
                        Intrinsics.checkNotNullExpressionValue(second, "second");
                        linkedHashMap.put(first, second);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.ne.SyncNetServiceImpl", "po", "java/lang/Throwable", ProfileManager.VERSION);
                    C20332614aP.LIZIZ(Intrinsics.stringPlus("iRequestTagHeaderProvider err: ", th));
                }
                try {
                    if (((C14TW) C0HKM.LIZ(C14TW.class)).config().LJIIL && !C0H7W.LJII(this.a)) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("http_count", 1);
                            C20331914aI.LIZ("sync_sdk_non_main_process_http_frequency", null, jSONObject, null);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.sy.ne.SyncNetServiceImpl", "monitorNonMainProcessHttpFrequency", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        C444380HNx c444380HNxLIZIZ = C444350HNu.LIZIZ(str, bArrLJJIJL, linkedHashMap);
                        return ((C20329014Zp) this.b).LJ(c444380HNxLIZIZ.LIZ, c444380HNxLIZIZ.LIZIZ);
                    }
                    return ((C20329014Zp) this.b).LIZLLL(C0HNV.LIZIZ(str, bArrLJJIJL, linkedHashMap, reqContext));
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.sy.ne.SyncNetServiceImpl", "po", "java/lang/Throwable", ProfileManager.VERSION);
                    C20332614aP.LIZIZ(Intrinsics.stringPlus("sync net service impl post err: ", th3));
                    return NetworkClient.getDefault().post(str, bArrLJJIJL, linkedHashMap, reqContext);
                }
            }
        });
        C0HKM.LIZIZ(InterfaceC20327714Zc.class, new InterfaceC20327714Zc() { // from class: X.14aQ
            public volatile AtomicInteger a = new AtomicInteger(1);
            public volatile AtomicLong b;

            @Override // X.InterfaceC20327714Zc
            public final int LJJIJIIJI() {
                return this.a.get();
            }

            {
                new AtomicBoolean(true);
                this.b = new AtomicLong(0L);
            }

            @Override // X.InterfaceC20327714Zc
            public final void LIZ() throws JSONException {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.b.get();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sync_cost", jCurrentTimeMillis);
                    C20331914aI.LIZ("sync_sdk_sync_cost", null, jSONObject, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sy.SyncMonitor", "monitorSyncCost", "java/lang/Exception", ProfileManager.VERSION);
                    C20331914aI.LIZLLL(e, null);
                }
            }

            @Override // X.InterfaceC20327714Zc
            public final void LJJI(int i3, long j) {
                this.a.set(i3);
                this.b.set(j);
            }
        });
        C0HKM.LIZIZ(C14ZC.class, new C14ZC() { // from class: X.14ZL
            public final Configuration a = ((C14TW) C0HKM.LIZ(C14TW.class)).config();

            @Override // X.C14ZC
            public void onNonMainEvent(String str, JSONObject jSONObject) {
            }

            @Override // X.C14ZC
            public final boolean LJJLIIIJILLIZJL(Context context2) {
                Configuration configuration2 = this.a;
                if (configuration2 != null) {
                    configuration2.getClass();
                }
                return NetworkUtils.isNetworkAvailableFast(context2);
            }
        });
        C0HKM.LIZIZ(C14ZR.class, new C14ZR(context) { // from class: X.14ZO
            public final C20334014ad a;

            @Override // X.C14ZR
            public final C20334014ad LJL() {
                return this.a;
            }

            {
                ((C14TW) C0HKM.LIZ(C14TW.class)).config();
                this.a = new C20334014ad(context);
            }
        });
        this.LJII = new Object() { // from class: X.14ZT
        };
        ((Handler) r2.LIZIZ(new Object[0])).post(new Runnable() { // from class: X.14TV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ((C14TW) C0HKM.LIZ(C14TW.class)).config().getClass();
                    throw null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.SyncSDKImplV4$5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }
}

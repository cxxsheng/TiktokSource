package X;

import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.filter.FindContourInfo;
import com.ss.avframework.livestreamv2.utils.ZlibCompressUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1567605yB {
    public final C1552605vl LIZ;
    public final AtomicInteger LIZIZ;
    public volatile HandlerThreadC2214011BeG LIZJ;
    public volatile TransmitHandler LIZLLL;
    public Disposable LJ;
    public long LJFF;

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset. state=");
        sb.append(this.LIZIZ.get());
        ALogger.e("CarnivalBinarySeiHandler", StringBuilderCache.release(sb));
        if (this.LIZIZ.get() != 0) {
            this.LIZIZ.set(0);
            HandlerThreadC2214011BeG handlerThreadC2214011BeG = this.LIZJ;
            if (handlerThreadC2214011BeG != null) {
                handlerThreadC2214011BeG.quit();
            }
            this.LIZJ = null;
            this.LIZLLL = null;
            Disposable disposable = this.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJ = null;
        }
    }

    public C1567605yB(C1552605vl contourInfo) {
        Intrinsics.checkNotNullParameter(contourInfo, "contourInfo");
        this.LIZ = contourInfo;
        this.LIZIZ = new AtomicInteger();
    }

    public final void LIZ(final ByteBuffer byteBuffer) {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJZ0;
        Observable<Boolean> observableOnValueChanged;
        Observable<Boolean> observableObserveOn;
        if (byteBuffer != null && byteBuffer.remaining() > 0) {
            int i = this.LIZIZ.get();
            if (i != 0) {
                if (i == 2) {
                    final long j = this.LJFF;
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    this.LJFF = jCurrentTimeMillis;
                    TransmitHandler transmitHandler = this.LIZLLL;
                    if (transmitHandler != null) {
                        transmitHandler.post(new Runnable(byteBuffer, j, jCurrentTimeMillis) { // from class: X.05sc
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ ByteBuffer b;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1599400rc7 interfaceC1599400rc7LIZIZ;
                                InterfaceC1162204Zt<C1552605vl> interfaceC1162204ZtNu;
                                C1567605yB c1567605yB = this.a;
                                ByteBuffer byteBuffer2 = this.b;
                                c1567605yB.getClass();
                                try {
                                    FindContourInfo contourInfoFromByteBuffer = ZlibCompressUtils.getContourInfoFromByteBuffer(byteBuffer2);
                                    if (contourInfoFromByteBuffer != null) {
                                        c1567605yB.LIZ.LIZ = contourInfoFromByteBuffer;
                                        if (contourInfoFromByteBuffer.mVersion == 1 && (interfaceC1599400rc7LIZIZ = C1578090r3k.LIZIZ()) != null && (interfaceC1162204ZtNu = interfaceC1599400rc7LIZIZ.Nu()) != null) {
                                            interfaceC1162204ZtNu.setValue(c1567605yB.LIZ);
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.car39", "doh", "java/lang/Exception", ProfileManager.VERSION);
                                    ALogger.e("CARNIVAL_MESSAGE", "parse binary data error");
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            this.LIZIZ.set(1);
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.LIZJ = new HandlerThreadC2214011BeG("CarnivalBinarySeiHandler", C1557805wb.LIZ.getValue().LIZLLL, new InterfaceC2214021BeH() { // from class: X.05yC
                @Override // X.InterfaceC2214021BeH
                public final void LIZIZ() {
                    ALogger.i("CarnivalBinarySeiHandler", "handler thread quit");
                }

                @Override // X.InterfaceC2214021BeH
                public final void LIZJ(HandlerThreadC2214011BeG thread) {
                    Intrinsics.checkNotNullParameter(thread, "thread");
                    if (this.LIZ.LIZIZ.compareAndSet(1, 2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handler start success. cost=");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        ALogger.i("CarnivalBinarySeiHandler", StringBuilderCache.release(sb));
                        C1567605yB c1567605yB = this.LIZ;
                        TransmitHandler transmitHandler2 = new TransmitHandler(thread.getLooper());
                        QmiHandler.setName2(transmitHandler2, "CarnivalBinarySeiHandler$startHandlerThread$1_onLooperPrepared_handler");
                        c1567605yB.LIZLLL = transmitHandler2;
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handler start failed. cur state is ");
                    sb2.append(this.LIZ.LIZIZ.get());
                    ALogger.i("CarnivalBinarySeiHandler", StringBuilderCache.release(sb2));
                }
            });
            HandlerThreadC2214011BeG handlerThreadC2214011BeG = this.LIZJ;
            if (handlerThreadC2214011BeG != null) {
                ThreadMethodProxy.start(handlerThreadC2214011BeG);
            }
            Disposable disposable = this.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            InterfaceC1599400rc7 interfaceC1599400rc7LIZIZ = C1578090r3k.LIZIZ();
            if (interfaceC1599400rc7LIZIZ != null && (interfaceC1162204ZtJZ0 = interfaceC1599400rc7LIZIZ.jZ0()) != null && (observableOnValueChanged = interfaceC1162204ZtJZ0.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 540), 348));
            } else {
                disposableSubscribe = null;
            }
            this.LJ = disposableSubscribe;
        }
    }
}

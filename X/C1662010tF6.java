package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0tF6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662010tF6 implements InterfaceC285130Azk {
    public static final /* synthetic */ int LJIIL = 0;
    public final HandlerC285120Azj LIZ;
    public long LIZIZ;
    public long LIZJ;
    public float LIZLLL;
    public boolean LJ;
    public InterfaceC1662100tFF LJFF;
    public boolean LJI;
    public boolean LJII;
    public float LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public InterfaceC1662110tFG LJIIJJI;

    public final void LIZ() {
        this.LJIIJ = 0L;
        this.LJIIIIZZ = 0.0f;
        QmiHandler.removeMessages2(this.LIZ, 10001);
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task-");
        sb.append(hashCode());
        sb.append(" reset() duration ");
        sb.append(this.LIZIZ);
        sb.append(", mInterval ");
        sb.append(this.LIZJ);
        c1664120tIV.LIZJ("ScheduledProgressTask", StringBuilderCache.release(sb));
    }

    public C1662010tF6(long j) {
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0Azj
            public final WeakReference<InterfaceC285130Azk> r;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Looper looperMyLooper;
                if (Looper.myLooper() == null) {
                    looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                } else {
                    looperMyLooper = Looper.myLooper();
                }
                super(looperMyLooper);
                this.r = new WeakReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    InterfaceC285130Azk interfaceC285130Azk = this.r.get();
                    if (interfaceC285130Azk != null && message != null) {
                        interfaceC285130Azk.handleMsg(message);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ScheduledProgressTask_<init>_mHandler");
        this.LIZ = (HandlerC285120Azj) transmitHandler;
        this.LIZIZ = PageSessionHandleDelay.DEFAULT;
        this.LIZJ = j;
        this.LIZLLL = (j / PageSessionHandleDelay.DEFAULT) * 100.0f;
    }

    public final void LJFF(boolean z) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task-");
        sb.append(hashCode());
        sb.append("  stop()");
        c1664120tIV.LIZJ("ScheduledProgressTask", StringBuilderCache.release(sb));
        LIZLLL(false, z);
        LIZJ(false, z);
        LIZ();
    }

    @Override // X.InterfaceC285130Azk
    public final void handleMsg(Message message) {
        if (message != null && message.what == 10001) {
            Object obj = message.obj;
            if (obj != null) {
                float fFloatValue = ((Float) obj).floatValue();
                C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Task-");
                sb.append(hashCode());
                sb.append("  handleMsg() progress: ");
                sb.append(fFloatValue);
                c1664120tIV.LIZJ("ScheduledProgressTask", StringBuilderCache.release(sb));
                if (fFloatValue < 100.0f) {
                    this.LJIIIIZZ = fFloatValue;
                    long j = this.LIZJ;
                    this.LJIIIZ = j;
                    float f = this.LIZLLL;
                    float f2 = fFloatValue + f;
                    if (f2 >= 100.0f) {
                        this.LJIIIZ = (long) ((((100.0f - fFloatValue) * 1.0f) / f) * j);
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIJ;
                        long j2 = this.LIZIZ;
                        if (jCurrentTimeMillis < j2) {
                            this.LJIIIZ = RangesKt___RangesKt.coerceAtMost(this.LJIIIZ, j2 - jCurrentTimeMillis);
                        }
                        InterfaceC1662100tFF interfaceC1662100tFF = this.LJFF;
                        if (interfaceC1662100tFF != null) {
                            interfaceC1662100tFF.LIZ(this.LJIIIIZZ, this.LJIIIZ, 99.0f, this.LIZIZ);
                        }
                    } else {
                        InterfaceC1662100tFF interfaceC1662100tFF2 = this.LJFF;
                        if (interfaceC1662100tFF2 != null) {
                            interfaceC1662100tFF2.LIZ(fFloatValue, j, f2, this.LIZIZ);
                        }
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 10001;
                    messageObtain.obj = Float.valueOf(fFloatValue + this.LIZLLL);
                    sendMessageDelayed(messageObtain, this.LJIIIZ);
                    return;
                }
                LIZ();
                InterfaceC1662100tFF interfaceC1662100tFF3 = this.LJFF;
                if (interfaceC1662100tFF3 != null) {
                    interfaceC1662100tFF3.LIZ(100.0f, this.LJIIIZ, 100.0f, this.LIZIZ);
                }
                InterfaceC1662100tFF interfaceC1662100tFF4 = this.LJFF;
                if ((interfaceC1662100tFF4 != null && !interfaceC1662100tFF4.checkTaskEnable()) || !this.LJ || !this.LJI || QmiHandler.hasMessages2(this.LIZ, 10001)) {
                    return;
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 10001;
                messageObtain2.obj = Float.valueOf(0.0f);
                sendMessageDelayed(messageObtain2, this.LIZJ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
    }

    public final void LIZJ(boolean z, boolean z2) {
        InterfaceC1662110tFG interfaceC1662110tFG;
        if (this.LJII != z) {
            this.LJII = z;
            InterfaceC1662110tFG interfaceC1662110tFG2 = this.LJIIJJI;
            if (interfaceC1662110tFG2 != null) {
                interfaceC1662110tFG2.LIZ();
            }
        }
        if (!z2 && (interfaceC1662110tFG = this.LJIIJJI) != null) {
            interfaceC1662110tFG.LIZIZ();
        }
    }

    public final void LIZLLL(boolean z, boolean z2) {
        InterfaceC1662110tFG interfaceC1662110tFG;
        if (this.LJI != z) {
            this.LJI = z;
            InterfaceC1662110tFG interfaceC1662110tFG2 = this.LJIIJJI;
            if (interfaceC1662110tFG2 != null) {
                interfaceC1662110tFG2.LIZ();
            }
        }
        if (!z2 && (interfaceC1662110tFG = this.LJIIJJI) != null) {
            interfaceC1662110tFG.LIZIZ();
        }
    }

    public final void LIZIZ(float f, boolean z) {
        if (!z) {
            this.LJIIIIZZ = f;
            InterfaceC1662100tFF interfaceC1662100tFF = this.LJFF;
            if (interfaceC1662100tFF != null) {
                interfaceC1662100tFF.LIZIZ(f);
                return;
            }
            return;
        }
        if (!this.LJI) {
            return;
        }
        QmiHandler.removeMessages2(this.LIZ, 10001);
        Message messageObtain = Message.obtain();
        messageObtain.what = 10001;
        messageObtain.obj = Float.valueOf(f);
        sendMessage(messageObtain);
    }

    public final void LJ(boolean z, float f, boolean z2, boolean z3, long j) {
        boolean zCheckTaskEnable;
        InterfaceC1662100tFF interfaceC1662100tFF;
        InterfaceC1662100tFF interfaceC1662100tFF2 = this.LJFF;
        if (interfaceC1662100tFF2 != null) {
            zCheckTaskEnable = interfaceC1662100tFF2.checkTaskEnable();
        } else {
            zCheckTaskEnable = true;
        }
        if (!zCheckTaskEnable) {
            C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Task-");
            sb.append(hashCode());
            sb.append("  start()  mIsStarted:");
            sb.append(this.LJI);
            sb.append(" mIsPaused:");
            sb.append(this.LJII);
            sb.append(" checkTaskEnable =false return  ");
            c1664120tIV.LIZJ("ScheduledProgressTask", StringBuilderCache.release(sb));
            return;
        }
        if (z2) {
            LJFF(z3);
        }
        if (this.LJI && !this.LJII) {
            C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Task-");
            sb2.append(hashCode());
            sb2.append("  start() mIsStarted:");
            sb2.append(this.LJI);
            sb2.append(" mIsPaused:");
            sb2.append(this.LJII);
            sb2.append(" return");
            c1664120tIV2.LIZJ("ScheduledProgressTask", StringBuilderCache.release(sb2));
            return;
        }
        this.LJ = z;
        if (j > 0) {
            this.LIZIZ = j;
            this.LIZLLL = (this.LIZJ / j) * 100.0f;
        }
        LIZLLL(true, z3);
        if (f != 0.0f && (interfaceC1662100tFF = this.LJFF) != null) {
            interfaceC1662100tFF.LIZIZ(f);
        }
        QmiHandler.removeMessages2(this.LIZ, 10001);
        this.LJIIJ = System.currentTimeMillis();
        Message messageObtain = Message.obtain();
        messageObtain.what = 10001;
        messageObtain.obj = Float.valueOf(f);
        sendMessage(messageObtain);
    }
}

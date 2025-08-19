package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661630tEU implements WeakHandler.IHandler {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3590m = 0;
    public final WeakHandler a;
    public long b;
    public long c;
    public float d;
    public boolean e;
    public InterfaceC1661780tEj f;
    public boolean g;
    public boolean h;
    public float i;
    public long j;
    public long k;
    public InterfaceC1661800tEl l;

    public /* synthetic */ C1661630tEU() {
        this("slides_photos", PageSessionHandleDelay.DEFAULT, 300L);
    }

    public final void LIZIZ() {
        this.k = 0L;
        this.i = 0.0f;
        QmiHandler.removeMessages2(this.a, 10001);
    }

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task pause() mIsStarted:");
        sb.append(this.g);
        sb.append(" mIsPaused:");
        sb.append(this.h);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        if (this.g) {
            LJ(true, false);
            this.k = 0L;
            QmiHandler.removeMessages2(this.a, 10001);
        }
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task  resume() mIsStarted:");
        sb.append(this.g);
        sb.append(" mIsPaused:");
        sb.append(this.h);
        sb.append(" mCurrentProgress:");
        sb.append(this.i);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        InterfaceC1661780tEj interfaceC1661780tEj = this.f;
        if (interfaceC1661780tEj != null && !interfaceC1661780tEj.checkTaskEnable()) {
            ALog.i("slides_clip", "Task resume() checkTaskEnable =false return  ");
            return;
        }
        if (this.g && this.h) {
            LJ(false, false);
            QmiHandler.removeMessages2(this.a, 10001);
            Message messageObtain = Message.obtain();
            messageObtain.what = 10001;
            messageObtain.obj = Float.valueOf(this.i);
            this.a.sendMessage(messageObtain);
        }
    }

    public final void LIZLLL(float f) {
        if (this.g) {
            QmiHandler.removeMessages2(this.a, 10001);
            Message messageObtain = Message.obtain();
            messageObtain.what = 10001;
            messageObtain.obj = Float.valueOf(f);
            this.a.sendMessage(messageObtain);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        ALog.i("slides_clip", "Task  stop()");
        LJFF(false, z);
        LJ(false, z);
        LIZIZ();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 10001) {
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            if (fFloatValue < 100.0f) {
                this.i = fFloatValue;
                long j = this.c;
                this.j = j;
                float f = this.d;
                float f2 = fFloatValue + f;
                if (f2 >= 100.0f) {
                    this.j = (long) ((((100.0f - fFloatValue) * 1.0f) / f) * j);
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
                    long j2 = this.b;
                    if (jCurrentTimeMillis < j2) {
                        this.j = Math.min(this.j, j2 - jCurrentTimeMillis);
                    }
                    InterfaceC1661780tEj interfaceC1661780tEj = this.f;
                    if (interfaceC1661780tEj != null) {
                        interfaceC1661780tEj.LIZ(this.i, this.j, 99.0f);
                    }
                } else {
                    InterfaceC1661780tEj interfaceC1661780tEj2 = this.f;
                    if (interfaceC1661780tEj2 != null) {
                        interfaceC1661780tEj2.LIZ(fFloatValue, j, f2);
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 10001;
                messageObtain.obj = Float.valueOf(fFloatValue + this.d);
                this.a.sendMessageDelayed(messageObtain, this.j);
                return;
            }
            LIZIZ();
            InterfaceC1661780tEj interfaceC1661780tEj3 = this.f;
            if (interfaceC1661780tEj3 != null) {
                interfaceC1661780tEj3.LIZ(100.0f, this.j, 100.0f);
            }
            InterfaceC1661780tEj interfaceC1661780tEj4 = this.f;
            if ((interfaceC1661780tEj4 != null && !interfaceC1661780tEj4.checkTaskEnable()) || !this.e || !this.g || QmiHandler.hasMessages2(this.a, 10001)) {
                return;
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 10001;
            messageObtain2.obj = Float.valueOf(0.0f);
            this.a.sendMessageDelayed(messageObtain2, this.c);
        }
    }

    public final void LJ(boolean z, boolean z2) {
        InterfaceC1661800tEl interfaceC1661800tEl;
        if (this.h != z) {
            this.h = z;
            InterfaceC1661800tEl interfaceC1661800tEl2 = this.l;
            if (interfaceC1661800tEl2 != null) {
                interfaceC1661800tEl2.LIZ();
            }
        }
        if (!z2 && (interfaceC1661800tEl = this.l) != null) {
            interfaceC1661800tEl.LIZIZ();
        }
    }

    public final void LJFF(boolean z, boolean z2) {
        InterfaceC1661800tEl interfaceC1661800tEl;
        if (this.g != z) {
            this.g = z;
            InterfaceC1661800tEl interfaceC1661800tEl2 = this.l;
            if (interfaceC1661800tEl2 != null) {
                interfaceC1661800tEl2.LIZ();
            }
        }
        if (!z2 && (interfaceC1661800tEl = this.l) != null) {
            interfaceC1661800tEl.LIZIZ();
        }
    }

    public C1661630tEU(String key, long j, long j2) {
        Intrinsics.checkNotNullParameter(key, "key");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ScheduledProgressTask_<init>_mHandler");
        this.a = weakHandler;
        this.b = j;
        this.c = j2;
        this.d = (j2 / j) * 100.0f;
    }

    public final void LJI(long j, boolean z, boolean z2, boolean z3) {
        boolean zCheckTaskEnable;
        InterfaceC1661780tEj interfaceC1661780tEj = this.f;
        if (interfaceC1661780tEj != null) {
            zCheckTaskEnable = interfaceC1661780tEj.checkTaskEnable();
        } else {
            zCheckTaskEnable = true;
        }
        if (!zCheckTaskEnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Task start()  mIsStarted:");
            sb.append(this.g);
            sb.append(" mIsPaused:");
            sb.append(this.h);
            sb.append(" checkTaskEnable =false return  ");
            ALog.i("slides_clip", StringBuilderCache.release(sb));
            return;
        }
        if (z2) {
            LJIIIIZZ(z3);
        }
        if (this.g && !this.h) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Task start() mIsStarted:");
            sb2.append(this.g);
            sb2.append(" mIsPaused:");
            sb2.append(this.h);
            sb2.append(" return");
            ALog.i("slides_clip", StringBuilderCache.release(sb2));
            return;
        }
        this.e = z;
        if (j > 0) {
            this.b = j;
            this.d = (this.c / j) * 100.0f;
        }
        LJFF(true, z3);
        QmiHandler.removeMessages2(this.a, 10001);
        this.k = System.currentTimeMillis();
        Message messageObtain = Message.obtain();
        messageObtain.what = 10001;
        messageObtain.obj = Float.valueOf(0.0f);
        this.a.sendMessage(messageObtain);
    }
}

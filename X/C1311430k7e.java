package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311430k7e implements WeakHandler.IHandler {
    public final WeakHandler a;
    public long b;
    public final long c;
    public float d;
    public boolean e;
    public InterfaceC1311460k7h f;
    public boolean g;
    public boolean h;
    public float i;
    public long j;
    public long k;
    public InterfaceC1311490k7k l;

    public C1311430k7e() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ScheduledProgressTask_<init>_mHandler");
        this.a = weakHandler;
        this.b = PageSessionHandleDelay.DEFAULT;
        this.c = 300L;
        this.d = (300 / PageSessionHandleDelay.DEFAULT) * 100.0f;
    }

    public final void LIZ(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        InterfaceC1311490k7k interfaceC1311490k7k = this.l;
        if (interfaceC1311490k7k != null) {
            interfaceC1311490k7k.LIZ();
        }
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
                    InterfaceC1311460k7h interfaceC1311460k7h = this.f;
                    if (interfaceC1311460k7h != null) {
                        interfaceC1311460k7h.LIZ(this.i, this.j, 99.0f);
                    }
                } else {
                    InterfaceC1311460k7h interfaceC1311460k7h2 = this.f;
                    if (interfaceC1311460k7h2 != null) {
                        interfaceC1311460k7h2.LIZ(fFloatValue, j, f2);
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 10001;
                messageObtain.obj = Float.valueOf(fFloatValue + this.d);
                this.a.sendMessageDelayed(messageObtain, this.j);
                return;
            }
            this.k = 0L;
            this.i = 0.0f;
            QmiHandler.removeMessages2(this.a, 10001);
            InterfaceC1311460k7h interfaceC1311460k7h3 = this.f;
            if (interfaceC1311460k7h3 != null) {
                interfaceC1311460k7h3.LIZ(100.0f, this.j, 100.0f);
            }
            InterfaceC1311460k7h interfaceC1311460k7h4 = this.f;
            if ((interfaceC1311460k7h4 != null && !interfaceC1311460k7h4.checkTaskEnable()) || !this.e || !this.g || QmiHandler.hasMessages2(this.a, 10001)) {
                return;
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 10001;
            messageObtain2.obj = Float.valueOf(0.0f);
            this.a.sendMessageDelayed(messageObtain2, this.c);
        }
    }
}

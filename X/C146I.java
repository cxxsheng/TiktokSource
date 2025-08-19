package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.146I, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C146I implements WeakHandler.IHandler {
    public final WeakHandler a;
    public long b;
    public final long c;
    public float d;
    public boolean e;
    public C146N f;
    public boolean g;
    public long h;
    public long i;

    public C146I() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "FeedScheduledProgressTask_<init>_mHandler");
        this.a = weakHandler;
        this.b = PageSessionHandleDelay.DEFAULT;
        this.c = PageSessionHandleDelay.DEFAULT;
        this.d = (PageSessionHandleDelay.DEFAULT / PageSessionHandleDelay.DEFAULT) * 100.0f;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 10001) {
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            if (fFloatValue < 100.0f) {
                long j = this.c;
                this.h = j;
                float f = this.d;
                if (fFloatValue + f >= 100.0f) {
                    this.h = (long) ((((100.0f - fFloatValue) * 1.0f) / f) * j);
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
                    long j2 = this.b;
                    if (jCurrentTimeMillis < j2) {
                        this.h = Math.min(this.h, j2 - jCurrentTimeMillis);
                    }
                    C146N c146n = this.f;
                    if (c146n != null) {
                        c146n.LIZ();
                    }
                } else {
                    C146N c146n2 = this.f;
                    if (c146n2 != null) {
                        c146n2.LIZ();
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 10001;
                messageObtain.obj = Float.valueOf(fFloatValue + this.d);
                this.a.sendMessageDelayed(messageObtain, this.h);
                return;
            }
            this.i = 0L;
            QmiHandler.removeMessages2(this.a, 10001);
            C146N c146n3 = this.f;
            if (c146n3 != null) {
                c146n3.LIZ();
            }
            C146N c146n4 = this.f;
            if (c146n4 != null) {
                c146n4.checkTaskEnable();
            }
            if (!this.e || !this.g || QmiHandler.hasMessages2(this.a, 10001)) {
                return;
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 10001;
            messageObtain2.obj = Float.valueOf(0.0f);
            this.a.sendMessageDelayed(messageObtain2, this.c);
        }
    }
}

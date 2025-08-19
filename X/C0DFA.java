package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFA implements WeakHandler.IHandler {
    public final WeakHandler a;
    public final long b;
    public final float c;
    public C0DG4 d;
    public boolean e;
    public boolean f;
    public float g;
    public long h;

    public final void LIZ() {
        if (QmiHandler.hasMessages2(this.a, 1)) {
            QmiHandler.removeMessages2(this.a, 1);
        }
    }

    public C0DFA() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ScheduledSlideImagesProgressTask_<init>_mHandler");
        this.a = weakHandler;
        this.b = 20L;
        this.c = (20 / 2000) * 100.0f;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1) {
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            if (fFloatValue < 100.0f) {
                this.g = fFloatValue;
                long j = this.b;
                this.h = j;
                float f = this.c;
                float f2 = fFloatValue + f;
                if (f2 >= 100.0f) {
                    this.h = (long) ((((100.0f - fFloatValue) * 1.0f) / f) * j);
                    C0DG4 c0dg4 = this.d;
                    if (c0dg4 != null) {
                        c0dg4.LIZIZ(fFloatValue, 100.0f);
                    }
                } else {
                    C0DG4 c0dg42 = this.d;
                    if (c0dg42 != null) {
                        c0dg42.LIZIZ(fFloatValue, f2);
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = Float.valueOf(fFloatValue + this.c);
                this.a.sendMessageDelayed(messageObtain, this.h);
                return;
            }
            this.g = 0.0f;
            LIZ();
            C0DG4 c0dg43 = this.d;
            if (c0dg43 != null) {
                c0dg43.LIZIZ(100.0f, 100.0f);
            }
            C0DG4 c0dg44 = this.d;
            if (c0dg44 != null) {
                c0dg44.LIZ();
                return;
            }
            if (!this.e || QmiHandler.hasMessages2(this.a, 1)) {
                return;
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 1;
            messageObtain2.obj = Float.valueOf(0.0f);
            this.a.sendMessageDelayed(messageObtain2, this.b);
        }
    }
}

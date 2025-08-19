package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.platform.horae.java_impl.async.AsyncMessageHandleUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.02a2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C653502a2 implements Handler.Callback {
    public static final C653502a2 c = new C653502a2();
    public final List<C654302aA> a = new ArrayList();
    public Handler.Callback b;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final boolean LIZ(Message message) {
        if (message.arg2 == 1000089) {
            Handler.Callback callback = this.b;
            if (callback == null) {
                return false;
            }
            return callback.handleMessage(message);
        }
        if (AsyncMessageHandleUtils.isServiceOrReceiverMessage(message)) {
            RunnableC653902a6 runnableC653902a6LIZ = RunnableC653902a6.LIZ();
            runnableC653902a6LIZ.getClass();
            Message messageObtain = Message.obtain(message);
            Message messageObtain2 = Message.obtain(runnableC653902a6LIZ.a);
            messageObtain2.obj = messageObtain;
            runnableC653902a6LIZ.a.sendMessageAtTime(messageObtain2, message.getWhen());
            return true;
        }
        if (AsyncMessageHandleUtils.isMessageNeedBeLocked(message)) {
            AsyncMessageHandleUtils.handleMessage(Message.obtain(message));
            return true;
        }
        Handler.Callback callback2 = this.b;
        if (callback2 == null) {
            return false;
        }
        return callback2.handleMessage(message);
    }
}

package X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;

/* renamed from: X.19yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21756619yb {
    public final Messenger LIZ;
    public final Bundle LIZIZ;

    public C21756619yb(IBinder iBinder, Bundle bundle) {
        this.LIZ = new Messenger(iBinder);
        this.LIZIZ = bundle;
    }

    public final void LIZ(Messenger messenger, int i, Bundle bundle) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.arg1 = 1;
        messageObtain.setData(bundle);
        messageObtain.replyTo = messenger;
        AsyncStackHandler.send(this.LIZ, messageObtain);
    }
}

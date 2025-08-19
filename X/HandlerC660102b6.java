package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.02b6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class HandlerC660102b6 extends QmiHandler {
    public final Handler r;

    @Override // com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public final String toString() {
        if (C660502bA.LIZ) {
            if (this.r != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getName());
                sb.append("_");
                sb.append(this.r.getClass().getSimpleName());
                return StringBuilderCache.release(sb);
            }
            return getName();
        }
        return "(" + getName() + "@" + hashCode() + ")-" + this.r;
    }

    public HandlerC660102b6(String str) {
        super(str);
        this.mLevel = 10;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Handler handler = this.r;
        if (handler != null) {
            handler.dispatchMessage(message);
        }
    }

    public HandlerC660102b6(Handler handler, String str) {
        super(handler.getLooper(), str);
        this.r = null;
        this.r = handler;
        this.mLevel = 10;
    }
}

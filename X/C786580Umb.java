package X;

import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.aweme.pad_impl.performance.base.ExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Umb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786580Umb implements InterfaceC786150Ulu {
    public final /* synthetic */ String LIZ;

    public C786580Umb(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC786150Ulu
    public final void LIZ(RunnableC786210Um0 r) {
        Intrinsics.checkNotNullParameter(r, "r");
        Lazy lazy = ExtensionsKt.LIZIZ;
        Handler handler = (Handler) lazy.getValue();
        String str = this.LIZ;
        Message messageObtain = Message.obtain((Handler) lazy.getValue(), r);
        messageObtain.obj = str;
        Intrinsics.checkNotNull(messageObtain);
        AsyncStackHandler.sendMessageAtFrontOfQueue(handler, messageObtain);
    }

    public final void LIZIZ(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        Lazy lazy = ExtensionsKt.LIZIZ;
        Handler handler = (Handler) lazy.getValue();
        String str = this.LIZ;
        Message messageObtain = Message.obtain((Handler) lazy.getValue(), r);
        messageObtain.obj = str;
        Intrinsics.checkNotNull(messageObtain);
        handler.sendMessage(messageObtain);
    }

    @Override // X.InterfaceC786150Ulu
    public final void postDelayed(Runnable r, long j) {
        Intrinsics.checkNotNullParameter(r, "r");
        Lazy lazy = ExtensionsKt.LIZIZ;
        Handler handler = (Handler) lazy.getValue();
        String str = this.LIZ;
        Message messageObtain = Message.obtain((Handler) lazy.getValue(), r);
        messageObtain.obj = str;
        Intrinsics.checkNotNull(messageObtain);
        handler.sendMessageDelayed(messageObtain, j);
    }
}

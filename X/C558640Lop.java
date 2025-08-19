package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.0Lop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558640Lop extends CoroutineDispatcher {
    public final boolean a;
    public final TransmitHandler b;
    public volatile C558640Lop c;
    public final C558640Lop d;

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final boolean isDispatchNeeded(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.a && Intrinsics.areEqual(Looper.myLooper(), this.b.getLooper())) {
            return false;
        }
        return true;
    }

    public C558640Lop(boolean z) {
        C558640Lop c558640Lop;
        this.a = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainFrontDispatcher_<init>_handler");
        this.b = transmitHandler;
        if (z) {
            c558640Lop = this;
        } else {
            c558640Lop = null;
        }
        this.c = c558640Lop;
        C558640Lop c558640Lop2 = this.c;
        if (c558640Lop2 == null) {
            c558640Lop2 = new C558640Lop(true);
            this.c = c558640Lop2;
        }
        this.d = c558640Lop2;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: dispatch */
    public final void mo3551dispatch(CoroutineContext context, Runnable block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        AsyncStackHandler.postAtFrontOfQueue(this.b, block);
    }
}

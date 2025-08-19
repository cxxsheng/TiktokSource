package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983470bag {
    public final InterfaceC983540ban LIZ;
    public RecyclerView LIZIZ;
    public ViewOnLayoutChangeListenerC983490bai LIZJ;
    public final TransmitHandler LIZLLL;
    public RunnableC983520bal LJ;
    public int LJFF;

    public final void LIZ() {
        ViewOnLayoutChangeListenerC983490bai viewOnLayoutChangeListenerC983490bai = this.LIZJ;
        if (viewOnLayoutChangeListenerC983490bai != null) {
            RecyclerView recyclerView = this.LIZIZ;
            if (recyclerView != null) {
                recyclerView.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC983490bai);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsubscribed from height changes for RecyclerView: ");
            sb.append(this.LIZIZ);
            StringBuilderCache.release(sb);
        }
        RunnableC983520bal runnableC983520bal = this.LJ;
        if (runnableC983520bal != null) {
            QmiHandler.removeCallbacks2(this.LIZLLL, runnableC983520bal);
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJ = null;
    }

    public C983470bag(Context context, InterfaceC983540ban listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiamondHeightMonitor_<init>_handler");
        this.LIZLLL = transmitHandler;
    }
}

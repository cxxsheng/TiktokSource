package X;

import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ETB, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ETB {
    public final RecyclerView LIZ;
    public C1919850zwy LIZIZ;
    public final TransmitHandler LIZJ;

    public final int LIZ() {
        int itemCount;
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        return itemCount - 1;
    }

    public C1ETB(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScrollToEndController_<init>_uiHandler");
        this.LIZJ = transmitHandler;
    }
}

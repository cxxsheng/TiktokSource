package X;

import androidx.recyclerview.widget.GridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10KX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10KX<Item> extends GridLayoutManager.SpanSizeLookup {
    public final GridLayoutManager LIZ;
    public final GridLayoutManager.SpanSizeLookup LIZIZ;
    public final C1AG2<Item> LIZJ;
    public final Set<Integer> LIZLLL;
    public final TransmitHandler LJ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        if (this.LIZLLL.contains(Integer.valueOf(this.LIZJ.getItemViewType(i)))) {
            return this.LIZ.getSpanCount();
        }
        return this.LIZIZ.getSpanSize(i);
    }

    public C10KX(GridLayoutManager layoutManager, GridLayoutManager.SpanSizeLookup origin, C1AG2<Item> adapter) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = layoutManager;
        this.LIZIZ = origin;
        this.LIZJ = adapter;
        this.LIZLLL = new LinkedHashSet();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FluentSpanSizeLookup_<init>_handler");
        this.LJ = transmitHandler;
    }
}

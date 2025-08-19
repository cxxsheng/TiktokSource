package X;

import Y.ASListenerS7S0100000_14;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.ec.window.base.utils.playable.controller.WindowRestrictMarginAreaProcessor;
import com.bytedance.android.ec.window.base.utils.playable.controller.playcontrol.WindowPlayControlStrategy;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608120NmR {
    public final AbstractC608170NmW LIZ;
    public final InterfaceC597010NMy LIZIZ;
    public final WindowRestrictMarginAreaProcessor LIZJ;
    public final WindowPlayControlStrategy LIZLLL;
    public RecyclerView LJ;
    public final Lazy LJFF;
    public final Rect LJI;
    public final ASListenerS7S0100000_14 LJII;

    public final void LIZ() {
        RecyclerView recyclerView = this.LJ;
        if (recyclerView == null || recyclerView.getScrollState() != 0) {
            return;
        }
        List<InterfaceC611420Nrl> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZIZ.LIZ(this.LIZJ));
        if (Intrinsics.areEqual(mutableList, this.LIZ.LIZ()) && (!(mutableList instanceof Collection) || !mutableList.isEmpty())) {
            for (InterfaceC611420Nrl interfaceC611420Nrl : mutableList) {
                if (interfaceC611420Nrl.LJLJJLL() == WindowPlayAbleType.VIDEO && interfaceC611420Nrl.isPlaying()) {
                    return;
                }
            }
        }
        recyclerView.getGlobalVisibleRect(this.LJI);
        WindowRestrictMarginAreaProcessor windowRestrictMarginAreaProcessor = this.LIZJ;
        if (windowRestrictMarginAreaProcessor != null) {
            windowRestrictMarginAreaProcessor.LIZ(this.LJI);
        }
        ((AbstractC608160NmV) this.LJFF.getValue()).LIZLLL(mutableList, this.LIZ, this.LJI);
    }

    public C608120NmR(C611360Nrf mgr, C597000NMx adapter, WindowRestrictMarginAreaProcessor windowRestrictMarginAreaProcessor, WindowPlayControlStrategy playControlStrategy) {
        Intrinsics.checkNotNullParameter(mgr, "mgr");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(playControlStrategy, "playControlStrategy");
        this.LIZ = mgr;
        this.LIZIZ = adapter;
        this.LIZJ = windowRestrictMarginAreaProcessor;
        this.LIZLLL = playControlStrategy;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 98));
        this.LJI = new Rect();
        this.LJII = new ASListenerS7S0100000_14(this, 1);
    }
}

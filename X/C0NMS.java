package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.store.utils.playable.controller.RestrictMarginAreaProcessor;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0NMS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NMS implements LifecycleEventObserver {
    public final RecyclerView a;
    public final LifecycleOwner b;
    public final RestrictMarginAreaProcessor c;
    public C596830NMg d;

    @Subscribe
    public final void refreshPlay(C0NJP event) {
        C596830NMg c596830NMg;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1 && (c596830NMg = this.d) != null) {
            c596830NMg.LIZ();
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        C596830NMg c596830NMg;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277410AnI.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && (c596830NMg = this.d) != null) {
                c596830NMg.LIZ.LIZLLL();
                return;
            }
            return;
        }
        C596830NMg c596830NMg2 = this.d;
        if (c596830NMg2 == null) {
            return;
        }
        c596830NMg2.LIZ.LIZIZ();
    }

    public C0NMS(ECHybridRecyclerView recyclerView, Fragment lifecycleOwner, RestrictMarginAreaProcessor restrictMarginAreaProcessor) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = recyclerView;
        this.b = lifecycleOwner;
        this.c = restrictMarginAreaProcessor;
    }
}

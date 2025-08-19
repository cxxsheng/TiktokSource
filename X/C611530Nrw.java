package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.model.response.RitTagUI;
import com.bytedance.android.shopping.widget.rittag.viewimpl.RitTagSplitView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611530Nrw implements LifecycleEventObserver {
    public static final C611660Ns9 d = new Object() { // from class: X.0Ns9
    };
    public static final Map<? extends Class<? extends Object>, RitTagUI.RitTagUIItem.UIItemType> e = MapsKt__MapsKt.mapOf(TuplesKt.to(C611990Nsg.class, RitTagUI.RitTagUIItem.UIItemType.TEXT), TuplesKt.to(C611980Nsf.class, RitTagUI.RitTagUIItem.UIItemType.IMAGE), TuplesKt.to(RitTagSplitView.class, RitTagUI.RitTagUIItem.UIItemType.SPLIT));
    public static final ConcurrentHashMap<LifecycleOwner, C611530Nrw> f = new ConcurrentHashMap<>();
    public final LifecycleOwner a;
    public final ConcurrentHashMap<RitTagUI.RitTagUIItem.UIItemType, LinkedBlockingQueue<InterfaceC611630Ns6>> b;
    public final LinkedBlockingQueue<C1045603wB> c;

    public C611530Nrw(LifecycleOwner lifecycleOwner) {
        this.a = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
        this.b = new ConcurrentHashMap<>();
        this.c = new LinkedBlockingQueue<>();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            this.b.clear();
            this.c.clear();
        }
    }
}

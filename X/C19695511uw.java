package X;

import android.view.View;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19695511uw implements InterfaceC19696511v6, Function1<View, Unit> {
    public final C19696011v1 a;
    public WeakReference<View> b;
    public final WeakHashMap<View, WeakReference<C19726811zz>> c;
    public final WeakHashMap<Object, WeakReference<View>> d;
    public final WeakHashMap<View, Boolean> e;

    @Override // X.InterfaceC19696511v6
    public final void LIZ(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // X.InterfaceC19696511v6
    public final void onPageDestroy(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(View view) {
        this.b = new WeakReference<>(view);
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC19696511v6
    public final void LIZJ(Object page) {
        View view;
        Intrinsics.checkNotNullParameter(page, "page");
        WeakReference<View> weakReferenceRemove = this.d.remove(page);
        if (weakReferenceRemove != null && (view = weakReferenceRemove.get()) != null) {
            LIZLLL(view);
        }
    }

    public C19695511uw(C19696011v1 pageMonitor) {
        Intrinsics.checkNotNullParameter(pageMonitor, "pageMonitor");
        this.a = pageMonitor;
        this.b = new WeakReference<>(null);
        this.c = new WeakHashMap<>();
        this.d = new WeakHashMap<>();
        this.e = new WeakHashMap<>();
    }

    public final void LIZIZ(View view) {
        C19726811zz c19726811zz;
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<C19726811zz> weakReference = this.c.get(view);
        if (weakReference != null && (c19726811zz = weakReference.get()) != null) {
            WeakReference<View> weakReference2 = c19726811zz.LIZLLL;
            if (weakReference2 != null && weakReference2.get() != null && c19726811zz.LJ) {
                c19726811zz.LIZJ = this;
                return;
            }
            c19726811zz.LIZIZ();
        }
        C19726811zz c19726811zz2 = new C19726811zz();
        c19726811zz2.LIZJ(view, this);
        this.c.put(view, new WeakReference<>(c19726811zz2));
    }

    public final void LIZLLL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Boolean bool = this.e.get(rootView);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.e.put(rootView, bool2);
        View view = this.b.get();
        if (view != null) {
            HashMap map = new HashMap();
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJFF(view, map);
            GPViewTrackData gPViewTrackDataLJIIJJI = GamecpTracker.LJIIJJI(rootView);
            if (gPViewTrackDataLJIIJJI != null && gPViewTrackDataLJIIJJI.isPageData() && gPViewTrackDataLJIIJJI.getRouterData().isEmpty()) {
                gPViewTrackDataLJIIJJI.setRouterData(map);
            }
        }
    }
}

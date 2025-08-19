package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightPrefetchAB;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.component.ContentStateComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.component.GuideBarStateComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.component.SkyLightPreloadComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.component.TopBackgroundStateComponent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202271B1a implements InterfaceC2202321B1f {
    public final WeakReference<C1009330cGO> LIZ;
    public final List<InterfaceC2202321B1f> LIZIZ;

    @Override // X.InterfaceC2202321B1f
    public final void onCreate() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onDestroy() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onPause() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onResume() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStart() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStop() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZJ() {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC2202321B1f) it.next()).LIZJ();
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZ(boolean z) {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC2202321B1f) it.next()).LIZ(z);
        }
    }

    public C2202271B1a(final WeakReference<C1009330cGO> weakReference) {
        C1009330cGO c1009330cGO;
        Fragment fragment;
        Lifecycle lifecycle;
        this.LIZ = weakReference;
        List<InterfaceC2202321B1f> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new ContentStateComponent(this.LIZ), new TopBackgroundStateComponent(weakReference), new C1009400cGV(weakReference), new C2202351B1i(weakReference), new GuideBarStateComponent(weakReference), new InterfaceC2202321B1f(weakReference) { // from class: X.0cGT
            public final WeakReference<C1009330cGO> LIZ;

            @Override // X.InterfaceC2202321B1f
            public final void LIZ(boolean z) {
            }

            @Override // X.InterfaceC2202321B1f
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2202321B1f
            public final void onCreate() {
            }

            @Override // X.InterfaceC2202321B1f
            public final void onDestroy() {
            }

            @Override // X.InterfaceC2202321B1f
            public final void onPause() {
            }

            @Override // X.InterfaceC2202321B1f
            public final void onResume() {
            }

            @Override // X.InterfaceC2202321B1f
            public final void onStart() {
            }

            @Override // X.InterfaceC2202321B1f
            public final void onStop() {
            }

            {
                this.LIZ = weakReference;
            }

            @Override // X.InterfaceC2202321B1f
            public final void LIZIZ(int i, boolean z) {
                C1009330cGO c1009330cGO2;
                WeakReference<C1009330cGO> weakReference2 = this.LIZ;
                if (weakReference2 != null && (c1009330cGO2 = weakReference2.get()) != null) {
                    c1009330cGO2.LLZL();
                }
            }

            @Override // X.InterfaceC2202321B1f
            public final void LIZLLL(int i, boolean z) {
                C1009330cGO c1009330cGO2;
                WeakReference<C1009330cGO> weakReference2 = this.LIZ;
                if (weakReference2 != null && (c1009330cGO2 = weakReference2.get()) != null) {
                    c1009330cGO2.LLZL();
                }
            }
        });
        if (HotSpotSkyLightPrefetchAB.LIZ() == 1 || HotSpotSkyLightPrefetchAB.LIZ() == 3) {
            listMutableListOf.add(new SkyLightPreloadComponent(weakReference));
        }
        this.LIZIZ = listMutableListOf;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null && (fragment = c1009330cGO.getFragment()) != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.1B1d
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    switch (AnonymousClass0984.LIZ[event.ordinal()]) {
                        case 1:
                            Iterator<T> it = this.a.LIZIZ.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC2202321B1f) it.next()).onDestroy();
                            }
                            break;
                        case 2:
                            Iterator<T> it2 = this.a.LIZIZ.iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC2202321B1f) it2.next()).onStop();
                            }
                            break;
                        case 3:
                            Iterator<T> it3 = this.a.LIZIZ.iterator();
                            while (it3.hasNext()) {
                                ((InterfaceC2202321B1f) it3.next()).onPause();
                            }
                            break;
                        case 4:
                            Iterator<T> it4 = this.a.LIZIZ.iterator();
                            while (it4.hasNext()) {
                                ((InterfaceC2202321B1f) it4.next()).onResume();
                            }
                            break;
                        case 5:
                            Iterator<T> it5 = this.a.LIZIZ.iterator();
                            while (it5.hasNext()) {
                                ((InterfaceC2202321B1f) it5.next()).onStart();
                            }
                            break;
                        case 6:
                            Iterator<T> it6 = this.a.LIZIZ.iterator();
                            while (it6.hasNext()) {
                                ((InterfaceC2202321B1f) it6.next()).onCreate();
                            }
                            break;
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZIZ(int i, boolean z) {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC2202321B1f) it.next()).LIZIZ(i, z);
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZLLL(int i, boolean z) {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC2202321B1f) it.next()).LIZLLL(i, z);
        }
    }
}

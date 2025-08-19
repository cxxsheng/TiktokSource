package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.alligator.tools.now.camera.shoot.album.NewMomentAlbumType;
import com.bytedance.alligator.tools.now.camera.shoot.album.NowCameraAlbumComponent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w62, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771710w62 implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public InterfaceC1771780w69 b;
    public final Map<NewMomentAlbumType, InterfaceC1771780w69> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        InterfaceC1771780w69 interfaceC1771780w69 = this.b;
        if (interfaceC1771780w69 != null) {
            interfaceC1771780w69.onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        InterfaceC1771780w69 interfaceC1771780w69 = this.b;
        if (interfaceC1771780w69 != null) {
            interfaceC1771780w69.onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
    }

    public C1771710w62(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.c = new LinkedHashMap();
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public final void LIZIZ(NewMomentAlbumType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.b = (InterfaceC1771780w69) ((LinkedHashMap) this.c).get(type);
        for (InterfaceC1771780w69 interfaceC1771780w69 : ((LinkedHashMap) this.c).values()) {
            if (!Intrinsics.areEqual(interfaceC1771780w69, this.b)) {
                interfaceC1771780w69.setViewVisibility(8);
            }
        }
        InterfaceC1771780w69 interfaceC1771780w692 = this.b;
        if (interfaceC1771780w692 != null) {
            interfaceC1771780w692.setViewVisibility(0);
        }
    }

    public final void LIZ(NewMomentAlbumType type, NowCameraAlbumComponent component) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(component, "component");
        this.c.put(type, component);
    }
}

package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.livesdk.impl.liveentrance.liveminimize.LiveMinimizeService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927800a8t implements ByteXGenericLifecycleObserver {
    public static final C927800a8t b = new C927800a8t();
    public final Map<Class<?>, InterfaceC927810a8u> a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public C927800a8t() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        linkedHashMap.put(LiveMinimizeService.class, new LiveMinimizeService());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC927810a8u) it.next()).onDetach();
        }
        ((LinkedHashMap) this.a).clear();
    }

    public final <T extends InterfaceC927810a8u> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((LinkedHashMap) this.a).get(clazz);
        if (obj instanceof InterfaceC927810a8u) {
            return (T) obj;
        }
        return null;
    }

    public final void LIZIZ(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC927810a8u) it.next()).LIZLLL(params);
        }
    }
}

package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193610h3c {
    public final C0ZHL LIZ;
    public final C1193520h3T LIZIZ;
    public final C1193620h3d LIZJ = new LifecycleEventObserver() { // from class: X.0h3d
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
            Intrinsics.checkNotNullParameter(event, "event");
            int i = C277620And.LIZ[event.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    EventCenter.unregisterJsEventSubscriber("hotspot_search_dynamic_tab_switch", this.a.LIZLLL);
                    return;
                }
                return;
            }
            EventCenter.registerJsEventSubscriber("hotspot_search_dynamic_tab_switch", this.a.LIZLLL);
        }
    };
    public final C1193630h3e LIZLLL = new JsEventSubscriber() { // from class: X.0h3e
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String strOptString;
            C1193520h3T c1193520h3T;
            NextLiveData<String> nextLiveData;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params != null && (strOptString = XCollectionsKt.optString(params, "tab_id", "")) != null && (c1193520h3T = this.a.LIZIZ) != null && (nextLiveData = c1193520h3T.d) != null) {
                nextLiveData.setValue(strOptString);
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0h3d] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0h3e] */
    public C1193610h3c(C0ZHL c0zhl, C1193520h3T c1193520h3T) {
        this.LIZ = c0zhl;
        this.LIZIZ = c1193520h3T;
    }
}

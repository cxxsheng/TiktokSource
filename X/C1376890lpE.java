package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376890lpE implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final Map<String, C1376900lpF> b;

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        Task.callInBackground(new Callable() { // from class: X.0lpD
            @Override // java.util.concurrent.Callable
            public final Object call() {
                for (V v : ((LinkedHashMap) this.a.b).values()) {
                    if (v.LIZIZ > 0) {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("url_type", v.LIZ);
                        eventMapBuilder.appendParam("request_count", v.LIZIZ);
                        eventMapBuilder.appendParam("error_count", v.LIZJ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_request_info", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.face2face.mob.F2fRequestTogetherMonitor", "com.ss.android.ugc.aweme.face2face.mob.F2fRequestTogetherMonitor", "post", "()V", "0");
                        String msg = "postTogether " + v;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }
                    v.LIZIZ = 0;
                    v.LIZJ = 0;
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final C1376900lpF LIZ() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        Object c1376900lpF = linkedHashMap.get("hbget");
        if (c1376900lpF == null) {
            c1376900lpF = new C1376900lpF();
            linkedHashMap.put("hbget", c1376900lpF);
        }
        return (C1376900lpF) c1376900lpF;
    }

    public C1376890lpE(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = new LinkedHashMap();
        boolean z = C216500lk.LIZ;
        if (C216500lk.LIZ) {
            lifecycleOwner.getLifecycle().addObserver(this);
        }
    }

    public final void LIZIZ(String str) {
        if (!C216500lk.LIZ) {
            return;
        }
        C1376900lpF c1376900lpFLIZ = LIZ();
        c1376900lpFLIZ.LIZJ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("increaseErrorCount, ");
        sb.append("hbget");
        sb.append(", ");
        sb.append(c1376900lpFLIZ.LIZJ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void LIZJ(String str) {
        if (!C216500lk.LIZ) {
            return;
        }
        C1376900lpF c1376900lpFLIZ = LIZ();
        c1376900lpFLIZ.LIZIZ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("increaseRequestCount, ");
        sb.append("hbget");
        sb.append(", ");
        sb.append(c1376900lpFLIZ.LIZIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}

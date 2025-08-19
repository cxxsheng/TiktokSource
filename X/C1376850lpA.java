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

/* renamed from: X.0lpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376850lpA implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final Map<String, C1376870lpC> b;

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
        Task.callInBackground(new Callable() { // from class: X.0lpB
            @Override // java.util.concurrent.Callable
            public final Object call() {
                for (V v : ((LinkedHashMap) this.a.b).values()) {
                    if (v.LIZIZ > 0) {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("url_type", v.LIZ);
                        eventMapBuilder.appendParam("request_count", v.LIZIZ);
                        eventMapBuilder.appendParam("error_count", v.LIZJ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_request_info", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fRequestTogetherMonitor", "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fRequestTogetherMonitor", "post", "()V", "0");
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

    public C1376850lpA(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = new LinkedHashMap();
        boolean z = C226800nP.LIZ;
        if (C226800nP.LIZ) {
            lifecycleOwner.getLifecycle().addObserver(this);
        }
    }

    public final C1376870lpC LIZ(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        Object c1376870lpC = linkedHashMap.get(str);
        if (c1376870lpC == null) {
            c1376870lpC = new C1376870lpC(str);
            linkedHashMap.put(str, c1376870lpC);
        }
        return (C1376870lpC) c1376870lpC;
    }

    public final void LIZIZ(String str) {
        if (!C226800nP.LIZ) {
            return;
        }
        C1376870lpC c1376870lpCLIZ = LIZ(str);
        c1376870lpCLIZ.LIZJ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("increaseErrorCount, ");
        sb.append(str);
        sb.append(", ");
        sb.append(c1376870lpCLIZ.LIZJ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void LIZJ(String str) {
        if (!C226800nP.LIZ) {
            return;
        }
        C1376870lpC c1376870lpCLIZ = LIZ(str);
        c1376870lpCLIZ.LIZIZ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("increaseRequestCount, ");
        sb.append(str);
        sb.append(", ");
        sb.append(c1376870lpCLIZ.LIZIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}

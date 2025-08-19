package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1G0B, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G0B implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public C19863012gr a;
    public final HashMap<String, C1295690jiG> b = new HashMap<>();
    public final HashMap<String, C1G07> c = new HashMap<>();

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZ() {
        long j;
        C19863012gr c19863012gr = this.a;
        if (c19863012gr != null) {
            C1295690jiG c1295690jiG = this.b.get("/aweme/v1/long/video/filter");
            C1295690jiG c1295690jiG2 = this.b.get("/aweme/v1/long/video/list");
            boolean z = true;
            int i = 0;
            if (c1295690jiG == null || c1295690jiG.LIZLLL != 0 || c1295690jiG2 == null || c1295690jiG2.LIZLLL != 0) {
                z = false;
            }
            String strRelease = "";
            if (c1295690jiG != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(c1295690jiG.LJ);
                strRelease = StringBuilderCache.release(sb);
            }
            if (c1295690jiG2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(c1295690jiG2.LJ);
                strRelease = StringBuilderCache.release(sb2);
            }
            long j2 = -1;
            if (c1295690jiG != null) {
                j = c1295690jiG.LIZJ;
            } else {
                j = -1;
            }
            if (c1295690jiG2 != null) {
                j2 = c1295690jiG2.LIZJ;
            }
            if (!z) {
                i = -1;
            }
            c19863012gr.LIZ(Integer.valueOf(i), "is_success");
            Intrinsics.checkNotNull(c19863012gr, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
            c19863012gr.LIZ(Long.valueOf(j + j2), "net_duration");
            Intrinsics.checkNotNull(c19863012gr, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
            c19863012gr.LIZ(Long.valueOf(j), "net_filter_duration");
            c19863012gr.LIZ(Long.valueOf(j2), "net_filter_list_duration");
            c19863012gr.LIZ(strRelease, "error_desc");
            Intrinsics.checkNotNull(c19863012gr, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
            c19863012gr.LIZIZ();
        }
        this.a = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        EventBusWrapper.register(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LIZ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onApiEvent(C1295690jiG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.b.get(event.LIZ) == null) {
            this.b.put(event.LIZ, event);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        EventBusWrapper.unregister(this);
        LIZ();
        this.b.clear();
        this.c.clear();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPageEvent(C1G07 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "page_render_finish")) {
            if (this.c.get("page_render_finish") == null) {
                this.c.put("page_render_finish", event);
                C19863012gr c19863012gr = this.a;
                if (c19863012gr != null) {
                    c19863012gr.LIZJ(event.LIZIZ);
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(event.LIZ, "page_ui_end") || this.c.get("page_ui_end") != null) {
            return;
        }
        this.c.put("page_ui_end", event);
        C19863012gr c19863012gr2 = this.a;
        if (c19863012gr2 == null) {
            return;
        }
        c19863012gr2.LIZLLL(event.LIZIZ);
    }
}

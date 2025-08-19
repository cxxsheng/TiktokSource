package X;

import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1G09, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G09 implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public C19863112gs a;
    public final HashMap<String, C1295690jiG> b = new HashMap<>();
    public final HashMap<String, C1G07> c = new HashMap<>();

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZIZ() {
        boolean z;
        long j;
        String strRelease;
        C19863112gs c19863112gs = this.a;
        if (c19863112gs != null) {
            C1295690jiG c1295690jiG = this.b.get("/aweme/v1/long/video/ent/theater");
            C1295690jiG c1295690jiG2 = this.b.get("/aweme/v1/long/video/ent/theater/feed");
            boolean z2 = true;
            int i = 0;
            if (c1295690jiG != null && c1295690jiG.LIZLLL == 0) {
                z = true;
            } else {
                z = false;
            }
            long j2 = -1;
            if (c1295690jiG != null) {
                j = c1295690jiG.LIZJ;
            } else {
                j = -1;
            }
            c19863112gs.LIZ(Long.valueOf(j), "net_entity_duration");
            String str = "";
            if (c1295690jiG == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                String str2 = c1295690jiG.LJ;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                strRelease = StringBuilderCache.release(sb);
            }
            if (c1295690jiG2 != null) {
                j2 = c1295690jiG2.LIZJ;
            }
            if (!z || c1295690jiG2 == null || c1295690jiG2.LIZLLL != 0) {
                z2 = false;
            }
            long jMax = Math.max(j, j2);
            c19863112gs.LIZ(Long.valueOf(j2), "net_feed_duration");
            if (c1295690jiG2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                String str3 = c1295690jiG2.LJ;
                if (str3 != null) {
                    str = str3;
                }
                sb2.append(str);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (!z2) {
                i = -1;
            }
            c19863112gs.LIZ(Integer.valueOf(i), "is_success");
            Intrinsics.checkNotNull(c19863112gs, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
            c19863112gs.LIZ(Long.valueOf(jMax), "net_duration");
            Intrinsics.checkNotNull(c19863112gs, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
            c19863112gs.LIZ(strRelease, "error_desc");
            Intrinsics.checkNotNull(c19863112gs, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
            c19863112gs.LIZIZ();
        }
        this.a = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        EventBusWrapper.register(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Npth.removeTag("lvideo_theater");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LIZIZ();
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
        LIZIZ();
        this.b.clear();
        this.c.clear();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lvideo_theater", "lvideo_theater_v3_page")));
    }

    public final void LIZ(Bundle bundle) {
        String string;
        if (bundle != null) {
            string = bundle.getString("from_page");
        } else {
            string = null;
        }
        C19863112gs c19863112gs = new C19863112gs("");
        c19863112gs.LIZ("", "channel_id");
        c19863112gs.LIZ("", "page_id");
        c19863112gs.LIZ(string, "from_page");
        Intrinsics.checkNotNull(c19863112gs, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
        c19863112gs.LIZ("theater_main_v2", Scene.SCENE_SERVICE);
        Intrinsics.checkNotNull(c19863112gs, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
        this.a = c19863112gs;
        c19863112gs.LIZJ = System.currentTimeMillis();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPageEvent(C1G07 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "page_render_finish")) {
            if (this.c.get("page_render_finish") == null) {
                this.c.put("page_render_finish", event);
                C19863112gs c19863112gs = this.a;
                if (c19863112gs != null) {
                    c19863112gs.LIZJ(event.LIZIZ);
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
        C19863112gs c19863112gs2 = this.a;
        if (c19863112gs2 == null) {
            return;
        }
        c19863112gs2.LIZLLL(event.LIZIZ);
    }
}

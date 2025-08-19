package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1G0A, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G0A implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public C19863112gs a;
    public int c;
    public final C1333210kgm f;
    public PageEntityType b = PageEntityType.Channel;
    public final HashMap<String, C1295690jiG> d = new HashMap<>();
    public final HashMap<String, C1G07> e = new HashMap<>();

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

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1G0A.LIZ():void");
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

    public C1G0A(FragmentActivity fragmentActivity) {
        if (fragmentActivity instanceof FragmentActivity) {
            this.f = C1333220kgn.LIZIZ(fragmentActivity);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onApiEvent(C1295690jiG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.d.get(event.LIZ) == null) {
            this.d.put(event.LIZ, event);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        EventBusWrapper.unregister(this);
        LIZ();
        this.d.clear();
        this.e.clear();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPageEvent(C1G07 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "page_render_finish")) {
            if (this.e.get("page_render_finish") == null) {
                this.e.put("page_render_finish", event);
                C19863112gs c19863112gs = this.a;
                if (c19863112gs != null) {
                    c19863112gs.LIZJ(event.LIZIZ);
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(event.LIZ, "page_ui_end") || this.e.get("page_ui_end") != null) {
            return;
        }
        this.e.put("page_ui_end", event);
        C19863112gs c19863112gs2 = this.a;
        if (c19863112gs2 == null) {
            return;
        }
        c19863112gs2.LIZLLL(event.LIZIZ);
    }
}

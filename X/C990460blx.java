package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponFeedAnniexLifecycleOpt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LifecycleOptExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990460blx implements LifecycleOwner, DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final Fragment a;
    public final C988440bih b;
    public final LifecycleRegistry c;
    public final String d;
    public boolean e;
    public boolean f;
    public boolean g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    public final void LIZ() {
        this.e = false;
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    public final void LIZIZ() {
        if (this.e && this.f && this.g) {
            this.c.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResume , inNearby : ");
        sb.append(this.e);
        sb.append(" ; isResume: ");
        sb.append(this.f);
        sb.append(" ; isShow: ");
        sb.append(this.g);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    public final void LIZLLL() {
        this.e = true;
        LIZIZ();
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    public final void LJ() {
        this.g = false;
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHide , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    public final void LJFF() {
        this.g = true;
        LIZIZ();
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f = true;
        LIZIZ();
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!this.g) {
            return;
        }
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_START);
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop , state : ");
        sb.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f = false;
        if (this.e && this.g) {
            this.c.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePause , inNearby : ");
        sb.append(this.e);
        sb.append(" ; isResume: ");
        sb.append(this.f);
        sb.append(" ; isShow: ");
        sb.append(this.g);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        String str2 = this.d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPause , state : ");
        sb2.append(this.c.getCurrentState());
        CrashlyticsWrapper.log(str2, StringBuilderCache.release(sb2));
    }

    public C990460blx(C1B2O fragment, C988440bih c988440bih) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = c988440bih;
        this.c = new LifecycleRegistry(this);
        if (GrouponFeedAnniexLifecycleOpt.LIZ()) {
            new C990470bly(this.a, this.b).c.addObserver(this);
        } else {
            fragment.getLifecycle().addObserver(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLifecycleOwner : ");
        sb.append(fragment.getClass().getSimpleName());
        this.d = StringBuilderCache.release(sb);
        this.e = !((Boolean) NearbyC2LifecycleOptExperiment.LIZ.getValue()).booleanValue();
        this.g = true;
    }
}

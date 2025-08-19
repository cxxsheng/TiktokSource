package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990470bly implements LifecycleOwner, DefaultLifecycleObserver, InterfaceC989510bkQ, ByteXGenericLifecycleObserver {
    public final Fragment a;
    public final C988440bih b;
    public final LifecycleRegistry c;
    public final String d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        LIZLLL("onCreate", null);
    }

    @Override // X.InterfaceC989510bkQ
    public final void LIZ(String pageUniqueId) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(pageUniqueId, "pageUniqueId");
        this.a.onPause();
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.a.onStop();
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        LIZLLL("onInnerPageStart", null);
    }

    @Override // X.InterfaceC989510bkQ
    public final void LIZIZ(String pageUniqueId) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(pageUniqueId, "pageUniqueId");
        this.a.onStart();
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.a.onResume();
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        LIZLLL("onInnerPageDismiss", null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.c.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        LIZLLL("onDestroy", null);
        C988440bih c988440bih = this.b;
        if (c988440bih != null) {
            ((ArrayList) c988440bih.c).remove(this);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C988440bih c988440bih = this.b;
        boolean z = false;
        if (c988440bih != null && c988440bih.a) {
            z = true;
        }
        if (z) {
            LIZLLL("onPause", FreeSpaceBox.TYPE);
        } else {
            this.c.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            LIZLLL("onPause", null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C988440bih c988440bih = this.b;
        boolean z = false;
        if (c988440bih != null && c988440bih.a) {
            z = true;
        }
        if (z) {
            LIZLLL("onResume", FreeSpaceBox.TYPE);
        } else {
            this.c.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            LIZLLL("onResume", null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C988440bih c988440bih = this.b;
        boolean z = false;
        if (c988440bih != null && c988440bih.a) {
            z = true;
        }
        if (z) {
            LIZLLL("onStart", FreeSpaceBox.TYPE);
        } else {
            this.c.handleLifecycleEvent(Lifecycle.Event.ON_START);
            LIZLLL("onStart", null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C988440bih c988440bih = this.b;
        boolean z = false;
        if (c988440bih != null && c988440bih.a) {
            z = true;
        }
        if (z) {
            LIZLLL("onStop", FreeSpaceBox.TYPE);
        } else {
            this.c.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            LIZLLL("onStop", null);
        }
    }

    public C990470bly(Fragment fragment, C988440bih c988440bih) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = c988440bih;
        this.c = new LifecycleRegistry(this);
        fragment.getLifecycle().addObserver(this);
        if (c988440bih != null) {
            ((ArrayList) c988440bih.c).add(this);
        }
        this.d = "GrouponLifecycleProxy";
    }

    public final void LIZLLL(String str, String str2) {
        Boolean boolValueOf;
        String str3 = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.a.getClass().getSimpleName());
        sb.append(this.a.hashCode());
        sb.append('-');
        sb.append(str);
        sb.append(']');
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append(" innerPageShow(");
        C988440bih c988440bih = this.b;
        if (c988440bih != null) {
            boolValueOf = Boolean.valueOf(c988440bih.a);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(") state(");
        sb.append(this.c.getCurrentState());
        sb.append(')');
        CrashlyticsWrapper.log(str3, StringBuilderCache.release(sb));
    }
}

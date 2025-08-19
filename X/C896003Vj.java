package X;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C896003Vj implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ Context a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C896003Vj(Context context) {
        this.a = context;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate() called with: owner = [");
        sb.append(owner);
        sb.append(']');
        StringBuilderCache.release(sb);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause() called with: owner = [");
        sb.append(owner);
        sb.append(']');
        StringBuilderCache.release(sb);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume() called with: owner = [");
        sb.append(owner);
        sb.append(']');
        StringBuilderCache.release(sb);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart() called with: owner = [");
        sb.append(owner);
        sb.append(']');
        StringBuilderCache.release(sb);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop() called with: owner = [");
        sb.append(owner);
        sb.append(']');
        StringBuilderCache.release(sb);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy() called with: owner = [");
        sb.append(owner);
        sb.append(']');
        StringBuilderCache.release(sb);
        Object obj = this.a;
        if (!(obj instanceof LifecycleOwner)) {
            obj = null;
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }
}

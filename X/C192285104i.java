package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.104i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192285104i implements ByteXGenericLifecycleObserver {
    public final Context a;
    public final C104P b;
    public final LifecycleOwner c;
    public final ViewModelStore d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192285104i)) {
            return false;
        }
        C192285104i c192285104i = (C192285104i) obj;
        return Intrinsics.areEqual(this.a, c192285104i.a) && Intrinsics.areEqual(this.b, c192285104i.b) && Intrinsics.areEqual(this.c, c192285104i.c) && Intrinsics.areEqual(this.d, c192285104i.d);
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        LifecycleOwner lifecycleOwner = this.c;
        return ((iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode())) * 31) + this.d.hashCode();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecUserContext(context=");
        sb.append(this.a);
        sb.append(", config=");
        sb.append(this.b);
        sb.append(", lifecycleOwner=");
        sb.append(this.c);
        sb.append(", viewModelStore=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.c;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.d.clear();
    }

    public C192285104i(Context context, C104P config) {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
        ViewModelStore viewModelStore = new ViewModelStore();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = context;
        this.b = config;
        this.c = lifecycleOwner;
        this.d = viewModelStore;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}

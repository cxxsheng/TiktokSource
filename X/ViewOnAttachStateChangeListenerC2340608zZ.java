package X;

import android.content.ComponentCallbacks2;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.adapter.CommentVideoDescViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class ViewOnAttachStateChangeListenerC2340608zZ implements View.OnAttachStateChangeListener, LifecycleEventObserver {
    public final /* synthetic */ CommentVideoDescViewHolder a;

    public ViewOnAttachStateChangeListenerC2340608zZ(CommentVideoDescViewHolder commentVideoDescViewHolder) {
        this.a = commentVideoDescViewHolder;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(v, "v");
        ComponentCallbacks2 componentCallbacks2 = this.a.d;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(v, "v");
        ComponentCallbacks2 componentCallbacks2 = this.a.d;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.onStateChangedEvent(event);
    }
}

package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.views.cards.native_card.BaseAdCardNativeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Axb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class ViewOnAttachStateChangeListenerC283800Axb implements LifecycleOwner, LifecycleObserver, View.OnAttachStateChangeListener {
    public final View a;
    public final LifecycleOwner b;
    public final C283790Axa c;
    public volatile boolean d;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    public final void LIZ() {
        Lifecycle lifecycle;
        if (this.d) {
            return;
        }
        this.d = true;
        LifecycleOwner lifecycleOwner = this.b;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Axa] */
    public ViewOnAttachStateChangeListenerC283800Axb(BaseAdCardNativeView baseAdCardNativeView) {
        LifecycleOwner lifecycleOwner;
        Object context = baseAdCardNativeView.getContext();
        if (context instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) context;
        } else {
            lifecycleOwner = null;
        }
        this.a = baseAdCardNativeView;
        this.b = lifecycleOwner;
        this.c = new LifecycleRegistry() { // from class: X.0Axa
            {
                super(this.a);
            }

            @Override // androidx.lifecycle.LifecycleRegistry
            public final void handleLifecycleEvent(Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(event, "event");
                super.handleLifecycleEvent(event);
                ViewOnAttachStateChangeListenerC283800Axb viewOnAttachStateChangeListenerC283800Axb = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send ");
                sb.append(event);
                StringBuilderCache.release(sb);
                viewOnAttachStateChangeListenerC283800Axb.getClass();
            }
        };
        baseAdCardNativeView.addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(v, "v");
        LifecycleOwner lifecycleOwner = this.b;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive event ");
        sb.append(event);
        sb.append(" from ");
        sb.append(lifecycleOwner);
        StringBuilderCache.release(sb);
        if (event == null) {
            return;
        }
        if (C276510Alq.LIZ[event.ordinal()] == 1) {
            LIZ();
        } else {
            handleLifecycleEvent(event);
        }
    }
}

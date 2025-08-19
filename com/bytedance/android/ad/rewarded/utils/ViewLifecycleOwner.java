package com.bytedance.android.ad.rewarded.utils;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ViewLifecycleOwner implements LifecycleOwner, View.OnAttachStateChangeListener {
    public final View a;
    public final FragmentManager b;
    public final Fragment c;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        Lifecycle lifecycle = this.c.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycleFragment.lifecycle");
        return lifecycle;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewLifecycleOwner(view=");
        sb.append(this.a.getClass().getName());
        sb.append('(');
        sb.append(this.a.hashCode());
        sb.append("))");
        return StringBuilderCache.release(sb);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(v, "v");
        FragmentManager fragmentManager = this.b;
        if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.add(this.c, toString());
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(v, "v");
        FragmentManager fragmentManager = this.b;
        if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public ViewLifecycleOwner(View view, FragmentManager fragmentManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        FragmentActivity fragmentActivity;
        if ((i & 2) != 0) {
            Context context = view.getContext();
            fragmentManager = null;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                fragmentManager = fragmentActivity.getSupportFragmentManager();
            }
        }
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = fragmentManager;
        this.c = new Fragment();
        view.addOnAttachStateChangeListener(this);
    }
}

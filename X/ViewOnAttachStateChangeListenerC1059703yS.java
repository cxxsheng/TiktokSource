package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03yS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class ViewOnAttachStateChangeListenerC1059703yS implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Context context;
        Intrinsics.checkNotNullParameter(v, "v");
        View rootView = v.getRootView();
        if (rootView != null) {
            context = rootView.getContext();
        } else {
            context = null;
        }
        if (!(context instanceof Activity)) {
        } else {
            throw null;
        }
    }
}

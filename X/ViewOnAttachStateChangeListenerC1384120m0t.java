package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.interaction.barrage.widget.VideoDescBarrageItemView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class ViewOnAttachStateChangeListenerC1384120m0t implements View.OnAttachStateChangeListener, LifecycleEventObserver {
    public final Lifecycle a;
    public final /* synthetic */ VideoDescBarrageItemView b;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Lifecycle lifecycle = this.a;
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Lifecycle lifecycle = this.a;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnAttachStateChangeListenerC1384120m0t(Context context, VideoDescBarrageItemView videoDescBarrageItemView) {
        LifecycleOwner lifecycleOwner;
        this.b = videoDescBarrageItemView;
        Lifecycle lifecycle = null;
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
            lifecycle = lifecycleOwner.getLifecycle();
        }
        this.a = lifecycle;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    @Override // androidx.lifecycle.LifecycleEventObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStateChanged(androidx.lifecycle.LifecycleOwner r7, androidx.lifecycle.Lifecycle.Event r8) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int[] r1 = X.C277320An9.LIZ
            int r0 = r8.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 != r0) goto L46
            com.ss.android.ugc.aweme.interaction.barrage.widget.VideoDescBarrageItemView r5 = r6.b
            X.0m0s r0 = r5.H
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.LJII
            if (r4 == 0) goto L46
            boolean r0 = X.C21629519e6.LJJJIL(r4)
            if (r0 != 0) goto L4b
            X.19Ty r3 = X.C21588319Ty.LIZIZ
            X.0m0s r0 = r5.H
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LJII
        L2d:
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = r5.I
            boolean r0 = r3.LIZJ(r1, r2, r0)
            if (r0 == 0) goto L4b
            r1 = 1
        L3a:
            android.text.SpannableStringBuilder r0 = r5.F
            if (r0 == 0) goto L47
            r0 = 1
        L3f:
            if (r1 != 0) goto L46
            if (r0 == 0) goto L46
            r5.LJIILLIIL(r4)
        L46:
            return
        L47:
            r0 = 0
            goto L3f
        L49:
            r2 = 0
            goto L2d
        L4b:
            r1 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC1384120m0t.onStateChanged(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void");
    }
}

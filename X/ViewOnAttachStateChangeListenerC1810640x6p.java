package X;

import android.view.View;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.OpenSchemaMiddleActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class ViewOnAttachStateChangeListenerC1810640x6p implements View.OnAttachStateChangeListener {
    public final /* synthetic */ OpenSchemaMiddleActivity a;

    public ViewOnAttachStateChangeListenerC1810640x6p(OpenSchemaMiddleActivity openSchemaMiddleActivity) {
        this.a = openSchemaMiddleActivity;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        OpenSchemaMiddleActivity openSchemaMiddleActivity = this.a;
        if (!openSchemaMiddleActivity.c) {
            BdpPool.cancelRunnable(openSchemaMiddleActivity.f);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        OpenSchemaMiddleActivity openSchemaMiddleActivity = this.a;
        if (!openSchemaMiddleActivity.c) {
            BdpPool.postMain(500L, openSchemaMiddleActivity.f);
        }
    }
}

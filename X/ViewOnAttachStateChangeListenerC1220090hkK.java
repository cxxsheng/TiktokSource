package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaAutoPlayManagerReal;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class ViewOnAttachStateChangeListenerC1220090hkK implements View.OnAttachStateChangeListener {
    public final a0 a;
    public final InterfaceC872300Y3t b;
    public final C0Y11 c;
    public final ViewGroup d;

    public final void LIZ() {
        C0YSS c0yss = new C0YSS(this.a, this.b, this.c);
        int i = C1220080hkJ.LIZ;
        C1220080hkJ.LIZJ(this.d, c0yss);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int i = C1220080hkJ.LIZ;
        ViewGroup viewGroup = this.d;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        SearchMediaAutoPlayManagerReal searchMediaAutoPlayManagerRealLIZIZ = C1220080hkJ.LIZIZ(viewGroup.getContext());
        if (searchMediaAutoPlayManagerRealLIZIZ != null && searchMediaAutoPlayManagerRealLIZIZ.LIZ().containsKey(viewGroup)) {
            searchMediaAutoPlayManagerRealLIZIZ.LIZ().remove(viewGroup);
        }
    }

    public ViewOnAttachStateChangeListenerC1220090hkK(ViewGroup viewGroup, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 c0y11, a0 mScrollStateManager) {
        Intrinsics.checkNotNullParameter(mScrollStateManager, "mScrollStateManager");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.a = mScrollStateManager;
        this.b = mContainerStatusProvider;
        this.c = c0y11;
        this.d = viewGroup;
        LIZ();
    }
}

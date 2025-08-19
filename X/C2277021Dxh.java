package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277021Dxh implements LifecycleOwner {
    public final Fragment a;
    public final ViewGroup b;
    public final View c;
    public final InterfaceC1965107g6 d;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        Lifecycle lifecycle = this.a.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    public C2277021Dxh(Fragment fragment, ViewGroup viewContainer, View holderRoot, FeedViewPagerContext viewPager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(holderRoot, "holderRoot");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.a = fragment;
        this.b = viewContainer;
        this.c = holderRoot;
        this.d = viewPager;
    }
}

package X;

import android.animation.AnimatorSet;
import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990980bmn implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ C992170boi a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public C990980bmn(C992170boi c992170boi) {
        this.a = c992170boi;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C992170boi c992170boi = this.a;
        Iterator<Pair<View, Pair<AnimatorSet, AnimatorSet>>> it = c992170boi.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            Pair<View, Pair<AnimatorSet, AnimatorSet>> next = it.next();
            next.getSecond().getFirst().cancel();
            next.getSecond().getSecond().cancel();
            ViewExtensionsKt.LJIIIZ(next.getFirst());
        }
        c992170boi.LJIIIIZZ.clear();
        this.a.LIZ.a.getLifeCycleOwner().getLifecycle().removeObserver(this);
    }
}

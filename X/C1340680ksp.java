package X;

import X.InterfaceC1340780ksz;
import X.InterfaceC1340790kt0;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectResultUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ksp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340680ksp<T extends InterfaceC1340790kt0, V extends InterfaceC1340780ksz, RS> implements InterfaceC1340810kt2<T, V, RS>, ByteXGenericLifecycleObserver {
    public V a;

    @Override // X.InterfaceC1340810kt2
    public final void LIZJ(boolean z) {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1340810kt2
    public final void unBind() {
        this.a = null;
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZLLL(boolean z) {
        Context context;
        TrendsCollectResultUtils trendsCollectResultUtils = TrendsCollectResultUtils.LIZ;
        V v = this.a;
        if (v != null) {
            context = v.context();
        } else {
            context = null;
        }
        trendsCollectResultUtils.getClass();
        TrendsCollectResultUtils.LIZIZ(context, z, false);
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZ(Object obj, boolean z) {
        Context context;
        TrendsCollectResultUtils trendsCollectResultUtils = TrendsCollectResultUtils.LIZ;
        V v = this.a;
        if (v != null) {
            context = v.context();
        } else {
            context = null;
        }
        trendsCollectResultUtils.getClass();
        TrendsCollectResultUtils.LIZIZ(context, z, true);
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZIZ(V collectView, T collectData, InterfaceC1340110kru client) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(collectView, "collectView");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = collectView;
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(collectView.context());
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}

package X;

import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Qe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21323718Qe implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ C21315618Nb a;
    public final /* synthetic */ C18GI b;
    public final /* synthetic */ IBDXBridgeContext c;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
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

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        View engineView;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        C21315618Nb c21315618Nb = this.a;
        C18GI c18gi = this.b;
        c21315618Nb.getClass();
        C21315618Nb.LIZ(c18gi);
        IBDXBridgeContext iBDXBridgeContext = this.c;
        if (iBDXBridgeContext != null && (engineView = iBDXBridgeContext.getEngineView()) != null && (lifecycleOwner = ViewTreeLifecycleOwner.get(engineView)) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    public C21323718Qe(C21315618Nb c21315618Nb, C18GI c18gi, IBDXBridgeContext iBDXBridgeContext) {
        this.a = c21315618Nb;
        this.b = c18gi;
        this.c = iBDXBridgeContext;
    }
}

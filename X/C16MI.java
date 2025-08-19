package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16MI, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16MI implements ByteXGenericLifecycleObserver {
    public final InterfaceC20812516Po a;
    public long b;
    public long c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C16MI(InterfaceC20812516Po trackManagerProvider) {
        Intrinsics.checkNotNullParameter(trackManagerProvider, "trackManagerProvider");
        this.a = trackManagerProvider;
    }
}

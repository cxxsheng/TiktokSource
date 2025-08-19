package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.0Qk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683110Qk6 implements ByteXGenericLifecycleObserver {
    public final InterfaceC683120Qk7 a;
    public final InterfaceC527130Kf6 b;
    public final IMediaController c;
    public boolean d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C683110Qk6(IMediaController iMediaController, C683100Qk5 c683100Qk5, C0KYC c0kyc) {
        this.c = iMediaController;
        this.a = c683100Qk5;
        this.b = c0kyc;
    }
}

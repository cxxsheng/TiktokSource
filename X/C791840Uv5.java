package X;

import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791840Uv5 implements InterfaceC791860Uv7 {
    public static final C791840Uv5 a = new C791840Uv5();

    @Override // X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        C791850Uv6.onLifecycleEvent(this, event);
    }

    @Override // X.InterfaceC791860Uv7
    public final void initializeContext(InterfaceC818090VwK context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

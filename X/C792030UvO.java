package X;

import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792030UvO {
    public final InterfaceC791880Uv9 LIZ;
    public final boolean LIZIZ;
    public FluxComponentLifecycle.State LIZJ;

    public C792030UvO(InterfaceC791880Uv9 observer, boolean z) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = observer;
        this.LIZIZ = z;
        this.LIZJ = FluxComponentLifecycle.State.DESTROYED;
    }
}

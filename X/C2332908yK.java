package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.08yK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2332908yK {
    public final MutableSharedFlow<Object> LIZ;
    public final MutableSharedFlow LIZIZ;
    public volatile boolean LIZJ;
    public volatile Object LIZLLL;

    public C2332908yK(MutableSharedFlow<Object> normalEventChannel) {
        Intrinsics.checkNotNullParameter(normalEventChannel, "normalEventChannel");
        this.LIZ = normalEventChannel;
        this.LIZIZ = normalEventChannel;
    }
}

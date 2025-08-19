package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.commonfeed.RTSPlayerManagerImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701290uGS {
    public InterfaceC1701300uGT LIZ;

    public C1701290uGS(RTSPlayerManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = impl;
    }

    public final void LIZ(Aweme aweme, boolean z, boolean z2) {
        InterfaceC1701300uGT interfaceC1701300uGT = this.LIZ;
        if (interfaceC1701300uGT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            interfaceC1701300uGT = null;
        }
        interfaceC1701300uGT.LIZIZ(aweme, z, z2);
    }
}

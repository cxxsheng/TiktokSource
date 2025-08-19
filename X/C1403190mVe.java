package X;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403190mVe implements InterfaceC1400650mRY {
    public final InterfaceC1403360mVv LIZ;

    @Override // X.InterfaceC1400650mRY
    public final C1400630mRW LJII() {
        ViewModelProvider viewModelProviderLJJIJIIJI = this.LIZ.LJJIJIIJI();
        if (viewModelProviderLJJIJIIJI != null) {
            return (C1400630mRW) viewModelProviderLJJIJIIJI.get(C1400630mRW.class);
        }
        return null;
    }

    public C1403190mVe(InterfaceC1403360mVv pageScope) {
        Intrinsics.checkNotNullParameter(pageScope, "pageScope");
        this.LIZ = pageScope;
    }
}

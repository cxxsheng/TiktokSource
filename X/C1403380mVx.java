package X;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403380mVx {
    public final InterfaceC1403360mVv LIZ;

    public final C1403900mWn LIZ() {
        ViewModelProvider viewModelProviderLJJJJLL = this.LIZ.LJJJJLL();
        if (viewModelProviderLJJJJLL != null) {
            return (C1403900mWn) viewModelProviderLJJJJLL.get(C1403900mWn.class);
        }
        return null;
    }

    public C1403380mVx(C1302710jta pageScope) {
        Intrinsics.checkNotNullParameter(pageScope, "pageScope");
        this.LIZ = pageScope;
    }
}

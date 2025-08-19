package X;

import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851720XMp {
    public static final /* synthetic */ int LIZ = 0;

    public static CreationExtras LIZ(ViewModelStoreOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (owner instanceof HasDefaultViewModelProviderFactory) {
            return ((HasDefaultViewModelProviderFactory) owner).getDefaultViewModelCreationExtras();
        }
        return C389440F8p.LIZIZ;
    }
}

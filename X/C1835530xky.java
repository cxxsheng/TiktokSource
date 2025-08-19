package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835530xky extends AbstractC540800L2t<C1835550xl0> {
    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // X.AbstractC540800L2t, com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent
    public final AbstractC1719310ujW LJIJI() {
        return new AbstractC1719310ujW() { // from class: X.0xl0
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1835530xky(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}

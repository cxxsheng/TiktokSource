package X;

import Y.ACallableS108S0200000_10;
import Y.ACallableS397S0100000_10;
import android.content.Intent;
import bolts.Task;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I7L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7L extends C0I7G implements ConfigurationCallbacks {
    public final C0I7H a;

    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
    public final void onChanged() {
        Task.callInBackground(new ACallableS397S0100000_10(this, 15));
    }

    public C0I7L(C0I7C statusManager) {
        Intrinsics.checkNotNullParameter(statusManager, "statusManager");
        this.a = statusManager;
    }

    @Override // X.C0I7G, X.C0I7E
    public final void LIZLLL(Intent intent) {
        Task.callInBackground(new ACallableS108S0200000_10(intent, this, 2));
    }
}

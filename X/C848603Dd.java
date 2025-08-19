package X;

import android.os.SystemClock;
import androidx.lifecycle.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C848603Dd implements Observer<String> {
    @Override // androidx.lifecycle.Observer
    public final void onChanged(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SystemClock.uptimeMillis();
        throw null;
    }
}

package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218020hgz implements Observer<C1I11> {
    public final C1227850hwq a;
    public final InterfaceC1297170jke b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1218020hgz) {
            return CheckNpe.checkEqual(((C1218020hgz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DuxWindowSizeStore:%s,%s", LIZ());
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public C1218020hgz(C1227850hwq config, InterfaceC1297170jke listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = config;
        this.b = listener;
    }
}

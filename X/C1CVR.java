package X;

import android.os.Bundle;
import androidx.navigation.NavDestination;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CVR, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CVR implements Comparable<C1CVR> {
    public final NavDestination a;
    public final Bundle b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final int f;

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1CVR other) {
        Intrinsics.checkNotNullParameter(other, "other");
        boolean z = this.c;
        if (z && !other.c) {
            return 1;
        }
        if (!z && other.c) {
            return -1;
        }
        int i = this.d - other.d;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle = this.b;
        if (bundle != null) {
            if (other.b == null) {
                return 1;
            }
            int size = bundle.size();
            Bundle bundle2 = other.b;
            Intrinsics.checkNotNull(bundle2);
            int size2 = size - bundle2.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        } else if (other.b != null) {
            return -1;
        }
        if (this.e) {
            if (!other.e) {
                return 1;
            }
        } else if (other.e) {
            return -1;
        }
        return this.f - other.f;
    }

    public C1CVR(NavDestination destination, Bundle bundle, boolean z, int i, boolean z2, int i2) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.a = destination;
        this.b = bundle;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = i2;
    }
}

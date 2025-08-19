package X;

import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547770LTo implements BannerData {
    public final C0XHH a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public final Object[] LIZJ() {
        return new Object[]{this.a, Integer.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547770LTo) {
            return CheckNpe.checkEqual(((C547770LTo) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseSideBarBannerData:%s,%s,%s,%s", LIZJ());
    }

    @Override // com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        C551090Lce c551090Lce = C547760LTn.i;
        return "common_lynx";
    }

    public C547770LTo(C0XHH component, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.a = component;
        this.b = i;
        this.c = z;
        this.d = z2;
    }

    public static C547770LTo LIZIZ(C547770LTo c547770LTo, int i, boolean z, int i2) {
        C0XHH component;
        boolean z2;
        if ((i2 & 1) != 0) {
            component = c547770LTo.a;
        } else {
            component = null;
        }
        if ((i2 & 2) != 0) {
            i = c547770LTo.b;
        }
        if ((i2 & 4) != 0) {
            z = c547770LTo.c;
        }
        if ((i2 & 8) != 0) {
            z2 = c547770LTo.d;
        } else {
            z2 = false;
        }
        c547770LTo.getClass();
        Intrinsics.checkNotNullParameter(component, "component");
        return new C547770LTo(component, i, z, z2);
    }
}

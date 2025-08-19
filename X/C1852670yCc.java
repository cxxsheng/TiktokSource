package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852670yCc implements State {
    public final List<BaseInfo> a;
    public final boolean b;
    public final int c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public C1852670yCc() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.a, Boolean.valueOf(this.b), Integer.valueOf(this.c), this.d, Boolean.valueOf(this.e), Boolean.valueOf(this.f), Boolean.valueOf(this.g), Boolean.valueOf(this.h)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1852670yCc) {
            return CheckNpe.checkEqual(((C1852670yCc) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopOnlineState:%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C1852670yCc(int i) {
        this(new ArrayList(), false, 1, "", false, false, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1852670yCc(List<? extends BaseInfo> items, boolean z, int i, String from, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(from, "from");
        this.a = items;
        this.b = z;
        this.c = i;
        this.d = from;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
    }

    public static C1852670yCc LIZ(C1852670yCc c1852670yCc, List list, boolean z, int i, String str, boolean z2, boolean z3, boolean z4, int i2) {
        boolean z5;
        boolean z6 = z4;
        boolean z7 = z3;
        boolean z8 = z2;
        String from = str;
        int i3 = i;
        boolean z9 = z;
        List items = list;
        if ((i2 & 1) != 0) {
            items = c1852670yCc.a;
        }
        if ((i2 & 2) != 0) {
            z9 = c1852670yCc.b;
        }
        if ((i2 & 4) != 0) {
            i3 = c1852670yCc.c;
        }
        if ((i2 & 8) != 0) {
            from = c1852670yCc.d;
        }
        if ((i2 & 16) != 0) {
            z8 = c1852670yCc.e;
        }
        if ((i2 & 32) != 0) {
            z7 = c1852670yCc.f;
        }
        if ((i2 & 64) != 0) {
            z5 = c1852670yCc.g;
        } else {
            z5 = false;
        }
        if ((i2 & 128) != 0) {
            z6 = c1852670yCc.h;
        }
        c1852670yCc.getClass();
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(from, "from");
        return new C1852670yCc(items, z9, i3, from, z8, z7, z5, z6);
    }
}

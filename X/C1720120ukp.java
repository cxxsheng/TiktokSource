package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720120ukp implements State {
    public final boolean a;
    public final List<C1721670unK> b;
    public final boolean c;
    public final ActionbarConf d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public String h;
    public String i;
    public boolean j;

    public C1720120ukp() {
        this(null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1720120ukp)) {
            return false;
        }
        C1720120ukp c1720120ukp = (C1720120ukp) obj;
        return this.a == c1720120ukp.a && Intrinsics.areEqual(this.b, c1720120ukp.b) && this.c == c1720120ukp.c && Intrinsics.areEqual(this.d, c1720120ukp.d) && this.e == c1720120ukp.e && this.f == c1720120ukp.f && this.g == c1720120ukp.g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.a ? 1231 : 1237) * 31) + this.b.hashCode()) * 31) + (this.c ? 1231 : 1237)) * 31;
        ActionbarConf actionbarConf = this.d;
        return ((((((iHashCode + (actionbarConf == null ? 0 : actionbarConf.hashCode())) * 31) + (this.e ? 1231 : 1237)) * 31) + (this.f ? 1231 : 1237)) * 31) + (this.g ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionBarState(enableAnimate=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", needItemAnimate=");
        sb.append(this.c);
        sb.append(", config=");
        sb.append(this.d);
        sb.append(", visible=");
        sb.append(this.e);
        sb.append(", isRefreshEnd=");
        sb.append(this.f);
        sb.append(", isScroll=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1720120ukp(List list, int i) {
        boolean z;
        List arrayList = (i & 2) != 0 ? new ArrayList() : list;
        if ((i & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(false, arrayList, false, null, false, false, z);
    }

    public C1720120ukp(boolean z, List<C1721670unK> data, boolean z2, ActionbarConf actionbarConf, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = z;
        this.b = data;
        this.c = z2;
        this.d = actionbarConf;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = "";
        this.i = "";
    }

    public static C1720120ukp LIZ(C1720120ukp c1720120ukp, boolean z, List list, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        ActionbarConf actionbarConf;
        boolean z6 = z5;
        boolean z7 = z4;
        boolean z8 = z3;
        boolean z9 = z2;
        List data = list;
        boolean z10 = z;
        if ((i & 1) != 0) {
            z10 = c1720120ukp.a;
        }
        if ((i & 2) != 0) {
            data = c1720120ukp.b;
        }
        if ((i & 4) != 0) {
            z9 = c1720120ukp.c;
        }
        if ((i & 8) != 0) {
            actionbarConf = c1720120ukp.d;
        } else {
            actionbarConf = null;
        }
        if ((i & 16) != 0) {
            z8 = c1720120ukp.e;
        }
        if ((i & 32) != 0) {
            z7 = c1720120ukp.f;
        }
        if ((i & 64) != 0) {
            z6 = c1720120ukp.g;
        }
        c1720120ukp.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        return new C1720120ukp(z10, data, z9, actionbarConf, z8, z7, z6);
    }
}

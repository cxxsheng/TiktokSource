package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717490uga implements State {
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final Integer f;
    public final boolean g;

    public C1717490uga() {
        this(null, 0, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1717490uga)) {
            return false;
        }
        C1717490uga c1717490uga = (C1717490uga) obj;
        return this.a == c1717490uga.a && Intrinsics.areEqual(this.b, c1717490uga.b) && this.c == c1717490uga.c && this.d == c1717490uga.d && this.e == c1717490uga.e && Intrinsics.areEqual(this.f, c1717490uga.f) && this.g == c1717490uga.g;
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31) + (this.d ? 1231 : 1237)) * 31) + this.e) * 31;
        Integer num = this.f;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.g ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputDrawerState(curPanelType=");
        sb.append(this.a);
        sb.append(", inputString=");
        sb.append(this.b);
        sb.append(", isEditing=");
        sb.append(this.c);
        sb.append(", switchInputType=");
        sb.append(this.d);
        sb.append(", curInputType=");
        sb.append(this.e);
        sb.append(", curSelectedChannelType=");
        sb.append(this.f);
        sb.append(", changeUIImediately=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1717490uga(String str, int i, int i2) {
        int i3;
        int i4 = i;
        String str2 = str;
        if ((i2 & 1) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        this(i3, (i2 & 2) != 0 ? null : str2, false, (i2 & 8) != 0, (i2 & 16) != 0 ? 4 : i4, null, false);
    }

    public C1717490uga(int i, String str, boolean z, boolean z2, int i2, Integer num, boolean z3) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = i2;
        this.f = num;
        this.g = z3;
    }

    public static C1717490uga LIZ(C1717490uga c1717490uga, int i, String str, int i2, Integer num, boolean z, int i3) {
        boolean z2;
        boolean z3;
        boolean z4 = z;
        Integer num2 = num;
        int i4 = i2;
        String str2 = str;
        int i5 = i;
        if ((i3 & 1) != 0) {
            i5 = c1717490uga.a;
        }
        if ((i3 & 2) != 0) {
            str2 = c1717490uga.b;
        }
        if ((i3 & 4) != 0) {
            z2 = c1717490uga.c;
        } else {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            z3 = c1717490uga.d;
        } else {
            z3 = false;
        }
        if ((i3 & 16) != 0) {
            i4 = c1717490uga.e;
        }
        if ((i3 & 32) != 0) {
            num2 = c1717490uga.f;
        }
        if ((i3 & 64) != 0) {
            z4 = c1717490uga.g;
        }
        c1717490uga.getClass();
        return new C1717490uga(i5, str2, z2, z3, i4, num2, z4);
    }
}

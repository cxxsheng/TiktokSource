package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721420umv implements State {
    public final boolean a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final int f;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1721420umv() {
        boolean z = false;
        this(null, z, z, z, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721420umv)) {
            return false;
        }
        C1721420umv c1721420umv = (C1721420umv) obj;
        return this.a == c1721420umv.a && Intrinsics.areEqual(this.b, c1721420umv.b) && Intrinsics.areEqual(this.c, c1721420umv.c) && this.d == c1721420umv.d && this.e == c1721420umv.e && this.f == c1721420umv.f;
    }

    public final int hashCode() {
        int iHashCode = (((this.a ? 1231 : 1237) * 31) + this.b.hashCode()) * 31;
        String str = this.c;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.d ? 1231 : 1237)) * 31) + (this.e ? 1231 : 1237)) * 31) + this.f;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatHintState(visible=");
        sb.append(this.a);
        sb.append(", hintText=");
        sb.append(this.b);
        sb.append(", hintColor=");
        sb.append(this.c);
        sb.append(", clickable=");
        sb.append(this.d);
        sb.append(", animate=");
        sb.append(this.e);
        sb.append(", reason=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1721420umv LIZ(C1721420umv c1721420umv) {
        String hintText = c1721420umv.b;
        String str = c1721420umv.c;
        boolean z = c1721420umv.d;
        int i = c1721420umv.f;
        c1721420umv.getClass();
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        return new C1721420umv(i, true, z, false, hintText, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1721420umv(String str, boolean z, boolean z2, boolean z3, int i) {
        boolean z4 = z3;
        boolean z5 = z2;
        String str2 = str;
        boolean z6 = (i & 1) != 0 ? false : z;
        str2 = (i & 2) != 0 ? "" : str2;
        this((i & 32) != 0 ? -1 : 0, z6, (i & 8) != 0 ? false : z5, (i & 16) != 0 ? false : z4, str2, null);
    }

    public C1721420umv(int i, boolean z, boolean z2, boolean z3, String hintText, String str) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        this.a = z;
        this.b = hintText;
        this.c = str;
        this.d = z2;
        this.e = z3;
        this.f = i;
    }
}

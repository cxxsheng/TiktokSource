package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853560yE3 implements State {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public C1853560yE3() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1853560yE3)) {
            return false;
        }
        C1853560yE3 c1853560yE3 = (C1853560yE3) obj;
        return this.a == c1853560yE3.a && this.b == c1853560yE3.b && Intrinsics.areEqual(this.c, c1853560yE3.c) && this.d == c1853560yE3.d;
    }

    public final int hashCode() {
        int i = (((this.a ? 1231 : 1237) * 31) + (this.b ? 1231 : 1237)) * 31;
        String str = this.c;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopOnlineFolderState(visible=");
        sb.append(this.a);
        sb.append(", isFold=");
        sb.append(this.b);
        sb.append(", foldText=");
        sb.append(this.c);
        sb.append(", animate=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1853560yE3(int i) {
        this(true, false, null, false);
    }

    public static C1853560yE3 LIZ(C1853560yE3 c1853560yE3, boolean z, String str, boolean z2) {
        boolean z3 = c1853560yE3.a;
        c1853560yE3.getClass();
        return new C1853560yE3(z3, z, str, z2);
    }

    public C1853560yE3(boolean z, boolean z2, String str, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
    }
}

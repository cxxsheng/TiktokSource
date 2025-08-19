package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ysf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878740ysf implements State {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public C1878740ysf() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1878740ysf)) {
            return false;
        }
        C1878740ysf c1878740ysf = (C1878740ysf) obj;
        return Intrinsics.areEqual(this.a, c1878740ysf.a) && Intrinsics.areEqual(this.b, c1878740ysf.b) && this.c == c1878740ysf.c && this.d == c1878740ysf.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.c) * 31) + (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLiveVideoContentPlayerState(defaultBgImageUri=");
        sb.append(this.a);
        sb.append(", bgImgUri=");
        sb.append(this.b);
        sb.append(", bgType=");
        sb.append(this.c);
        sb.append(", isNeedAnim=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1878740ysf(int i) {
        this(-1, null, null, false);
    }

    public C1878740ysf(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public static C1878740ysf LIZ(C1878740ysf c1878740ysf, String str, String str2, int i, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            str = c1878740ysf.a;
        }
        if ((i2 & 2) != 0) {
            str2 = c1878740ysf.b;
        }
        if ((i2 & 4) != 0) {
            i = c1878740ysf.c;
        }
        if ((i2 & 8) != 0) {
            z = c1878740ysf.d;
        }
        c1878740ysf.getClass();
        return new C1878740ysf(i, str, str2, z);
    }
}

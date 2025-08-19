package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721370umq implements State {
    public final UrlModel a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;

    public C1721370umq() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721370umq)) {
            return false;
        }
        C1721370umq c1721370umq = (C1721370umq) obj;
        return Intrinsics.areEqual(this.a, c1721370umq.a) && Intrinsics.areEqual(this.b, c1721370umq.b) && this.c == c1721370umq.c && this.d == c1721370umq.d && this.e == c1721370umq.e;
    }

    public final int hashCode() {
        UrlModel urlModel = this.a;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.b;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d) * 31) + (this.e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatAvatarState(urlModel=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", roundIcon=");
        sb.append(this.c);
        sb.append(", colorRingStyle=");
        sb.append(this.d);
        sb.append(", activeShow=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1721370umq(int i) {
        this(null, null, true, 0, false);
    }

    public C1721370umq(UrlModel urlModel, String str, boolean z, int i, boolean z2) {
        this.a = urlModel;
        this.b = str;
        this.c = z;
        this.d = i;
        this.e = z2;
    }

    public static C1721370umq LIZ(C1721370umq c1721370umq, UrlModel urlModel, String str, int i, boolean z, int i2) {
        boolean z2;
        boolean z3 = z;
        int i3 = i;
        String str2 = str;
        UrlModel urlModel2 = urlModel;
        if ((i2 & 1) != 0) {
            urlModel2 = c1721370umq.a;
        }
        if ((i2 & 2) != 0) {
            str2 = c1721370umq.b;
        }
        if ((i2 & 4) != 0) {
            z2 = c1721370umq.c;
        } else {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            i3 = c1721370umq.d;
        }
        if ((i2 & 16) != 0) {
            z3 = c1721370umq.e;
        }
        c1721370umq.getClass();
        return new C1721370umq(urlModel2, str2, z2, i3, z3);
    }
}

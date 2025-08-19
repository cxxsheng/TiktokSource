package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1665706Xk {
    public final String LIZ;
    public final int LIZIZ;
    public final CharSequence LIZJ;
    public final View LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1665706Xk)) {
            return false;
        }
        C1665706Xk c1665706Xk = (C1665706Xk) obj;
        return Intrinsics.areEqual(this.LIZ, c1665706Xk.LIZ) && this.LIZIZ == c1665706Xk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1665706Xk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1665706Xk.LIZLLL) && this.LJ == c1665706Xk.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        CharSequence charSequence = this.LIZJ;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        View view = this.LIZLLL;
        return ((iHashCode2 + (view != null ? view.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTipItem(key=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append((Object) this.LIZJ);
        sb.append(", customView=");
        sb.append(this.LIZLLL);
        sb.append(", needAlpha=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1665706Xk(String str, View view) {
        this(str, 1, null, view, false);
    }

    public C1665706Xk(String key, int i, CharSequence charSequence, View view, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = i;
        this.LIZJ = charSequence;
        this.LIZLLL = view;
        this.LJ = z;
    }
}

package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19457210xb {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final String LIZJ;
    public final AbstractC19457410xd LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19457210xb)) {
            return false;
        }
        C19457210xb c19457210xb = (C19457210xb) obj;
        return Intrinsics.areEqual(this.LIZ, c19457210xb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19457210xb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19457210xb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19457210xb.LIZLLL) && Intrinsics.areEqual(this.LJ, c19457210xb.LJ) && Intrinsics.areEqual(this.LJFF, c19457210xb.LJFF) && Intrinsics.areEqual(this.LJI, c19457210xb.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoreOptionParam(context=");
        sb.append(this.LIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", popParam=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", previousPage=");
        sb.append(this.LJFF);
        sb.append(", secondPage=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19457210xb(Context context, LifecycleOwner lifecycleOwner, String enterFrom, C19457310xc popParam, String enterMethod, String str, String secondPage, int i) {
        enterMethod = (i & 16) != 0 ? "" : enterMethod;
        str = (i & 32) != 0 ? null : str;
        secondPage = (i & 64) != 0 ? "" : secondPage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(popParam, "popParam");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(secondPage, "secondPage");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = enterFrom;
        this.LIZLLL = popParam;
        this.LJ = enterMethod;
        this.LJFF = str;
        this.LJI = secondPage;
    }
}

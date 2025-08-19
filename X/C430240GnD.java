package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430240GnD {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Bundle LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C430240GnD)) {
            return false;
        }
        C430240GnD c430240GnD = (C430240GnD) obj;
        return Intrinsics.areEqual(this.LIZ, c430240GnD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c430240GnD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c430240GnD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c430240GnD.LIZLLL);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (((((context == null ? 0 : context.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Bundle bundle = this.LIZLLL;
        return iHashCode + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreativeLoginRequest(context=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", bundle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C430240GnD(Context context, String enterFrom, String enterMethod, Bundle bundle) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = context;
        this.LIZIZ = enterFrom;
        this.LIZJ = enterMethod;
        this.LIZLLL = bundle;
    }

    public /* synthetic */ C430240GnD(Context context, String str, String str2, int i) {
        this(context, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (Bundle) null);
    }
}
